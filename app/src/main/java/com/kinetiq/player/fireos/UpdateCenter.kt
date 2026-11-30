package com.kinetiq.player.fireos

import android.app.Activity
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

/** Stable and test release discovery; only same-signer APKs may be installed. */
class UpdateCenter(private val activity:Activity,private val changed:()->Unit) {
    private val io=Executors.newSingleThreadExecutor()
    private val directory=File(activity.cacheDir,"kinetiq-updates")
    private val apk=File(directory,"Kinetiq.apk")
    private val partial=File(directory,"Kinetiq.part")
    private val pm=activity.packageManager
    private val preferences=activity.getSharedPreferences("kinetiq_update_preferences",android.content.Context.MODE_PRIVATE)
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
    private fun finish(message:String,action:()->Unit={}) {activity.runOnUiThread{if(!closed&&!activity.isDestroyed&&!activity.isFinishing){busy=false;status=message;action();changed()}}}
    fun check(){if(busy||closed||isReady())return;busy=true;status="Checking Kinetiq releases…";offer=null;ready=false;changed();io.execute{
        try {
            val releases=UpdateContract.parseList(Network.bytes(UpdateContract.API,2*1024*1024).toString(Charsets.UTF_8)).toMutableList()
            // A stable release may be older than the bounded release list.
            if(releases.none { !it.test }) {
                runCatching { UpdateContract.parse(Network.bytes(UpdateContract.LATEST_STABLE,512*1024).toString(Charsets.UTF_8)) }.getOrNull()?.let { releases.add(it) }
            }
            val result=UpdateSelection.choose(releases,version,build,cert(installed));checkedAt=System.currentTimeMillis()
            val available=result.compatible;val newest=result.newest
            when {
                available!=null -> finish("${if(available.test) "Test update" else "Update"} available • ${available.version} (build ${available.build}). Signing certificate matches."){offer=available;if(autoDownload&&!available.test)android.os.Handler(android.os.Looper.getMainLooper()).post{if(!closed&&!activity.isFinishing&&!activity.isDestroyed&&!busy&&!isReady())download()}}
                newest!=null -> finish("Kinetiq ${newest.version} (build ${newest.build}) is published, but its signing certificate differs from this installation. A matching APK is required. Do not uninstall if you need your local profiles.")
                releases.isEmpty() -> finish("No release with valid Kinetiq APK metadata was found. Check GitHub Releases and the build summary.")
                else -> finish("No newer verified Kinetiq release found (installed $version / $build).")
            }
        }catch(e:Exception){
            val detail=when {
                e is java.io.IOException && e.message?.contains("HTTP 403")==true -> "GitHub denied the request or its API quota was reached."
                e is java.io.IOException && (e.message?.contains("HTTP 429")==true || e.message?.contains("cooldown",ignoreCase=true)==true) -> "GitHub rate limit. Retry later."
                e is java.io.IOException -> "GitHub connection failed (${e.javaClass.simpleName})."
                else -> "Release metadata or installed signing identity could not be verified."
            }
            finish(detail+" Existing Kinetiq is unchanged.")
        }
    }}
    fun download(){val item=offer?:return;if(busy||closed)return;busy=true;ready=false;status="Downloading and verifying Kinetiq…";changed();io.execute{
        try {directory.mkdirs();partial.delete();apk.delete();require(directory.usableSpace>item.bytes*2+20*1024*1024)
            val hash=MessageDigest.getInstance("SHA-256");var size=0L
            Network.client.newCall(Request.Builder().url(item.url).build()).execute().use{r->require(r.isSuccessful);val body=requireNotNull(r.body);body.byteStream().use{input->partial.outputStream().use{out->val buf=ByteArray(32768);while(true){val n=input.read(buf);if(n<0)break;check(!closed&&!Thread.currentThread().isInterrupted);size+=n;require(size<=item.bytes);hash.update(buf,0,n);out.write(buf,0,n)}}}}
            require(size==item.bytes&&hash.digest().joinToString(""){"%02x".format(it)}==item.sha)
            // Android's parser expects an APK filename; only promote after byte integrity passes.
            require(partial.renameTo(apk));val info=pm.getPackageArchiveInfo(apk.absolutePath,PackageManager.GET_SIGNING_CERTIFICATES)?:error("Invalid APK")
            require(info.packageName==activity.packageName&&info.longVersionCode==item.build&&info.versionName==item.version&&cert(info)==item.certificate&&cert(info)==cert(installed)&&info.longVersionCode>build)
            finish("Verified update ready. Select Install update."){ready=true}
        }catch(e:Exception){partial.delete();apk.delete();finish("APK download or integrity/signing verification failed. Check free space and retry. Existing Kinetiq and profiles are unchanged.")}
    }}
    fun isReady()=ready&&apk.isFile
    fun install(){if(!isReady()||busy)return;try{if(!pm.canRequestPackageInstalls()){activity.startActivity(Intent(Settings.ACTION_MANAGE_UNKNOWN_APP_SOURCES,Uri.parse("package:${activity.packageName}")));status="Allow Kinetiq to install apps, then return and select Install update again.";changed();return}
        val uri=FileProvider.getUriForFile(activity,"${activity.packageName}.updates",apk)
        activity.startActivity(Intent(Intent.ACTION_VIEW).setDataAndType(uri,"application/vnd.android.package-archive").addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION));status="Complete installation in the Fire OS confirmation screen.";changed()
    }catch(e:Exception){status="Fire OS could not open the installer. Use Downloader as a fallback.";changed()}}
    fun clean(){if(busy)return;apk.delete();partial.delete();ready=false;status="Temporary APK removed.";changed()}
    fun close(){closed=true;io.shutdownNow()}
    init { directory.mkdirs();partial.delete();apk.delete() }
}
