package com.kinetiq.player.fireos

import com.dokar.quickjs.QuickJs
import com.dokar.quickjs.QuickJsInterruptedException
import com.dokar.quickjs.binding.asyncFunction
import com.dokar.quickjs.binding.function
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withTimeout
import kotlinx.coroutines.TimeoutCancellationException
import java.util.concurrent.atomic.AtomicInteger

/** Independently implemented QuickJS host. No reflection, device APIs, filesystem, or network in the isolated UID. */
object RuntimeCore {
    const val MAX_SCRIPT=256*1024
    const val MAX_RESULT=128*1024
    val handlers=setOf("searchResults","extractDetails","extractEpisodes","extractStreamUrl","liveHome","extractLiveEvent","discoveryHome","discoveryFeed")
    private class Missing: IllegalStateException("Required JavaScript handler missing")
    private class Incomplete: IllegalStateException("JavaScript handler returned no result")
    private class Rejected: IllegalStateException("JavaScript handler rejected")
    fun diagnostic(error:Throwable):String=when(error){
        is QuickJsInterruptedException,is TimeoutCancellationException -> "QuickJS execution budget exceeded"
        is Missing -> "Required JavaScript handler missing"
        is Incomplete -> "JavaScript handler returned no result"
        is Rejected -> "JavaScript handler threw or rejected"
        is LinkageError -> "QuickJS native library unavailable for device ABI"
        else -> "QuickJS syntax, runtime or response error"
    }
    private val BOOTSTRAP="""
      globalThis.console=Object.freeze({log(){},warn(){},error(){},info(){},debug(){}});
      globalThis.atob=s=>__kDecode(String(s));
      globalThis.btoa=s=>__kEncode(String(s));
      const __kTimers=new Map(); let __kTimerId=0;
      globalThis.setTimeout=(fn,ms=0,...args)=>{
        if(typeof fn!=='function'||__kTimers.size>=12||__kTimerId>=24)throw Error('Timer limit');
        const id=++__kTimerId; __kTimers.set(id,true);
        __kDelay(Math.max(0,Math.min(3000,Number(ms)||0))).then(()=>{if(__kTimers.delete(id))fn(...args);});return id;
      };
      globalThis.clearTimeout=id=>__kTimers.delete(id);
      globalThis.clearInterval=globalThis.clearTimeout;
      globalThis.setInterval=(fn,ms=0,...args)=>{
        if(typeof fn!=='function'||__kTimers.size>=12||__kTimerId>=24)throw Error('Timer limit');
        const id=++__kTimerId; __kTimers.set(id,true);let remaining=4;
        const tick=()=>__kDelay(Math.max(10,Math.min(3000,Number(ms)||0))).then(()=>{
          if(!__kTimers.has(id))return;fn(...args);if(--remaining>0&&__kTimers.has(id))tick();else __kTimers.delete(id);
        });tick();return id;
      };
      const __kNormalizeHeaders=h=>{
        if(!h)return {}; const out=Object.create(null);
        if(Array.isArray(h)){for(const p of h)if(p&&p.length>=2)out[String(p[0])]=String(p[1]);}
        else if(typeof h.forEach==='function')h.forEach((v,k)=>out[String(k)]=String(v));
        else for(const k of Object.keys(h))out[k]=String(h[k]);return out;
      };
      globalThis.fetchv2=async function(url,headers,method,body,options){
        const r=JSON.parse(await __kinetiqFetchNative(String(url),JSON.stringify(__kNormalizeHeaders(headers)),String(method||'GET'),body==null?'':String(body),JSON.stringify(options||{})));
        if(r.error)throw Error(r.error);
        const h=Object.create(null);for(const [k,v] of Object.entries(r.headers||{}))h[k.toLowerCase()]=String(v);
        const keys=Object.keys(h);
        Object.defineProperties(h,{get:{value:n=>h[String(n).toLowerCase()]??null},has:{value:n=>Object.prototype.hasOwnProperty.call(h,String(n).toLowerCase())},entries:{value:()=>keys.map(k=>[k,h[k]])[Symbol.iterator]()},forEach:{value:f=>keys.forEach(k=>f(h[k],k,h))}});
        const bodyText=String(r.body??'');
        return {status:Number(r.status),ok:!!r.ok,url:String(r.url||''),headers:h,body:bodyText,
          text:async()=>bodyText,json:async()=>JSON.parse(bodyText),arrayBuffer:async()=>{
            const binary=r.binary?bodyText:unescape(encodeURIComponent(bodyText));return Uint8Array.from(binary,c=>c.charCodeAt(0)&255).buffer;
          }};
      };
      globalThis.fetch=(input,init={})=>fetchv2(input&&input.url?input.url:input,init.headers||(input&&input.headers),init.method||(input&&input.method),init.body,{followRedirects:init.redirect!=='manual',timeoutMs:init.timeoutMs,maxBytesHint:init.maxBytesHint});
    """.trimIndent()
    fun execute(script:String,handler:String,arg:String):String=run(script,handler,org.json.JSONArray(listOf(arg)).toString(),null)
    fun executeNetwork(script:String,handler:String,args:String,fetch:(String,String,String,String,String)->String):String=run(script,handler,args,fetch)
    private fun run(script:String,handler:String,args:String,fetch:((String,String,String,String,String)->String)?):String=runBlocking {
        require(script.length<=MAX_SCRIPT&&args.length<=8192&&handler in handlers)
        val q=QuickJs.create(Dispatchers.IO)
        try {
            q.memoryLimit=24L*1024*1024;q.maxStackSize=512L*1024;q.evaluationTimeoutMillis=if(fetch==null)1800 else 5000
            val calls=AtomicInteger(0); val timers=AtomicInteger(0)
            q.function<String>("__kArgs"){args}
            q.function<String>("__kDecode"){a->val s=a.single() as String;require(s.length<=256*1024);java.util.Base64.getDecoder().decode(s.filterNot{it in " \t\r\n\u000c"}).toString(Charsets.ISO_8859_1)}
            q.function<String>("__kEncode"){a->val s=a.single() as String;require(s.length<=256*1024&&s.all{it.code<=255});java.util.Base64.getEncoder().encodeToString(s.toByteArray(Charsets.ISO_8859_1))}
            q.asyncFunction<Unit>("__kDelay"){a->require(timers.incrementAndGet()<=24);delay((a.single() as Number).toLong().coerceIn(0,3000))}
            q.asyncFunction<String>("__kinetiqFetchNative"){a->require(a.size==5&&calls.incrementAndGet()<=12);val f=fetch?:error("Network unavailable in offline probe");f(a[0] as String,a[1] as String,a[2] as String,a[3] as String,a[4] as String)}
            var output:String?=null;var state="pending"
            q.function<Unit>("__kComplete"){a->if(state=="pending"){state=a[0] as String;output=a.getOrNull(1) as? String}}
            withTimeout(if(fetch==null)2500L else 27000L){
                // One evaluation: top-level declarations and native asynchronous jobs share a context.
                // Only a fixed allowlisted handler is interpolated; all arguments are passed through a binding.
                q.evaluate<Any?>(BOOTSTRAP+"\n;\n"+script+"\n;\n"+"""
                    (async()=>{try {
                        if(typeof $handler!=='function'){__kComplete('missing','');return;}
                        const value=await $handler(...JSON.parse(__kArgs()));
                        __kComplete('ok',JSON.stringify(value===undefined?null:value));
                    }catch(e){__kComplete('error','');}})();
                """.trimIndent())
            }
            when(state){"missing"->throw Missing();"error"->throw Rejected();"ok"->Unit;else->throw Incomplete()}
            requireNotNull(output).also{require(it.length<=MAX_RESULT)}
        }finally{q.close()}
    }
}
