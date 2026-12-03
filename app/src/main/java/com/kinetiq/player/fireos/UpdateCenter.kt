package com.kinetiq.player.fireos

import android.app.Activity
import android.app.PendingIntent
import android.content.Context
import android.content.SharedPreferences
import android.content.pm.PackageInstaller
import android.os.Build
import android.content.Intent
import android.content.pm.PackageInfo
import android.content.pm.PackageManager
import android.net.Uri
import android.provider.Settings
import androidx.core.content.FileProvider
import java.io.File
import java.security.MessageDigest
import java.util.concurrent.Executors
import okhttp3.Request
import java.io.IOException
import java.util.concurrent.TimeUnit

/** Stable and test release discovery; only same-signer APKs may be installed. */
class UpdateCenter(private val activity:Activity,private val canPresent:()->Boolean,private val changed:()->Unit) {
    private val io=Executors.newSingleThreadExecutor()
    private val directory=File(activity.filesDir,"kinetiq-updates")
    private val apk=File(directory,"Kinetiq.apk")
    private val partial=File(directory,"Kinetiq.part")
    private val updateClient=Network.client.newBuilder().callTimeout(50,TimeUnit.SECONDS).build()
    private val downloadClient=updateClient.newBuilder().callTimeout(5,TimeUnit.MINUTES).build()
    private val pm=activity.packageManager
    private val preferences=activity.getSharedPreferences("kinetiq_update_preferences",android.content.Context.MODE_PRIVATE)
    private val installPreferences=activity.getSharedPreferences(UpdateInstallReceiver.PREFS,Context.MODE_PRIVATE)
    private val main=android.os.Handler(android.os.Looper.getMainLooper())
    private var permissionRoute:InstallRecovery.Route?=null
    private var permissionPaused=false
    private var autoConfirmSession=-1
    private val installListener=SharedPreferences.OnSharedPreferenceChangeListener { _,key ->
        if(key=="message"&&!closed)main.post{
            if(closed)return@post
            status=installPreferences.getString("message",status)?:status
            changed();maybeConfirm()
            if(!installationPending()&&!busy&&offer==null&&apk.isFile&&canPresent())check()
            if(installationPending()&&installPreferences.getInt("lastStatus",Int.MIN_VALUE)==PackageInstaller.STATUS_SUCCESS)main.postDelayed({if(!closed)reconcileInstall()},InstallRecovery.SUCCESS_GRACE_MS+100L)
        }
    }
    val autoDownload:Boolean get()=preferences.getBoolean("autoDownload",false)
    fun setAutoDownload(value:Boolean){preferences.edit().putBoolean("autoDownload",value).apply();if(value&&offer?.test==false&&!isReady()&&!busy)download()}

