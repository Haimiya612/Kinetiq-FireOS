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

/** Public stable releases only; download is explicit and Android performs final installation. */
class UpdateCenter(private val activity:Activity,private val changed:()->Unit) {
    private val io=Executors.newSingleThreadExecutor()
    private val directory=File(activity.cacheDir,"kinetiq-updates")
    private val apk=File(directory,"Kinetiq.apk")
    private val partial=File(directory,"Kinetiq.part")
    private val pm=activity.packageManager
    private val installed:PackageInfo get()=pm.getPackageInfo(activity.packageName,PackageManager.GET_SIGNING_CERTIFICATES)
    val version:String get()=installed.versionName?:"0.0.0"
    val build:Long get()=installed.longVersionCode
    private fun cert(info:PackageInfo):String {val signers=info.signingInfo?.apkContentsSigners?:error("Missing signing identity");require(signers.size==1);return ModuleContract.digest(signers.single().toByteArray())}
    var status="Check for a new stable Kinetiq release.";private set
    var offer:UpdateOffer?=null;private set
    var busy=false;private set
    private var ready=false
    @Volatile private var checkedAt=0L
    @Volatile private var closed=false
    fun automaticCheck(){if(checkedAt==0L||System.currentTimeMillis()-checkedAt>6*60*60*1000L)check()}
    private fun finish(message:String,action:()->Unit={}) {activity.runOnUiThread{if(!closed&&!activity.isDestroyed&&!activity.isFinishing){busy=false;status=message;action();changed()}}}
    fun check(){if(busy||closed)return;busy=true;status="Checking Kinetiq releases…";offer=null;ready=false;changed();io.execute{
        try {val result=UpdateContract.parse(Network.bytes(UpdateContract.API,512*1024).toString(Charsets.UTF_8));checkedAt=System.currentTimeMillis()
            when { !UpdateContract.newer(result,version,build)->finish("You are on the latest compatible version.")
                result.certificate!=cert(installed)->finish("A new release exists, but its signing key differs. Use the same permanent signing key for in-place updates. No data has been changed.")
                else->finish("Update available • ${result.version} (build ${result.build})"){offer=result} }
        }catch(e:Exception){finish("No verified stable release available, or GitHub is unreachable. Temporary test builds cannot reliably update in place.")}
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
        }catch(e:Exception){partial.delete();apk.delete();finish("Update rejected or download failed. Existing Kinetiq and profiles are unchanged.")}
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
