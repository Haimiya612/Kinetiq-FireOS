package com.kinetiq.player.fireos
import android.content.*
import android.os.*

/** One-shot isolated diagnostic. Never auto-executes downloaded modules. */
class RuntimeProbe(private val context:Context){
    private val main=Handler(Looper.getMainLooper());private var connection:ServiceConnection?=null;private var generation=0
    fun close(){generation++;main.removeCallbacksAndMessages(null);connection?.let{runCatching{context.unbindService(it)}};connection=null}
    fun run(script:String,handler:String,arg:String,finished:(Boolean,String)->Unit){
        close();val attempt=generation;if(script.length>RuntimeCore.MAX_SCRIPT){finished(false,"Script exceeds isolated diagnostic limit");return}
        fun complete(ok:Boolean,value:String){if(connection==null||generation!=attempt)return;close();finished(ok,value)}
        val receiver=Messenger(Handler(Looper.getMainLooper()){msg->complete(msg.data.getBoolean("ok"),msg.data.getString("result")?:"");true})
        val c=object:ServiceConnection{
            override fun onServiceConnected(name:ComponentName,binder:IBinder){try{Messenger(binder).send(Message.obtain(null,1).apply{replyTo=receiver;data=Bundle().apply{putString("script",script);putString("handler",handler);putString("arg",arg)}})}catch(e:Exception){complete(false,"Runtime connection failed")}}
            override fun onServiceDisconnected(name:ComponentName){complete(false,"Runtime disconnected")}
            override fun onNullBinding(name:ComponentName){complete(false,"Runtime unavailable")}
            override fun onBindingDied(name:ComponentName){complete(false,"Runtime stopped")}
        };connection=c
        try{if(!context.bindService(Intent(context,RuntimeService::class.java),c,Context.BIND_AUTO_CREATE)){complete(false,"Could not bind isolated runtime");return}}catch(e:Exception){complete(false,"Could not bind isolated runtime");return}
        main.postDelayed({complete(false,"Runtime timed out")},5000)
    }
}
