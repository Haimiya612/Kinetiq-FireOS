package com.kinetiq.player.fireos

import okhttp3.Cookie
import okhttp3.CookieJar
import okhttp3.Dns
import okhttp3.HttpUrl
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody.Companion.toRequestBody
import okhttp3.Request
import org.json.JSONObject
import java.net.InetAddress
import java.net.URI
import java.net.Proxy
import java.util.concurrent.TimeUnit

/** Per approved package invocation, scoped transient cookies, public HTTPS only. */
class ModuleBridge(private val module:ReviewedModule, handler:String="searchResults") {
    private val base=URI(module.base)
    private val started=System.nanoTime()
    private val budget=if(handler=="extractStreamUrl"||handler=="extractLiveEvent")52_000_000_000L else 28_000_000_000L
    @Volatile private var cancelled=false
    @Volatile private var activeCall:okhttp3.Call?=null
    fun cancel(){cancelled=true;activeCall?.cancel()}
    private var requests=0
    private var denied=false
    @Volatile var diagnostic:String="No network request issued";private set
    private val client=mediaClient(module.base, false).newBuilder().cookieJar(EphemeralCookies()).build()
    @Synchronized fun fetch(url:String,headers:String,method:String,body:String,options:String):String=try {
        require(!cancelled&&!denied && ++requests<=12 && System.nanoTime()-started<budget){"Request budget exhausted"}
        var verb=method.trim().uppercase(java.util.Locale.ROOT)
        require(verb in listOf("GET","HEAD","POST")&&body.length<=32768&&(verb=="POST"||body.isEmpty())){"Unsupported request method or body"}
        require(headers.length<=4096&&options.length<=4096)
        val h=JSONObject(headers);val opts=JSONObject(options)
        val cap=minOf(module.maxBytes,1024*1024,opts.optInt("maxBytesHint",1024*1024).coerceAtLeast(1024))
        val timeout=minOf(module.timeout,15000,opts.optInt("timeoutMs",15000).coerceAtLeast(500))
        var target=allowed(url);diagnostic="HTTPS request in progress"
        var answer:JSONObject?=null
        val initialHost=URI(target).host
        for(step in 0..3){
            // Do not automatically replay a POST onto a different origin.
            val payload=if(verb=="POST")body.toRequestBody(h.optString("Content-Type",h.optString("content-type","application/json")).toMediaTypeOrNull()) else null
            val b=Request.Builder().url(target).method(verb,payload)
            for(k in h.keys()){
                require(k.lowercase() in safeRequestHeaders){"Unsupported request header"}
                val v=h.getString(k);require(v.length<=1024&&'\r' !in v&&'\n' !in v)
                if(k.equals("referer",true)||k.equals("origin",true))allowed(v)
                if(URI(target).host.equals(initialHost,true)||k.lowercase() in setOf("accept","accept-language","user-agent"))b.header(k,v)
            }
            val call=client.newCall(b.build());activeCall=call;if(cancelled)call.cancel();call.timeout().timeout(timeout.toLong(),TimeUnit.MILLISECONDS)
            val redirect=call.execute().use { r ->
                diagnostic="HTTP ${r.code}"
                if(r.code in listOf(401,403,429)||r.code==503&&r.header("Retry-After")!=null)denied=true
                val location=r.header("Location")
                if(r.code in listOf(301,302,303,307,308)&&location!=null&&opts.optBoolean("followRedirects",true)) {
                    val dest=allowed(URI(target).resolve(location).toString())
                    if(verb=="POST"&&r.code in listOf(301,302,303))verb="GET"
                    require(verb!="POST"||URI(dest).host.equals(URI(target).host,true)){"Cross-origin POST redirect refused"}
                    dest
                } else {
                    val raw=r.body;val out=java.io.ByteArrayOutputStream();if(raw!=null){require(raw.contentLength()<=cap){"Response exceeds bridge limit"};raw.byteStream().use{input->val buf=ByteArray(4096);while(true){val n=input.read(buf);if(n<0)break;require(out.size()+n<=cap){"Response exceeds bridge limit"};out.write(buf,0,n)}}}
                    val resultHeaders=JSONObject();for(k in listOf("Content-Type","Location","Retry-After","Cache-Control","Content-Length","Content-Encoding","ETag","Last-Modified"))r.header(k)?.let{resultHeaders.put(k.lowercase(),it.take(2048))}
                    val content=r.header("Content-Type").orEmpty().lowercase()
                    val binary=content.startsWith("application/octet-stream")||content.startsWith("image/")||content.startsWith("audio/")||content.startsWith("video/")
                    answer=JSONObject().put("status",r.code).put("ok",r.isSuccessful).put("url",target).put("headers",resultHeaders).put("binary",binary).put("body",out.toByteArray().toString(if(binary)Charsets.ISO_8859_1 else Charsets.UTF_8));null
                }
            }
            activeCall=null;if(redirect==null)break
            target=redirect
        }
        requireNotNull(answer).toString().also{require(it.toByteArray(Charsets.UTF_8).size<=RuntimeCore.MAX_NETWORK){"Response exceeds bridge limit"}}
    } catch(e:Exception){
        activeCall=null
        diagnostic=when{
            cancelled -> "Request cancelled"
            e.message=="Only public HTTPS permitted" -> "Non-HTTPS or unsafe destination refused"
            e.message=="Unsupported request method or body" -> "Unsupported request method or body"
            e.message=="Unsupported request header" -> "Unsupported request header"
            e.message=="Request budget exhausted" -> "Request budget exhausted or source cooldown"
            e.message=="Response exceeds bridge limit" -> "Response size or IPC limit exceeded"
            e is java.net.UnknownHostException -> "DNS or public address validation failed"
            e is java.net.SocketTimeoutException || e is java.io.InterruptedIOException -> "Network request timed out"
            e is javax.net.ssl.SSLException -> "TLS verification failed"
            e is java.io.IOException -> "Network connection failed or source cooldown"
            else -> "Request parameters or response exceeded bridge limits"
        }
        JSONObject().put("error",diagnostic).toString()
    }
    private fun allowed(value:String):String = publicUrl(base.toString(),value)?:error("Only public HTTPS permitted")
    companion object {
        private val safeRequestHeaders=setOf("accept","accept-language","user-agent","referer","origin","content-type","x-requested-with","range","cache-control","pragma")
        private val safeMediaHeaders=setOf("accept","accept-language","user-agent","referer","origin")
        fun publicUrl(base:String,value:String):String?=runCatching{
            require(value.isNotBlank());val u=URI(base).resolve(value)
            require(Policy.https(u.toString())!=null&&u.port in listOf(-1,443)&&!u.host.endsWith(".")&&u.host.contains('.')&&u.host.substringAfterLast('.').any{it.isLetter()}&&!u.host.contains(':')&&!u.host.equals("localhost",true)&&!u.host.endsWith(".local",true))
            u.toASCIIString()
        }.getOrNull()
        fun cleanMediaHeaders(raw:JSONObject?):Map<String,String>?{
            if(raw==null)return emptyMap();val out=linkedMapOf<String,String>()
            if(raw.length()>8)return null
            for(k in raw.keys()){
                val v=raw.opt(k) as? String?:return null
                if(k.lowercase() !in safeMediaHeaders||v.length>1024||'\r' in v||'\n' in v)return null
                if(k.equals("referer",true)||k.equals("origin",true))if(publicUrl(v,v)==null)return null
                out[k]=v
            };return out
        }
        fun mediaClient(origin:String,redirects:Boolean=true,headers:Map<String,String> = emptyMap()):okhttp3.OkHttpClient {
            val approved=URI(origin)
            return Network.client.newBuilder().proxy(Proxy.NO_PROXY).connectionPool(okhttp3.ConnectionPool(2,30,TimeUnit.SECONDS)).followRedirects(false).followSslRedirects(false)
                .dns(object : Dns {
                    override fun lookup(hostname: String): List<InetAddress> {
                        if(hostname.equals("localhost",true)||hostname.endsWith(".local",true))throw java.net.UnknownHostException("Local hostname refused")
                        return Dns.SYSTEM.lookup(hostname).filter { publicAddress(it) }.also { addresses ->
                            if (addresses.isEmpty()) throw java.net.UnknownHostException("Non-public address refused")
                        }
                    }
                }).addInterceptor { chain ->
                    var request=chain.request();var hops=0
                    while(true){
                        val u=request.url
                        if(publicUrl(u.toString(),u.toString())==null)throw java.io.IOException("Unapproved destination")
                        val response=chain.proceed(request)
                        val loc=response.header("Location")
                        if(!redirects||response.code !in listOf(301,302,303,307,308)||loc==null)return@addInterceptor response
                        response.close();if(++hops>4)throw java.io.IOException("Redirect budget exceeded")
                        val target=publicUrl(u.toString(),loc)?:throw java.io.IOException("Unapproved redirect")
                        val b=request.newBuilder().url(target)
                        if(!URI(target).host.equals(u.host,true))for(k in listOf("Authorization","Cookie","Referer","Origin"))b.removeHeader(k)
                        request=b.build()
                    }
                    @Suppress("UNREACHABLE_CODE") throw java.io.IOException("Unreachable redirect state")
                }.addNetworkInterceptor { chain ->
                    val u=chain.request().url
                    if(!u.isHttps||u.port!=443||chain.connection()?.route()?.socketAddress?.address?.let{publicAddress(it)}!=true)throw java.io.IOException("Unapproved network address")
                    val b=chain.request().newBuilder()
                    // Only attach module media headers to the selected media origin, never CDN redirects.
                    if(u.host.equals(approved.host,true))headers.forEach{(k,v)->b.header(k,v)}
                    chain.proceed(b.build())
                }.build()
        }
        fun publicAddress(a:InetAddress):Boolean {
            // IPv4 only: reject private, link-local, CGNAT, multicast and reserved ranges.
            val b=a.address;if(b.size!=4)return false
            val x=b[0].toInt() and 255;val y=b[1].toInt() and 255;val z=b[2].toInt() and 255
            return !a.isAnyLocalAddress&&!a.isLoopbackAddress&&!a.isLinkLocalAddress&&!a.isSiteLocalAddress&&!a.isMulticastAddress&&x !in listOf(0,10,127,169)&&!(x==192&&(y==168||y==0&&(z==0||z==2)||y==88&&z==99))&&!(x==198&&(y==18||y==19||y==51&&z==100))&&!(x==203&&y==0&&z==113)&&!(x==100&&y in 64..127)&&!(x==172&&y in 16..31)&&x<224
        }
    }
    private class EphemeralCookies:CookieJar {
        private val cookies=mutableListOf<Cookie>()
        @Synchronized override fun saveFromResponse(url:HttpUrl,incoming:List<Cookie>){
            cookies.removeAll{it.expiresAt<=System.currentTimeMillis()}
            // Keep host-only cookies in memory for this invocation; never share them across modules.
            for(c in incoming.filter{it.hostOnly&&it.domain==url.host}.take(24)){
                cookies.removeAll{it.name==c.name&&it.domain==c.domain&&it.path==c.path};if(c.expiresAt>System.currentTimeMillis()&&cookies.size<48)cookies.add(c)
            }
        }
        @Synchronized override fun loadForRequest(url:HttpUrl)=cookies.filter{it.expiresAt>System.currentTimeMillis()&&it.matches(url)}
    }
}
