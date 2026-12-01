package com.kinetiq.player.fireos

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.pm.PackageInstaller

/** Receives status only from the explicit, app-owned PackageInstaller PendingIntent. */
class UpdateInstallReceiver:BroadcastReceiver(){
    override fun onReceive(context:Context,intent:Intent){
        if(intent.action!=ACTION)return
        val prefs=context.getSharedPreferences(PREFS,Context.MODE_PRIVATE)
        val expected=prefs.getInt("session",-1)
        if(expected<0||intent.getIntExtra(PackageInstaller.EXTRA_SESSION_ID,-2)!=expected)return
        val code=intent.getIntExtra(PackageInstaller.EXTRA_STATUS,PackageInstaller.STATUS_FAILURE)
        val status=when(code){
            PackageInstaller.STATUS_PENDING_USER_ACTION -> "Complete the Fire OS installation confirmation."
            PackageInstaller.STATUS_SUCCESS -> "Update installed successfully."
            PackageInstaller.STATUS_FAILURE_ABORTED -> "Installation cancelled. Existing profiles are unchanged."
            PackageInstaller.STATUS_FAILURE_BLOCKED -> "Installation blocked by Fire OS. Check install permission."
            PackageInstaller.STATUS_FAILURE_CONFLICT -> "Installation conflict: check installed signing identity and package."
            PackageInstaller.STATUS_FAILURE_INCOMPATIBLE -> "APK incompatible with this device or OS."
            PackageInstaller.STATUS_FAILURE_INVALID -> "Fire OS rejected the APK as invalid."
            PackageInstaller.STATUS_FAILURE_STORAGE -> "Insufficient device storage for installation."
            else -> "Installation failed (status $code). Existing app data is unchanged."
        }
        SourceLab.record("updater","installerResult","Installer status $code")
        prefs.edit().putInt("lastStatus",code).putString("message",status).apply { if(code!=PackageInstaller.STATUS_PENDING_USER_ACTION)remove("session");if(code!=PackageInstaller.STATUS_PENDING_USER_ACTION&&code!=PackageInstaller.STATUS_SUCCESS)remove("pendingBuild") }.apply()
        if(code==PackageInstaller.STATUS_PENDING_USER_ACTION){
            @Suppress("DEPRECATION") val confirmation=intent.getParcelableExtra<Intent>(Intent.EXTRA_INTENT)
            runCatching{requireNotNull(confirmation);context.startActivity(confirmation.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))}.onFailure{
                prefs.edit().putString("message","Fire OS did not open the confirmation. Return to Update Center and use the standard installer.").apply()
                runCatching{context.packageManager.packageInstaller.abandonSession(expected)}
                prefs.edit().remove("session").remove("pendingBuild").apply()
            }
        }
    }
    companion object{
        const val ACTION="com.kinetiq.player.fireos.UPDATE_INSTALL_RESULT"
        const val PREFS="kinetiq_install_session"
    }
}
