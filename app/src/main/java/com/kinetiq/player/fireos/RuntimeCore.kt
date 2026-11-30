package com.kinetiq.player.fireos

import org.mozilla.javascript.Context
import org.mozilla.javascript.ContextFactory
import org.mozilla.javascript.ContextAction
import org.mozilla.javascript.ScriptableObject
import org.mozilla.javascript.Function
import org.mozilla.javascript.BaseFunction
import org.mozilla.javascript.Scriptable

/** Pure interpreter, no Java access. Network operations use an explicit callback in the isolated service. */
object RuntimeCore {
    private val BOOTSTRAP="""
      function fetchv2(url,headers,method,body,options){
        return Promise.resolve().then(function(){
          var r=JSON.parse(__kinetiqFetchNative(String(url),JSON.stringify(headers||{}),String(method||'GET'),String(body||''),JSON.stringify(options||{})));
          if(r.error) throw new Error(r.error);
          var h=r.headers||{}; Object.defineProperty(h,'get',{value:function(n){return h[String(n).toLowerCase()]||null;}});
          Object.defineProperty(h,'has',{value:function(n){return h.get(n)!==null;}}); r.headers=h; r.text=function(){return Promise.resolve(r.body);}; r.json=function(){return Promise.resolve(JSON.parse(r.body));}; return r;
        });
      }
      function fetch(url,options){options=options||{};return fetchv2(url,options.headers,options.method,options.body,{followRedirects:options.redirect!=='manual'});}
    """.trimIndent()
    private class Limit: Error("Runtime budget exceeded")
    private class HandlerMissing: IllegalStateException("Handler missing")
    private class PromiseFailed: IllegalStateException("Handler promise rejected")
    private class PromisePending: IllegalStateException("Handler promise did not complete")
    fun diagnostic(error:Throwable):String = when(error){
        is Limit -> "JavaScript execution budget exceeded"
        is HandlerMissing -> "Required JavaScript handler missing"
        is PromiseFailed -> "JavaScript handler promise rejected"
        is PromisePending -> "JavaScript promise did not complete"
        is org.mozilla.javascript.EvaluatorException -> "JavaScript syntax unsupported or invalid"
        is org.mozilla.javascript.EcmaError -> "JavaScript runtime API or type unsupported"
        is org.mozilla.javascript.JavaScriptException -> "JavaScript handler threw an exception"
        else -> "Runtime result invalid or unsupported"
    }
    const val MAX_SCRIPT=256*1024
    const val MAX_RESULT=128*1024
    val handlers=setOf("searchResults","extractDetails","extractEpisodes","extractStreamUrl","liveHome")
    fun execute(script:String,handler:String,arg:String):String = run(script,handler,arg,false,null)
    fun executeNetwork(script:String,handler:String,args:String,fetch:(String,String,String,String,String)->String):String = run(script,handler,args,true,fetch)
    private fun run(script:String,handler:String,arg:String,array:Boolean,fetch:((String,String,String,String,String)->String)?):String {
        require(script.length<=MAX_SCRIPT && arg.length<=8192 && handler in handlers)
        val deadline=System.nanoTime()+if(fetch==null)2_000_000_000L else 25_000_000_000L
        var instructions=0L
        val factory=object:ContextFactory(){
            override fun makeContext():Context=super.makeContext().apply{
                optimizationLevel=-1;languageVersion=Context.VERSION_ES6;instructionObserverThreshold=1000
                maximumInterpreterStackDepth=128;setClassShutter{false}
            }
            override fun observeInstructionCount(cx:Context,count:Int){instructions+=count;if(instructions>2_000_000||System.nanoTime()>deadline||Thread.currentThread().isInterrupted)throw Limit()}
        }
        return factory.call(ContextAction<String>{cx->
            val scope=cx.initSafeStandardObjects()
            cx.evaluateString(scope,"var globalThis = this; var console={log:function(){},warn:function(){},error:function(){}};", "bootstrap",1,null)
            if(fetch!=null){
                val bridge=object:BaseFunction(){
                    override fun call(cx:Context,scope:Scriptable,thisObj:Scriptable,args:Array<out Any>):Any {
                        require(args.size==5)
                        return fetch(Context.toString(args[0]),Context.toString(args[1]),Context.toString(args[2]),Context.toString(args[3]),Context.toString(args[4]))
                    }
                }
                bridge.parentScope=scope;bridge.prototype=ScriptableObject.getFunctionPrototype(scope)
                ScriptableObject.putProperty(scope,"__kinetiqFetchNative",bridge)
                cx.evaluateString(scope,BOOTSTRAP,"network-bootstrap",1,null)
            }
            cx.evaluateString(scope,script,"reviewed-module",1,null)
            if(ScriptableObject.getProperty(scope,handler) !is Function)throw HandlerMissing()
            ScriptableObject.putProperty(scope,"__kinetiqArg",arg)
            // Fixed handler allowlist; never interpolate untrusted argument into JavaScript.
            cx.evaluateString(scope,"var __kinetiqDone=false, __kinetiqResult='', __kinetiqFailed=false; Promise.resolve($handler.apply(null,${if(array) "JSON.parse(__kinetiqArg)" else "[__kinetiqArg]"})).then(function(v){__kinetiqResult=JSON.stringify(v);__kinetiqDone=true;},function(){__kinetiqFailed=true;__kinetiqDone=true;});","invoke",1,null)
            cx.processMicrotasks()
            if(!Context.toBoolean(ScriptableObject.getProperty(scope,"__kinetiqDone")))throw PromisePending()
            if(Context.toBoolean(ScriptableObject.getProperty(scope,"__kinetiqFailed")))throw PromiseFailed()
            val result=Context.toString(ScriptableObject.getProperty(scope,"__kinetiqResult"))
            require(result.length<=MAX_RESULT&&result!="undefined"){"Invalid runtime result"};result
        })
    }
}