    private val installed:PackageInfo get() {
        val modern=pm.getPackageInfo(activity.packageName,PackageManager.GET_SIGNING_CERTIFICATES)
        @Suppress("DEPRECATION")
        return if(Build.VERSION.SDK_INT==28&&modern.signingInfo?.apkContentsSigners.isNullOrEmpty())pm.getPackageInfo(activity.packageName,PackageManager.GET_SIGNATURES) else modern
    }
    val version:String get()=installed.versionName?:"0.0.0"
    val build:Long get()=installed.longVersionCode
    @Suppress("DEPRECATION") private fun cert(info:PackageInfo):String {
        val modern=info.signingInfo?.apkContentsSigners
        val signers=if(modern.isNullOrEmpty()&&Build.VERSION.SDK_INT==28)info.signatures else modern
        require(signers!=null&&signers.size==1){"Missing or ambiguous signing identity"}
        return ModuleContract.digest(signers.single().toByteArray())
    }
    @Suppress("DEPRECATION") private fun archiveInfo():PackageInfo {
        val modern=pm.getPackageArchiveInfo(apk.absolutePath,PackageManager.GET_SIGNING_CERTIFICATES)
        // Some Android 9 package parsers omit SigningInfo for an archive. Only use the
        // platform's legacy current-signer API on API 28, never skip certificate equality.
        if(modern!=null&&modern.signingInfo?.apkContentsSigners?.isNotEmpty()==true)return modern
        if(Build.VERSION.SDK_INT==28)return pm.getPackageArchiveInfo(apk.absolutePath,PackageManager.GET_SIGNATURES)?:error("Fire OS could not parse APK")
        return modern?:error("Fire OS could not parse APK")
    }
    val signerPrefix:String get()=runCatching{cert(installed).take(16)}.getOrDefault("Unavailable")
    var status="Check for a new stable Kinetiq release.";private set
    var offer:UpdateOffer?=null;private set
    var busy=false;private set
    var downloadProgress:Int?=null;private set
    private var ready=false
    private var standardActive=false
    @Volatile private var checkedAt=0L
    @Volatile private var closed=false
    fun automaticCheck(){if(!busy&&!installationPending()&&(checkedAt==0L||System.currentTimeMillis()-checkedAt>15*60*1000L))check()}
    private fun trace(stage:String,result:String){
        SourceLab.record("updater",stage,result)
        if(DeveloperReportPolicy.result(result)!=null)preferences.edit().putString("trace:$stage",result).apply()
    }
    private fun storedOffer():UpdateOffer?=runCatching {
        val raw=preferences.getString("verifiedOffer",null)?:return null
        UpdateContract.parseManifest(raw).takeIf{UpdateSelection.newer(it,version,build)&&it.certificate==cert(installed)}
    }.getOrNull()
    private fun rememberOffer(item:UpdateOffer){
        if(!item.test)preferences.edit().putString("verifiedOffer",org.json.JSONObject().put("schema",1).put("version",item.version).put("build",item.build).put("url",item.url).put("bytes",item.bytes).put("sha256",item.sha).put("certificate",item.certificate).toString()).apply()
    }
    private fun forgetOffer(){preferences.edit().remove("verifiedOffer").apply()}
    private fun digest(file:File):String {
        val md=MessageDigest.getInstance("SHA-256");file.inputStream().use{input->val buf=ByteArray(32768);while(true){val n=input.read(buf);if(n<0)break;md.update(buf,0,n)}}
        return md.digest().joinToString(""){"%02x".format(it)}
    }
    private fun verificationFailure(item:UpdateOffer):String? {
        if(!apk.isFile||apk.length()!=item.bytes)return "APK size mismatch or missing file"
        if(digest(apk)!=item.sha)return "APK SHA-256 mismatch"
        val info=archiveInfo()
        return UpdateVerification.identityFailure(item,activity.packageName,build,cert(installed),info.packageName,info.longVersionCode,info.versionName,cert(info))
    }
    private fun safeError(e:Throwable):String {
        val http=Regex("HTTP (\\d{3})").find(e.message.orEmpty())?.groupValues?.get(1)
        return when {http!=null->"HTTP $http";e is java.net.SocketTimeoutException->"Timeout";e is java.net.UnknownHostException->"DNS failure";e is javax.net.ssl.SSLException->"TLS failure";e is IOException->"Network or I/O failure";else->"Verification failed"}
    }
    private fun metadata(url:String,limit:Int):String {
        val request=Request.Builder().url(url).header("User-Agent","Kinetiq-FireOS/$version").header("Accept","application/json").header("Cache-Control","no-cache").build()
        return updateClient.newCall(request).execute().use{r->if(!r.isSuccessful)throw IOException("HTTP ${r.code}");val b=requireNotNull(r.body);require(b.contentLength()<=limit);val out=java.io.ByteArrayOutputStream();b.byteStream().use{input->val buf=ByteArray(8192);while(true){val n=input.read(buf);if(n<0)break;require(out.size()+n<=limit);out.write(buf,0,n)}};out.toString("UTF-8")}
    }
    private fun verifyArchive(item:UpdateOffer):Boolean=verificationFailure(item)==null
    private fun finish(message:String,action:()->Unit={}) {activity.runOnUiThread{if(!closed&&!activity.isDestroyed&&!activity.isFinishing){busy=false;downloadProgress=null;status=message;action();changed()}}}
    fun check(){if(busy||closed||installationPending())return;busy=true;status="Checking Kinetiq releases…";offer=null;ready=false;changed();io.execute{
        try {
            val releases=mutableListOf<UpdateOffer>();storedOffer()?.let{releases.add(it)}
            // Prefer a small raw feed; always fall back to the official API if stale or unavailable.
            fun fetch(stage:String,load:()->UpdateOffer):Boolean=try{releases.add(load());trace(stage,"Metadata verified");true}catch(e:Exception){trace(stage,safeError(e));false}
            fetch("releaseFeed"){UpdateContract.parseManifest(metadata(UpdateContract.MANIFEST,32768))}
            val officialChecked=if(releases.none{it.certificate==cert(installed)&&UpdateSelection.newer(it,version,build)}||storedOffer()!=null){
                fetch("latestRelease"){UpdateContract.parse(metadata(UpdateContract.LATEST_STABLE,512*1024))}
            }else false
            // Historical test builds need the list to find a same-signer candidate.
            if(releases.isEmpty()||releases.none{it.certificate==cert(installed)}){
                try{releases.addAll(UpdateContract.parseList(metadata(UpdateContract.API,2*1024*1024)));trace("releaseList","${releases.size} decoded releases")}catch(e:Exception){trace("releaseList",safeError(e))}
            }
            val result=UpdateSelection.choose(releases,version,build,cert(installed));checkedAt=System.currentTimeMillis()
            val available=result.compatible;val newest=result.newest
            when {
                available!=null -> {val cached=runCatching{verifyArchive(available)}.getOrDefault(false);trace("selection",if(cached)"Cached APK verified" else "Matching update found");finish("${if(available.test) "Test update" else "Update"} available • ${available.version} (build ${available.build}). Signing certificate matches.${if(cached) " Verified APK ready." else ""}"){offer=available;ready=cached;if(autoDownload&&!available.test)android.os.Handler(android.os.Looper.getMainLooper()).post{if(!closed&&!activity.isFinishing&&!activity.isDestroyed&&!busy&&!isReady())download()}}}
                newest!=null -> {trace("selection","Signing mismatch");finish("Kinetiq ${newest.version} (build ${newest.build}) is published, but its signing certificate differs from this installation. A matching APK is required. Do not uninstall if you need your local profiles.")}
                releases.isEmpty() -> {trace("selection","No verified metadata");finish("No verified release metadata. Open SourceLab or Developer reports for the failed check stage.")}
                else -> {trace("selection",if(officialChecked)"Already current" else "No verified metadata");finish(if(officialChecked)"No newer verified Kinetiq release found (installed $version / $build)." else "No newer update in the available feed. Official release check unavailable; retry later or view diagnostics.") }
            }
        }catch(e:Exception){
            val detail=when {
                e is java.io.IOException && e.message?.contains("HTTP 403")==true -> "GitHub denied the request or its API quota was reached."
                e is java.io.IOException && (e.message?.contains("HTTP 429")==true || e.message?.contains("cooldown",ignoreCase=true)==true) -> "GitHub rate limit. Retry later."
                e is java.io.IOException -> "GitHub connection failed (${e.javaClass.simpleName})."
                else -> "Release metadata or installed signing identity could not be verified."
            }
            trace("selection",safeError(e));finish(detail+" Existing Kinetiq is unchanged.")
        }
    }}
    fun download(installAfter:Boolean=false){val item=offer?:return;if(busy||closed||installationPending())return;busy=true;ready=false;downloadProgress=0;status="Downloading and verifying Kinetiq…";changed();io.execute{
        var stage="download"
        try {directory.mkdirs();partial.delete();apk.delete();require(directory.usableSpace>=UpdateVerification.minimumSpace(item.bytes)){"Insufficient storage"};forgetOffer();trace("download","Started")
            val hash=MessageDigest.getInstance("SHA-256");var size=0L;var bucket=-1
            downloadClient.newCall(Request.Builder().url(item.url).header("User-Agent","Kinetiq-FireOS/$version").header("Accept-Encoding","identity").build()).execute().use{r->if(!r.isSuccessful)throw IOException("HTTP ${r.code}");val body=requireNotNull(r.body);body.byteStream().use{input->partial.outputStream().use{out->val buf=ByteArray(32768);while(true){val n=input.read(buf);if(n<0)break;check(!closed&&!Thread.currentThread().isInterrupted);size+=n;require(size<=item.bytes){"APK size mismatch"};hash.update(buf,0,n);out.write(buf,0,n);val next=UpdateVerification.progressBucket(size,item.bytes);if(next!=bucket){bucket=next;activity.runOnUiThread{if(!closed&&busy){downloadProgress=next*10;status=if(next==10)"Verifying downloaded APK…" else "Downloading Kinetiq… ${next*10}%";changed()}}}}}}}
            require(size==item.bytes){"APK size mismatch"};require(hash.digest().joinToString(""){"%02x".format(it)}==item.sha){"APK SHA-256 mismatch"};trace("download","SHA-256 verified");stage="archive"
            // Android's parser expects an APK filename; only promote after byte integrity passes.
            require(partial.renameTo(apk)){"Could not save verified APK"};val problem=verificationFailure(item);require(problem==null){problem?:"APK verification failed"};rememberOffer(item)
            trace("archive","APK identity verified");finish("Verified update ready. Select Install update."){
                ready=true
                if(installAfter&&canPresent())main.post{if(!closed&&InstallRecovery.mayContinue(true,isReady(),canPresent(),busy,installationPending()))install()}
            }
        }catch(e:Exception){val reason=e.message?.takeIf{it in UpdateVerification.localReasons}?:safeError(e);trace(stage,if(reason=="Insufficient storage")reason else safeError(e));partial.delete();apk.delete();forgetOffer();finish("APK $stage failed: $reason. Existing Kinetiq and profiles are unchanged.")}
    }}
    fun isReady()=ready&&apk.isFile
    fun installationPending()=standardActive||installPreferences.getLong("pendingBuild",-1L)>0L
    fun canCancelInstallation()=installationPending()&&!standardActive&&!busy&&installPreferences.getInt("lastStatus",Int.MIN_VALUE)!=PackageInstaller.STATUS_SUCCESS
    fun hasConfirmation()=UpdateInstallReceiver.confirmation(installPreferences.getInt("session",-1))!=null
    fun primaryAction(){
        if(busy||closed)return
        if(installationPending()){if(hasConfirmation())continueConfirmation();return}
        if(isReady())install()else download(installAfter=true)
    }
    fun install()=startInstall(InstallRecovery.Route.SESSION)
    fun installFallback()=startInstall(InstallRecovery.Route.STANDARD)
    private fun startInstall(route:InstallRecovery.Route){
        if(closed||!InstallRecovery.mayContinue(true,isReady(),canPresent(),busy,installationPending()))return
        if(!pm.canRequestPackageInstalls()){requestPermission(route);return}
        if(route==InstallRecovery.Route.SESSION)installSession()else installLegacy()
    }
    fun requestPermission()=requestPermission(null)
    private fun requestPermission(route:InstallRecovery.Route?){
        if(busy||closed||installationPending())return
        if(pm.canRequestPackageInstalls()){status="Kinetiq has permission to install updates.";changed();return}
        permissionRoute=route;permissionPaused=false
        trace("install","Permission required");preferences.edit().putBoolean("awaitingPermission",true).apply()
        status="Allow Kinetiq in Fire TV Settings > My Fire TV > Developer options > Install unknown apps, then return."
        changed()
        runCatching{activity.startActivity(Intent(Settings.ACTION_MANAGE_UNKNOWN_APP_SOURCES,Uri.parse("package:${activity.packageName}")))}.onFailure{
            permissionRoute=null;preferences.edit().remove("awaitingPermission").apply()
            status="Fire OS could not open this setting. Enable Install unknown apps for Kinetiq manually, then retry.";changed()
        }
    }
    fun onPause(){if(preferences.getBoolean("awaitingPermission",false))permissionPaused=true}
    fun onResume(){
        if(closed)return
        reconcileInstall()
        if(preferences.getBoolean("awaitingPermission",false)&&(permissionPaused||permissionRoute==null)){
            val route=permissionRoute;permissionRoute=null;permissionPaused=false
            preferences.edit().remove("awaitingPermission").apply()
            val allowed=pm.canRequestPackageInstalls()
            status=if(allowed)if(isReady())"Installation permission granted. Verified APK is ready." else "Installation permission granted. Check for an update." else "Installation permission is still off for Kinetiq. Enable it in Fire TV Developer options."
            changed()
            if(route!=null&&InstallRecovery.mayContinue(allowed,isReady(),canPresent(),busy,installationPending()))startInstall(route)
        }
        maybeConfirm()
    }
    private fun maybeConfirm(){
        val id=installPreferences.getInt("session",-1)
        if(!busy&&id>=0&&id==autoConfirmSession&&hasConfirmation()&&canPresent()){
            autoConfirmSession=-1;continueConfirmation()
        }
    }
    fun continueConfirmation(){
        if(busy||closed||!canPresent())return
        val id=installPreferences.getInt("session",-1)
        val confirmation=UpdateInstallReceiver.confirmation(id)?:return
        autoConfirmSession=-1
        try{
            activity.startActivity(confirmation)
            status="Complete the Fire OS installation confirmation.";changed()
        }catch(e:Exception){
            trace("install",safeError(e));status="Fire OS could not open confirmation. Cancel the pending installation and try the standard installer.";changed()
        }
    }
    private fun clearAttempt(message:String){
        val id=installPreferences.getInt("session",-1)
        UpdateInstallReceiver.clearConfirmation(id);autoConfirmSession=-1;standardActive=false
        installPreferences.edit().remove("session").remove("pendingBuild").remove("route").remove("startedAt").putString("message",message).apply()
        status=message
    }
    private fun reconcileInstall(){
        val pending=installPreferences.getLong("pendingBuild",-1L)
        if(pending<=0)return
        val id=installPreferences.getInt("session",-1)
        val exists=id>=0&&runCatching{pm.packageInstaller.getSessionInfo(id)!=null}.getOrDefault(false)
        val started=installPreferences.getLong("startedAt",0L)
        val result=InstallRecovery.reconcile(pending,build,id>=0,exists,standardActive,installPreferences.getInt("lastStatus",Int.MIN_VALUE)==PackageInstaller.STATUS_SUCCESS,started,System.currentTimeMillis())
        when(result){
            InstallRecovery.State.INSTALLED->{ready=false;offer=null;forgetOffer();apk.delete();clearAttempt("Kinetiq update installed successfully.");changed()}
            InstallRecovery.State.RETRY->{clearAttempt("Previous installation did not complete. Retry the verified APK or choose the standard installer.");changed();if(offer==null&&!busy)check()}
            InstallRecovery.State.WAITING->{
                status=installPreferences.getString("message","Complete the installation or cancel to retry.")?:status;changed()
                if(installationPending()&&installPreferences.getInt("lastStatus",Int.MIN_VALUE)==PackageInstaller.STATUS_SUCCESS)main.postDelayed({if(!closed)reconcileInstall()},InstallRecovery.SUCCESS_GRACE_MS+100L)
            }
            InstallRecovery.State.IDLE->Unit
        }
    }
    fun cancelInstallation(){
        if(closed||!canCancelInstallation())return
        val id=installPreferences.getInt("session",-1)
        if(id>=0){
            val failure=runCatching{if(pm.packageInstaller.getSessionInfo(id)!=null)pm.packageInstaller.abandonSession(id)}.exceptionOrNull()
            if(failure!=null){status="Fire OS is still processing the installation. Return after it finishes.";changed();return}
        }
        clearAttempt("Installation cancelled. Verified APK retained for retry.");changed();if(offer==null)check()
    }
    private fun installSession(){
        val item=offer?:return;busy=true;status="Preparing verified APK installation…";changed()
        io.execute{
            var sessionId=-1
            try{
                val failure=verificationFailure(item);require(failure==null){failure?:"APK verification failed"}
                require(directory.usableSpace>=UpdateVerification.minimumInstallSpace(item.bytes)){"Insufficient storage"}
                val params=PackageInstaller.SessionParams(PackageInstaller.SessionParams.MODE_FULL_INSTALL).apply{setAppPackageName(activity.packageName);setSize(apk.length());if(Build.VERSION.SDK_INT>=31)setRequireUserAction(PackageInstaller.SessionParams.USER_ACTION_REQUIRED)}
                sessionId=pm.packageInstaller.createSession(params)
                pm.packageInstaller.openSession(sessionId).use{session->
                    session.openWrite("base.apk",0,apk.length()).use{out->apk.inputStream().use{it.copyTo(out)};session.fsync(out)}
                    check(!closed&&!Thread.currentThread().isInterrupted)
                    val intent=Intent(activity,UpdateInstallReceiver::class.java).setAction(UpdateInstallReceiver.ACTION)
                    val flags=PendingIntent.FLAG_UPDATE_CURRENT or if(Build.VERSION.SDK_INT>=31)PendingIntent.FLAG_MUTABLE else 0
                    val callback=PendingIntent.getBroadcast(activity,sessionId,intent,flags)
                    check(installPreferences.edit().putInt("session",sessionId).putLong("pendingBuild",item.build).putString("route","session").putLong("startedAt",System.currentTimeMillis()).remove("lastStatus").putString("message","Waiting for Fire OS installer…").commit())
                    session.commit(callback.intentSender);trace("install","Session committed")
                }
                val committed=sessionId
                finish(installPreferences.getString("message","Waiting for Fire OS installation confirmation.")?:"Waiting for Fire OS installation confirmation."){
                    status=installPreferences.getString("message",status)?:status
                    autoConfirmSession=committed;maybeConfirm()
                }
            }catch(e:Exception){
                if(sessionId>=0)runCatching{pm.packageInstaller.abandonSession(sessionId)}
                val reason=e.message?.takeIf{it in UpdateVerification.localReasons}?:safeError(e);trace("install",reason)
                finish("Session installation failed: $reason. Try the standard installer."){
                    clearAttempt(status)
                    if(reason in UpdateVerification.integrityReasons){ready=false;forgetOffer();apk.delete()}
                }
            }
        }
    }
    @Suppress("DEPRECATION")
    private fun installLegacy(){
        val item=offer?:return;busy=true;status="Rechecking APK before installation…";changed()
        io.execute{
            try{
                val problem=verificationFailure(item);require(problem==null){problem?:"APK verification failed"}
                require(directory.usableSpace>=UpdateVerification.minimumInstallSpace(item.bytes)){"Insufficient storage"}
                finish("Opening Fire OS installer…"){
                    if(!canPresent()){status="Verified APK ready. Return to Update Center to install.";return@finish}
                    try{
                        val uri=FileProvider.getUriForFile(activity,"${activity.packageName}.updates",apk)
                        fun grant(intent:Intent)=intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION).apply{clipData=android.content.ClipData.newRawUri("Kinetiq APK",uri)}
                        val direct=grant(Intent(Intent.ACTION_INSTALL_PACKAGE).setData(uri).putExtra(Intent.EXTRA_RETURN_RESULT,true))
                        check(installPreferences.edit().remove("session").remove("lastStatus").putLong("pendingBuild",item.build).putString("route","standard").putLong("startedAt",System.currentTimeMillis()).putString("message","Waiting for Fire OS installer…").commit())
                        standardActive=true
                        try{activity.startActivityForResult(direct,INSTALL_REQUEST)}catch(_:android.content.ActivityNotFoundException){activity.startActivityForResult(grant(Intent(Intent.ACTION_VIEW).setDataAndType(uri,"application/vnd.android.package-archive")),INSTALL_REQUEST)}
                        trace("install","Standard installer opened");status="Complete the Fire OS installation confirmation."
                    }catch(e:Exception){trace("install",safeError(e));clearAttempt("Fire OS could not open the standard installer. Try the session installer or Downloader.")}
                }
            }catch(e:Exception){
                val reason=e.message?.takeIf{it in UpdateVerification.localReasons}?:safeError(e);trace("archive",reason)
                finish("APK preparation failed: $reason."){if(reason in UpdateVerification.integrityReasons){ready=false;forgetOffer();apk.delete()}}
            }
        }
    }
    fun onInstallerResult(resultCode:Int){
        if(!standardActive&&installPreferences.getString("route",null)!="standard")return
        standardActive=false
        val pending=installPreferences.getLong("pendingBuild",-1L)
        if(pending<=0)return
        val installedNow=UpdateVerification.installedTarget(pending,build)
        if(installedNow){ready=false;offer=null;forgetOffer();apk.delete();clearAttempt("Kinetiq update installed successfully.")}
        else if(resultCode==Activity.RESULT_OK){
            status="Installer reports success. Checking installed build…"
            installPreferences.edit().putInt("lastStatus",PackageInstaller.STATUS_SUCCESS).putLong("startedAt",System.currentTimeMillis()).putString("message",status).apply()
        }else clearAttempt(if(resultCode==Activity.RESULT_CANCELED)"Installation not completed. Retry Install update or try the other installer." else "Installer returned; installed version has not changed. Retry or use the other installer.")
        trace("installerResult",if(installedNow)"Already current" else if(resultCode==Activity.RESULT_OK)"Installer status 0" else "Verification failed");changed()
    }
    fun reportInstallerCode():Int?=installPreferences.getInt("lastStatus",Int.MIN_VALUE).takeIf{it!=Int.MIN_VALUE}
    fun clean(){if(busy||installationPending())return;apk.delete();partial.delete();forgetOffer();ready=false;status="Temporary APK removed.";changed()}
    fun close(){closed=true;main.removeCallbacksAndMessages(null);installPreferences.unregisterOnSharedPreferenceChangeListener(installListener);io.shutdownNow()}
    init {
        directory.mkdirs();partial.delete()
        // Restore only allowlisted diagnostic categories, not raw messages or URLs.
        preferences.all.forEach{(key,value)->if(key.startsWith("trace:")&&value is String&&DeveloperReportPolicy.result(value)!=null)SourceLab.record("updater",key.removePrefix("trace:"),value)}
        val pending=installPreferences.getLong("pendingBuild",-1L)
        if(UpdateVerification.installedTarget(pending,build)){
            apk.delete();forgetOffer();installPreferences.edit().remove("pendingBuild").remove("session").remove("lastStatus").remove("route").remove("startedAt").putString("message","Kinetiq update installed successfully.").apply();status="Kinetiq update installed successfully."
        }else if(pending<=0&&storedOffer()==null){apk.delete();forgetOffer()}
        if(pending>0&&!UpdateVerification.installedTarget(pending,build))status=installPreferences.getString("message","Previous installation pending.")?:status
        installPreferences.registerOnSharedPreferenceChangeListener(installListener)
    }
    companion object{const val INSTALL_REQUEST=705}
}
