package com.kinetiq.player.fireos

import android.app.Service
import android.content.Intent
import android.os.*
import java.util.concurrent.Executors
import java.util.concurrent.ArrayBlockingQueue
import java.util.concurrent.TimeUnit

/** Isolated UID: all network requests are explicitly brokered by the app process. */
open class RuntimeService:Service(){
    private val worker=Executors.newSingleThreadExecutor()
    private val requestLock=Any()
    private val responses=ArrayBlockingQueue<Pair<String,String>>(1)
    private val messenger:Messenger by lazy { Messenger(Handler(Looper.getMainLooper()){m->
        if(m.what==4){responses.offer((m.data.getString("request")?:"") to (runCatching{RuntimePayload.read(m.data,"result",RuntimeCore.MAX_NETWORK)}.getOrDefault("{}")));return@Handler true}
        if(m.what!=1)return@Handler true
        val reply=m.replyTo ?: return@Handler true
        val script=runCatching{RuntimePayload.read(m.data,"script",RuntimeCore.MAX_SCRIPT)}.getOrDefault("");val handler=m.data.getString("handler")?:"";val arg=m.data.getString("arg")?:"";val network=m.data.getBoolean("network")
        worker.execute{
            val deadline=System.nanoTime()+(if(handler=="extractStreamUrl"||handler=="extractLiveEvent")55_000_000_000L else 30_000_000_000L)
            val result=runCatching{
                if(!network)RuntimeCore.execute(script,handler,arg) else RuntimeCore.executeNetwork(script,handler,arg){url,headers,method,body,options-> synchronized(requestLock){
                    require(System.nanoTime()<deadline&&!Thread.currentThread().isInterrupted){"Runtime budget exhausted"}
                    responses.clear()
                    val request=java.util.UUID.randomUUID().toString()
                    reply.send(Message.obtain(null,3).apply{replyTo=messenger;data=Bundle().apply{putString("request",request);putString("url",url.take(8193));putString("headers",headers.take(4097));putString("method",method.take(16));putString("body",body.take(32769));putString("options",options.take(4097))}})
                    val response=responses.poll(18,TimeUnit.SECONDS)?:error("Network broker timed out");require(response.first==request){"Stale network reply"};response.second
                }}
            }
            val answer=Message.obtain(null,2).apply{data=Bundle().apply{putBoolean("ok",result.isSuccess)}}
            runCatching{RuntimePayload.send(answer.data,"result",result.getOrNull()?:RuntimeCore.diagnostic(result.exceptionOrNull()?:IllegalStateException()),RuntimeCore.MAX_RESULT){reply.send(answer)}}
        };true
    }) }
    override fun onBind(intent:Intent):IBinder=messenger.binder
    override fun onDestroy(){worker.shutdownNow();super.onDestroy()}
}

/** Separate isolated UID/process for the second search lane on API 28. */
class RuntimeSearchService:RuntimeService()
