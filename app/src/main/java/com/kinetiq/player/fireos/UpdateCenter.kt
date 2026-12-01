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
class UpdateCenter(private val activity:Activity,private val changed:()->Unit) {
    private val io=Executors.newSingleThreadExecutor()
    private val directory=File(activity.cacheDir,"kinetiq-updates")
    private val apk=File(directory,"Kinetiq.apk")
    private val partial=File(directory,"Kinetiq.part")
    private val updateClient=Network.client.newBuilder().callTimeout(50,TimeUnit.SECONDS).build()
    private val downloadClient=updateClient.newBuilder().callTimeout(5,TimeUnit.MINUTES).build()
    private val pm=activity.packageManager
    private val preferences=activity.getSharedPreferences("kinetiq_update_preferences",android.content.Context.MODE_PRIVATE)
    private val installPreferences=activity.getSharedPreferences(UpdateInstallReceiver.PREFS,Context.MODE_PRIVATE)
    private val installListener=SharedPreferences.OnSharedPreferenceChangeListener { _,key -> if(key=="message"&&!closed)activity.runOnUiThread{status=installPreferences.getString("message",status)?:status;changed()} }
    val autoDownload:Boolean get()=preferences.getBoolean("autoDownload",false)
    fun setAutoDownload(value:Boolean){preferences.edit().putBoolean("autoDownload",value).apply();if(value&&offer?.test==false&&!isReady()&&!busy)download()}

