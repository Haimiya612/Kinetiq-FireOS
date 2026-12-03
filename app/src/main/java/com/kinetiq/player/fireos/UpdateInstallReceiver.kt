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
            PackageInstaller.STATUS_SUCCESS -> "Installer reports success. Checking installed build…"
            PackageInstaller.STATUS_FAILURE_ABORTED -> "Installation cancelled. Existing profiles are unchanged."
            PackageInstaller.STATUS_FAILURE_BLOCKED -> "Installation blocked by Fire OS. Check install permission."
            PackageInstaller.STATUS_FAILURE_CONFLICT -> "Installation conflict: check installed signing identity and package."
            PackageInstaller.STATUS_FAILURE_INCOMPATIBLE -> "APK incompatible with this device or OS."
            PackageInstaller.STATUS_FAILURE_INVALID -> "Fire OS rejected the APK as invalid."
            PackageInstaller.STATUS_FAILURE_STORAGE -> "Insufficient device storage for installation."
            else -> "Installation failed (status $code). Existing app data is unchanged."
        }
        // Save the system-provided confirmation in process memory before notifying the UI.
        // Never start an activity from a background receiver; the visible Update Center owns it.
        if(code==PackageInstaller.STATUS_PENDING_USER_ACTION){
            @Suppress("DEPRECATION") val confirmation=intent.getParcelableExtra<Intent>(Intent.EXTRA_INTENT)
            if(confirmation!=null)pendingConfirmation=expected to Intent(confirmation)
        }else clearConfirmation(expected)
        SourceLab.record("updater","installerResult","Installer status $code")
        val message=if(code==PackageInstaller.STATUS_PENDING_USER_ACTION&&confirmation(expected)==null)
            "Fire OS returned no confirmation. Cancel the pending installation and retry using the standard installer." else status
        prefs.edit().putInt("lastStatus",code).putString("message",message).apply {
            if(code!=PackageInstaller.STATUS_PENDING_USER_ACTION)remove("session")
            if(code==PackageInstaller.STATUS_SUCCESS)putLong("startedAt",System.currentTimeMillis())
            if(code!=PackageInstaller.STATUS_PENDING_USER_ACTION&&code!=PackageInstaller.STATUS_SUCCESS)remove("pendingBuild").remove("route").remove("startedAt")
        }.apply()
    }
    companion object{
        @Volatile private var pendingConfirmation:Pair<Int,Intent>?=null
        fun confirmation(id:Int):Intent?=pendingConfirmation?.takeIf{it.first==id}?.second?.let{Intent(it)}
        fun clearConfirmation(id:Int){if(pendingConfirmation?.first==id)pendingConfirmation=null}

        const val ACTION="com.kinetiq.player.fireos.UPDATE_INSTALL_RESULT"
        const val PREFS="kinetiq_install_session"
    }
}
