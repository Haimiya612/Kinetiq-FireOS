package com.kinetiq.player.fireos

import org.mozilla.javascript.Context
import org.mozilla.javascript.ContextFactory
import org.mozilla.javascript.ContextAction
import org.mozilla.javascript.ScriptableObject
import org.mozilla.javascript.Function

/** Pure interpreter, no Java access, no native or network bridge. Execute only inside the isolated service. */
object RuntimeCore {
    private class Limit: Error("Runtime budget exceeded")
    const val MAX_SCRIPT=256*1024
    const val MAX_RESULT=128*1024
    val handlers=setOf("searchResults","extractDetails","extractEpisodes","extractStreamUrl","liveHome")
    fun execute(script:String,handler:String,arg:String):String {
        require(script.length<=MAX_SCRIPT && arg.length<=8192 && handler in handlers)
        val deadline=System.nanoTime()+2_000_000_000L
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
            cx.evaluateString(scope,script,"reviewed-module",1,null)
            require(ScriptableObject.getProperty(scope,handler) is Function){"Handler missing"}
            ScriptableObject.putProperty(scope,"__kinetiqArg",arg)
            // Fixed handler allowlist; never interpolate untrusted argument into JavaScript.
            cx.evaluateString(scope,"var __kinetiqDone=false, __kinetiqResult='', __kinetiqFailed=false; Promise.resolve($handler(__kinetiqArg)).then(function(v){__kinetiqResult=JSON.stringify(v);__kinetiqDone=true;},function(){__kinetiqFailed=true;__kinetiqDone=true;});","invoke",1,null)
            cx.processMicrotasks()
            require(Context.toBoolean(ScriptableObject.getProperty(scope,"__kinetiqDone"))&&!Context.toBoolean(ScriptableObject.getProperty(scope,"__kinetiqFailed"))){"Unresolved promise or unsupported capability"}
            val result=Context.toString(ScriptableObject.getProperty(scope,"__kinetiqResult"))
            require(result.length<=MAX_RESULT&&result!="undefined"){"Invalid runtime result"};result
        })
    }
}