    private val installed:PackageInfo get()=pm.getPackageInfo(activity.packageName,PackageManager.GET_SIGNING_CERTIFICATES)
    val version:String get()=installed.versionName?:"0.0.0"
    val build:Long get()=installed.longVersionCode
    private fun cert(info:PackageInfo):String {val signers=info.signingInfo?.apkContentsSigners?:error("Missing signing identity");require(signers.size==1);return ModuleContract.digest(signers.single().toByteArray())}
    val signerPrefix:String get()=runCatching{cert(installed).take(16)}.getOrDefault("Unavailable")
    var status="Check for a new stable Kinetiq release.";private set
    var offer:UpdateOffer?=null;private set
    var busy=false;private set
    private var ready=false
    @Volatile private var checkedAt=0L
    @Volatile private var closed=false
    fun automaticCheck(){if(checkedAt==0L||System.currentTimeMillis()-checkedAt>15*60*1000L)check()}
    private fun trace(stage:String,result:String){SourceLab.record("updater",stage,result)}
    private fun safeError(e:Throwable):String {
        val http=Regex("HTTP (\\d{3})").find(e.message.orEmpty())?.groupValues?.get(1)
        return when {http!=null->"HTTP $http";e is java.net.SocketTimeoutException->"Timeout";e is java.net.UnknownHostException->"DNS failure";e is javax.net.ssl.SSLException->"TLS failure";e is IOException->"Network or I/O failure";else->"Verification failed"}
    }
    private fun metadata(url:String,limit:Int):String {
        val request=Request.Builder().url(url).header("User-Agent","Kinetiq-FireOS/$version").header("Accept","application/json").header("Cache-Control","no-cache").build()
        return updateClient.newCall(request).execute().use{r->if(!r.isSuccessful)throw IOException("HTTP ${r.code}");val b=requireNotNull(r.body);require(b.contentLength()<=limit);val out=java.io.ByteArrayOutputStream();b.byteStream().use{input->val buf=ByteArray(8192);while(true){val n=input.read(buf);if(n<0)break;require(out.size()+n<=limit);out.write(buf,0,n)}};out.toString("UTF-8")}
    }
    private fun verifyArchive(item:UpdateOffer):Boolean {
        if(!apk.isFile||apk.length()!=item.bytes)return false
        val digest=MessageDigest.getInstance("SHA-256");apk.inputStream().use{input->val buf=ByteArray(32768);while(true){val n=input.read(buf);if(n<0)break;digest.update(buf,0,n)}}
        if(digest.digest().joinToString(""){"%02x".format(it)}!=item.sha)return false
        val info=pm.getPackageArchiveInfo(apk.absolutePath,PackageManager.GET_SIGNING_CERTIFICATES)?:return false
        return info.packageName==activity.packageName&&info.longVersionCode==item.build&&info.versionName==item.version&&cert(info)==item.certificate&&cert(info)==cert(installed)&&info.longVersionCode>build
    }
    private fun finish(message:String,action:()->Unit={}) {activity.runOnUiThread{if(!closed&&!activity.isDestroyed&&!activity.isFinishing){busy=false;status=message;action();changed()}}}
    fun check(){if(busy||closed)return;if(isReady()){status="Verified APK ready. Install it or clear the temporary APK before checking again.";changed();return};busy=true;status="Checking Kinetiq releases…";offer=null;ready=false;changed();io.execute{
        try {
            val releases=mutableListOf<UpdateOffer>()
            // Prefer a small raw feed; always fall back to the official API if stale or unavailable.
            fun fetch(stage:String,load:()->UpdateOffer):Boolean=try{releases.add(load());trace(stage,"Metadata verified");true}catch(e:Exception){trace(stage,safeError(e));false}
            fetch("releaseFeed"){UpdateContract.parseManifest(metadata(UpdateContract.MANIFEST,32768))}
            val officialChecked=if(releases.none{UpdateSelection.newer(it,version,build)&&it.certificate==cert(installed)}){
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
    fun download(){val item=offer?:return;if(busy||closed)return;busy=true;ready=false;status="Downloading and verifying Kinetiq…";changed();io.execute{
        try {directory.mkdirs();partial.delete();apk.delete();require(directory.usableSpace>item.bytes*2+20*1024*1024){"Insufficient storage"};trace("download","Started")
            val hash=MessageDigest.getInstance("SHA-256");var size=0L
            downloadClient.newCall(Request.Builder().url(item.url).header("User-Agent","Kinetiq-FireOS/$version").build()).execute().use{r->if(!r.isSuccessful)throw IOException("HTTP ${r.code}");val body=requireNotNull(r.body);body.byteStream().use{input->partial.outputStream().use{out->val buf=ByteArray(32768);while(true){val n=input.read(buf);if(n<0)break;check(!closed&&!Thread.currentThread().isInterrupted);size+=n;require(size<=item.bytes);hash.update(buf,0,n);out.write(buf,0,n)}}}}
            require(size==item.bytes&&hash.digest().joinToString(""){"%02x".format(it)}==item.sha);trace("download","SHA-256 verified")
            // Android's parser expects an APK filename; only promote after byte integrity passes.
            require(partial.renameTo(apk));val info=pm.getPackageArchiveInfo(apk.absolutePath,PackageManager.GET_SIGNING_CERTIFICATES)?:error("Invalid APK")
            require(info.packageName==activity.packageName&&info.longVersionCode==item.build&&info.versionName==item.version&&cert(info)==item.certificate&&cert(info)==cert(installed)&&info.longVersionCode>build)
            trace("archive","APK identity verified");finish("Verified update ready. Select Install update."){ready=true}
        }catch(e:Exception){val reason=if(e.message=="Insufficient storage")"Insufficient storage" else safeError(e);trace("download",reason);partial.delete();apk.delete();finish("APK download failed: $reason. Existing Kinetiq and profiles are unchanged.")}
    }}
    fun isReady()=ready&&apk.isFile
    fun install(){
        if(!isReady()||busy||closed)return
        try{
            if(!pm.canRequestPackageInstalls()){trace("install","Permission required");activity.startActivity(Intent(Settings.ACTION_MANAGE_UNKNOWN_APP_SOURCES,Uri.parse("package:${activity.packageName}")));status="Allow Kinetiq to install apps, then return and select Install update again.";changed();return}
            val previous=installPreferences.getInt("session",-1)
            if(previous>=0&&pm.packageInstaller.getSessionInfo(previous)!=null){status="Installation already pending. Complete confirmation or use the standard installer.";changed();return}
            val item=offer?:return;busy=true;status="Preparing verified APK installation…";changed()
            io.execute{
                var sessionId=-1
                try{
                    // Recheck the archive immediately before passing it to the platform installer.
                    val digest=MessageDigest.getInstance("SHA-256");apk.inputStream().use{input->val buf=ByteArray(32768);while(true){val n=input.read(buf);if(n<0)break;digest.update(buf,0,n)}}
                    require(apk.length()==item.bytes&&digest.digest().joinToString(""){"%02x".format(it)}==item.sha)
                    val info=pm.getPackageArchiveInfo(apk.absolutePath,PackageManager.GET_SIGNING_CERTIFICATES)?:error("Invalid APK")
                    require(info.packageName==activity.packageName&&info.longVersionCode==item.build&&info.longVersionCode>build&&cert(info)==cert(installed))
                    val params=PackageInstaller.SessionParams(PackageInstaller.SessionParams.MODE_FULL_INSTALL).apply{setAppPackageName(activity.packageName);setSize(apk.length());if(Build.VERSION.SDK_INT>=31)setRequireUserAction(PackageInstaller.SessionParams.USER_ACTION_REQUIRED)}
                    sessionId=pm.packageInstaller.createSession(params)
                    pm.packageInstaller.openSession(sessionId).use{session->
                        session.openWrite("base.apk",0,apk.length()).use{out->apk.inputStream().use{it.copyTo(out)};session.fsync(out)}
                        val intent=Intent(activity,UpdateInstallReceiver::class.java).setAction(UpdateInstallReceiver.ACTION)
                        val flags=PendingIntent.FLAG_UPDATE_CURRENT or if(Build.VERSION.SDK_INT>=31)PendingIntent.FLAG_MUTABLE else 0
                        val callback=PendingIntent.getBroadcast(activity,sessionId,intent,flags)
                        check(installPreferences.edit().putInt("session",sessionId).remove("lastStatus").putString("message","Waiting for Fire OS installer…").commit())
                        session.commit(callback.intentSender);trace("install","Session committed")
                    }
                    finish(installPreferences.getString("message","Waiting for Fire OS installation confirmation.")?:"Waiting for Fire OS installation confirmation.")
                }catch(e:Exception){if(sessionId>=0)runCatching{pm.packageInstaller.abandonSession(sessionId)};installPreferences.edit().remove("session").apply();trace("install",safeError(e));finish("Session installer could not start. Use Standard installer below; keep Kinetiq installed.")}
            }
        }catch(e:Exception){trace("install",safeError(e));busy=false;status="Fire OS could not prepare installation. Use Standard installer below.";changed()}
    }
    fun installLegacy(){if(!isReady()||busy)return;try{
        val prior=installPreferences.getInt("session",-1);if(prior>=0)runCatching{pm.packageInstaller.abandonSession(prior)};installPreferences.edit().remove("session").apply()
        if(!pm.canRequestPackageInstalls()){trace("install","Permission required");activity.startActivity(Intent(Settings.ACTION_MANAGE_UNKNOWN_APP_SOURCES,Uri.parse("package:${activity.packageName}")));return}
        val uri=FileProvider.getUriForFile(activity,"${activity.packageName}.updates",apk)
        activity.startActivity(Intent(Intent.ACTION_VIEW).setDataAndType(uri,"application/vnd.android.package-archive").addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION));trace("install","Standard installer opened");status="Complete installation in the Fire OS confirmation screen.";changed()
    }catch(e:Exception){trace("install",safeError(e));status="Fire OS could not open the standard installer. Use Downloader as a fallback.";changed()}}
    fun reportInstallerCode():Int?=installPreferences.getInt("lastStatus",Int.MIN_VALUE).takeIf{it!=Int.MIN_VALUE}
    fun clean(){if(busy)return;apk.delete();partial.delete();ready=false;status="Temporary APK removed.";changed()}
    fun close(){closed=true;installPreferences.unregisterOnSharedPreferenceChangeListener(installListener);io.shutdownNow()}
    init { directory.mkdirs();partial.delete();installPreferences.registerOnSharedPreferenceChangeListener(installListener) }
}
