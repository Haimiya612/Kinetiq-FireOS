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
    const val MAX_SCRIPT=4*1024*1024
    const val MAX_RESULT=512*1024
    const val MAX_NETWORK=3*1024*1024
    val handlers=setOf("searchResults","extractDetails","extractEpisodes","extractStreamUrl","liveHome","extractLiveEvent","discoveryHome","discoveryFeed")
    private class Missing: IllegalStateException("Required JavaScript handler missing")
    private class Incomplete: IllegalStateException("JavaScript handler returned no result")
    private class Rejected(val category:String): IllegalStateException("JavaScript handler rejected")
    fun diagnostic(error:Throwable):String=when(error){
        is QuickJsInterruptedException,is TimeoutCancellationException -> "QuickJS execution budget exceeded"
        is Missing -> "Required JavaScript handler missing"
        is Incomplete -> "JavaScript handler returned no result"
        is Rejected -> "JavaScript handler failed: ${error.category}"
        is LinkageError -> "QuickJS native library unavailable for device ABI"
        else -> "QuickJS syntax, runtime or response error"
    }
    private val BOOTSTRAP="""
      globalThis.module={exports:{}};globalThis.exports=globalThis.module.exports;
      globalThis.console=Object.freeze({log(){},warn(){},error(){},info(){},debug(){}});
      globalThis.atob=s=>__kDecode(String(s));
      globalThis.btoa=s=>__kEncode(String(s));
      if(typeof globalThis.URLSearchParams==='undefined')globalThis.URLSearchParams=class URLSearchParams {
        constructor(input='',changed=null){this._pairs=[];this._changed=changed;
          if(typeof input==='string'){for(const piece of input.replace(/^\?/,'').split('&')){if(!piece)continue;const at=piece.indexOf('=');const dec=s=>{try{return decodeURIComponent(s.replace(/\+/g,' '))}catch(e){return s}};this._pairs.push([dec(at<0?piece:piece.slice(0,at)),dec(at<0?'':piece.slice(at+1))]);}}
          else if(input&&typeof input[Symbol.iterator]==='function'){for(const pair of input){if(!pair||pair.length!==2)throw TypeError('Invalid parameter pair');this._pairs.push([String(pair[0]),String(pair[1])]);}}
          else if(input)for(const k of Object.keys(input))this._pairs.push([k,String(input[k])]);
        }
        _notify(){if(this._changed)this._changed(this.toString())}
        append(k,v){this._pairs.push([String(k),String(v)]);this._notify()}
        set(k,v){k=String(k);v=String(v);let seen=false;this._pairs=this._pairs.filter(p=>{if(p[0]!==k)return true;if(seen)return false;p[1]=v;seen=true;return true});if(!seen)this._pairs.push([k,v]);this._notify()}
        delete(k){this._pairs=this._pairs.filter(p=>p[0]!==String(k));this._notify()}
        get(k){return this._pairs.find(p=>p[0]===String(k))?.[1]??null}
        getAll(k){return this._pairs.filter(p=>p[0]===String(k)).map(p=>p[1])}
        has(k){return this._pairs.some(p=>p[0]===String(k))}
        entries(){return this._pairs.map(p=>p.slice())[Symbol.iterator]()}
        keys(){return this._pairs.map(p=>p[0])[Symbol.iterator]()}
        values(){return this._pairs.map(p=>p[1])[Symbol.iterator]()}
        forEach(fn,thisArg){for(const [k,v] of this._pairs)fn.call(thisArg,v,k,this)}
        [Symbol.iterator](){return this.entries()}
        sort(){this._pairs.sort((a,b)=>a[0]<b[0]?-1:a[0]>b[0]?1:0);this._notify()}
        toString(){const enc=s=>encodeURIComponent(s).replace(/[!'()~]/g,c=>'%'+c.charCodeAt(0).toString(16).toUpperCase()).replace(/%20/g,'+');return this._pairs.map(([k,v])=>enc(k)+'='+enc(v)).join('&')}
      };
      if(typeof globalThis.URL==='undefined')globalThis.URL=class URL {
        constructor(input,base){this._set(String(input),base==null?'':String(base))}
        _set(input,base=''){this._parts=JSON.parse(__kUrl(input,base));this.searchParams=new URLSearchParams(this._parts.search,s=>{this._parts.search=s?'?'+s:''})}
        get href(){return this.origin+this.pathname+this.search+this.hash} set href(v){this._set(String(v))}
        get origin(){return this._parts.origin} get protocol(){return this._parts.protocol} get hostname(){return this._parts.hostname} get host(){return this._parts.host} get port(){return this._parts.port}
        get pathname(){return this._parts.pathname} set pathname(v){this._set(this.origin+(String(v).startsWith('/')?'':'/')+String(v)+this.search+this.hash)}
        get search(){return this._parts.search} set search(v){this._set(this.origin+this.pathname+(v?(String(v).startsWith('?')?'':'?')+String(v):'')+this.hash)}
        get hash(){return this._parts.hash} set hash(v){this._parts.hash=v?(String(v).startsWith('#')?'':'#')+String(v):''}
        toString(){return this.href} toJSON(){return this.href}
      };
      if(typeof globalThis.TextEncoder==='undefined')globalThis.TextEncoder=class TextEncoder {get encoding(){return 'utf-8'} encode(input=''){const s=unescape(encodeURIComponent(String(input)));return Uint8Array.from(s,c=>c.charCodeAt(0))}};
      if(typeof globalThis.TextDecoder==='undefined')globalThis.TextDecoder=class TextDecoder {constructor(label='utf-8'){if(!/^utf-?8$/i.test(label))throw RangeError('Only UTF-8 supported')}get encoding(){return 'utf-8'}decode(input){const a=input instanceof ArrayBuffer?new Uint8Array(input):input?new Uint8Array(input.buffer,input.byteOffset,input.byteLength):new Uint8Array(0);let s='';for(const b of a)s+=String.fromCharCode(b);try{return decodeURIComponent(escape(s))}catch(e){return s}}};
      if(typeof globalThis.Headers==='undefined')globalThis.Headers=class Headers {
        constructor(init){this._h=Object.create(null);if(init){if(Array.isArray(init))for(const p of init)this.append(p[0],p[1]);else if(typeof init.forEach==='function')init.forEach((v,k)=>this.append(k,v));else for(const k of Object.keys(init))this.append(k,init[k])}}
        append(k,v){k=String(k).toLowerCase();v=String(v).trim();this._h[k]=this._h[k]?this._h[k]+', '+v:v}
        set(k,v){this._h[String(k).toLowerCase()]=String(v).trim()} get(k){return this._h[String(k).toLowerCase()]??null} has(k){return this.get(k)!==null} delete(k){delete this._h[String(k).toLowerCase()]}
        entries(){return Object.entries(this._h)[Symbol.iterator]()} forEach(fn,thisArg){for(const [k,v] of this.entries())fn.call(thisArg,v,k,this)} [Symbol.iterator](){return this.entries()}
      };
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
        const h=Object.create(null);for(const [k,v] of Object.entries(r.headers||{})){h[k]=String(v);h[k.toLowerCase()]=String(v);h[k.toLowerCase().split('-').map(x=>x.charAt(0).toUpperCase()+x.slice(1)).join('-')]=String(v);}
        const keys=[...new Set(Object.keys(h).map(k=>k.toLowerCase()))];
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
            q.memoryLimit=24L*1024*1024;q.maxStackSize=512L*1024;q.evaluationTimeoutMillis=if(fetch==null)1800 else 10000
            val calls=AtomicInteger(0); val timers=AtomicInteger(0)
            q.function<String>("__kArgs"){args}
            q.function<String>("__kUrl"){a->
                require(a.size==2);val raw=a[0] as String;val base=a[1] as String;require(raw.length<=8192&&base.length<=8192)
                val u=if(base.isBlank())java.net.URI(raw) else java.net.URI(base).resolve(raw);require(u.scheme?.lowercase() in listOf("http","https")&&u.host!=null&&u.userInfo==null)
                val scheme=u.scheme.lowercase();val port=u.port.takeIf{it>=0&&!(scheme=="https"&&it==443)&&!(scheme=="http"&&it==80)};val host=u.host.lowercase()+(port?.let{":$it"}?:"")
                org.json.JSONObject().put("origin","$scheme://$host").put("protocol","$scheme:").put("hostname",u.host.lowercase()).put("host",host).put("port",port?.toString().orEmpty()).put("pathname",u.rawPath.orEmpty().ifBlank{"/"}).put("search",u.rawQuery?.let{"?$it"}.orEmpty()).put("hash",u.rawFragment?.let{"#$it"}.orEmpty()).toString()
            }
            q.function<String>("__kDecode"){a->val s=a.single() as String;require(s.length<=256*1024);java.util.Base64.getDecoder().decode(s.filterNot{it in " \t\r\n\u000c"}).toString(Charsets.ISO_8859_1)}
            q.function<String>("__kEncode"){a->val s=a.single() as String;require(s.length<=256*1024&&s.all{it.code<=255});java.util.Base64.getEncoder().encodeToString(s.toByteArray(Charsets.ISO_8859_1))}
            q.asyncFunction<Unit>("__kDelay"){a->require(timers.incrementAndGet()<=24);delay((a.single() as Number).toLong().coerceIn(0,3000))}
            q.asyncFunction<String>("__kinetiqFetchNative"){a->require(a.size==5&&calls.incrementAndGet()<=12);val f=fetch?:error("Network unavailable in offline probe");f(a[0] as String,a[1] as String,a[2] as String,a[3] as String,a[4] as String)}
            var output:String?=null;var state="pending"
            q.function<Unit>("__kComplete"){a->if(state=="pending"){state=a[0] as String;output=a.getOrNull(1) as? String}}
            withTimeout(if(fetch==null)2500L else if(handler=="extractStreamUrl"||handler=="extractLiveEvent")55000L else 30000L){
                // One evaluation: top-level declarations and native asynchronous jobs share a context.
                // Only a fixed allowlisted handler is interpolated; all arguments are passed through a binding.
                q.evaluate<Any?>(BOOTSTRAP+"\n;\n"+script+"\n;\n"+"""
                    (async()=>{try {
                        const fn=typeof $handler==='function'?$handler:globalThis.module?.exports?.['$handler'];
                        if(typeof fn!=='function'){__kComplete('missing','');return;}
                        const value=await fn(...JSON.parse(__kArgs()));
                        __kComplete('ok',JSON.stringify(value===undefined?null:value));
                    }catch(e){const kind=['ReferenceError','TypeError','RangeError','SyntaxError','Error'].includes(e?.name)?e.name:'Error';const missing=kind==='ReferenceError'?String(e?.message||'').match(/^([A-Za-z_][A-Za-z0-9_]{0,60}) is not defined/):null;__kComplete('error',missing?kind+' ('+missing[1]+')':kind);}})();
                """.trimIndent())
            }
            when(state){"missing"->throw Missing();"error"->throw Rejected(output?.take(100)?.takeIf{it.matches(Regex("[A-Za-z0-9_ ()]+"))}?:"Error");"ok"->Unit;else->throw Incomplete()}
            requireNotNull(output).also{require(it.toByteArray(Charsets.UTF_8).size<=MAX_RESULT)}
        }finally{q.close()}
    }
}
