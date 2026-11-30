package com.kinetiq.player.fireos

import android.app.Service
import android.content.Intent
import android.os.*
import java.util.concurrent.Executors

/** Android isolated UID: no app private storage, credentials, or INTERNET permission. */
class RuntimeService:Service(){
    private val worker=Executors.newSingleThreadExecutor()
    private val messenger=Messenger(Handler(Looper.getMainLooper()){m->
        val reply=m.replyTo ?: return@Handler true
        val script=m.data.getString("script")?:"";val handler=m.data.getString("handler")?:"";val arg=m.data.getString("arg")?:""
        worker.execute{
            val result=runCatching{RuntimeCore.execute(script,handler,arg)}
            val answer=Message.obtain(null,2).apply{data=Bundle().apply{putBoolean("ok",result.isSuccess);putString("result",result.getOrNull()?:"Runtime rejected the request or needs an unsupported bridge.")}}
            runCatching{reply.send(answer)}
        };true
    })
    override fun onBind(intent:Intent):IBinder=messenger.binder
    override fun onDestroy(){worker.shutdownNow();super.onDestroy()}
}
