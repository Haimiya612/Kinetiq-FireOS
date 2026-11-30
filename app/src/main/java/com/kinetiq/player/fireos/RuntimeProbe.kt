package com.kinetiq.player.fireos
import android.content.*
import android.os.*

/** One-shot isolated handler with optional, explicitly scoped network broker. */
class RuntimeProbe(private val context:Context){
    private val broker=java.util.concurrent.Executors.newSingleThreadExecutor();private val main=Handler(Looper.getMainLooper());private var connection:ServiceConnection?=null;@Volatile private var generation=0
    var lastNetworkDiagnostic:String="";private set
    fun close(){generation++;main.removeCallbacksAndMessages(null);connection?.let{runCatching{context.unbindService(it)}};connection=null}
    fun run(script:String,handler:String,arg:String,finished:(Boolean,String)->Unit)=start(script,handler,arg,null,finished)
    fun network(module:ReviewedModule,handler:String,args:String,finished:(Boolean,String)->Unit)=start(module.script,handler,args,ModuleBridge(module),finished)
    fun destroy(){close();broker.shutdownNow()}
    private fun start(script:String,handler:String,arg:String,bridge:ModuleBridge?,finished:(Boolean,String)->Unit){
        close();lastNetworkDiagnostic="";val attempt=generation;if(script.length>RuntimeCore.MAX_SCRIPT){finished(false,"Script exceeds isolated diagnostic limit");return}
        fun complete(ok:Boolean,value:String){if(connection==null||generation!=attempt)return;lastNetworkDiagnostic=bridge?.diagnostic.orEmpty();close();finished(ok,if(!ok&&lastNetworkDiagnostic.isNotBlank()) "$value • $lastNetworkDiagnostic" else value)}
        val receiver=Messenger(Handler(Looper.getMainLooper()){msg->
            if(generation!=attempt)return@Handler true
            if(msg.what==3&&bridge!=null){val d=msg.data;val target=msg.replyTo;broker.execute{if(generation!=attempt)return@execute;val result=bridge.fetch(d.getString("url")?:"",d.getString("headers")?:"{}",d.getString("method")?:"",d.getString("body")?:"",d.getString("options")?:"{}");runCatching{target?.send(Message.obtain(null,4).apply{data=Bundle().apply{putString("request",d.getString("request"));putString("result",result)}})}}}
            else if(msg.what==2)complete(msg.data.getBoolean("ok"),msg.data.getString("result")?:"");true})
        val c=object:ServiceConnection{
            override fun onServiceConnected(name:ComponentName,binder:IBinder){try{Messenger(binder).send(Message.obtain(null,1).apply{replyTo=receiver;data=Bundle().apply{putBoolean("network",bridge!=null);putString("script",script);putString("handler",handler);putString("arg",arg)}})}catch(e:Exception){complete(false,"Runtime connection failed")}}
            override fun onServiceDisconnected(name:ComponentName){complete(false,"Runtime disconnected")}
            override fun onNullBinding(name:ComponentName){complete(false,"Runtime unavailable")}
            override fun onBindingDied(name:ComponentName){complete(false,"Runtime stopped")}
        };connection=c
        try{if(!context.bindService(Intent(context,RuntimeService::class.java),c,Context.BIND_AUTO_CREATE)){complete(false,"Could not bind isolated runtime");return}}catch(e:Exception){complete(false,"Could not bind isolated runtime");return}
        main.postDelayed({complete(false,"Runtime timed out")},if(bridge==null)5000L else 30000L)
    }
}
