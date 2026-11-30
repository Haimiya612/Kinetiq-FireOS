package com.kinetiq.player.fireos

import okhttp3.Dns
import okhttp3.Request
import org.json.JSONObject
import java.net.InetAddress
import java.net.URI
import java.net.Proxy
import java.util.concurrent.TimeUnit

/** Per explicitly approved package invocation, never an unrestricted browser or credential bridge. */
class ModuleBridge(private val module:ReviewedModule) {
    private val base=URI(module.base)
    private val started=System.nanoTime()
    private var requests=0
    private var denied=false
    @Volatile var diagnostic:String="No network request issued";private set
    private val client=mediaClient(module.base, false)
    fun fetch(url:String,headers:String,method:String,body:String,options:String):String=try {
        require(!denied && ++requests<=8 && System.nanoTime()-started<22_000_000_000L){"Request budget exhausted"}
        require(method in listOf("GET","HEAD")&&body.isEmpty()){ "Only read-only requests supported" }
        require(headers.length<=4096&&options.length<=4096)
        val h=JSONObject(headers);val opts=JSONObject(options)
        val cap=minOf(module.maxBytes,96*1024,opts.optInt("maxBytesHint",96*1024).coerceAtLeast(1024))
        val timeout=minOf(module.timeout,6000,opts.optInt("timeoutMs",6000).coerceAtLeast(500))
        var target=allowed(url);diagnostic="HTTPS request in progress"
        var answer:JSONObject?=null
        for(step in 0..3){
            val b=Request.Builder().url(target).method(method,null)
            for(k in h.keys()){
                require(k.lowercase() in setOf("accept","accept-language","user-agent","referer","origin")){"Unsupported request header"}
                val v=h.getString(k);require(v.length<=1024&&'\r' !in v&&'\n' !in v)
                if(k.equals("referer",true)||k.equals("origin",true))allowed(v)
                b.header(k,v)
            }
            val call=client.newCall(b.build());call.timeout().timeout(timeout.toLong(),TimeUnit.MILLISECONDS)
            val redirect=call.execute().use { r ->
                diagnostic="HTTP ${r.code}"
                if(r.code in listOf(401,403,429,503))denied=true
                val location=r.header("Location")
                if(r.code in listOf(301,302,303,307,308)&&location!=null&&opts.optBoolean("followRedirects",true)) {
                    allowed(URI(target).resolve(location).toString())
                } else {
                    val raw=r.body;val out=java.io.ByteArrayOutputStream();if(raw!=null){require(raw.contentLength()<=cap){"Response exceeds bridge limit"};raw.byteStream().use{input->val buf=ByteArray(4096);while(true){val n=input.read(buf);if(n<0)break;require(out.size()+n<=cap){"Response exceeds bridge limit"};out.write(buf,0,n)}}}
                    val resultHeaders=JSONObject();for(k in listOf("Content-Type","Location","Retry-After"))r.header(k)?.let{resultHeaders.put(k.lowercase(),it.take(2048))}
                    answer=JSONObject().put("status",r.code).put("ok",r.isSuccessful).put("url",target).put("headers",resultHeaders).put("body",out.toString("UTF-8"));null
                }
            }
            if(redirect==null)break
            target=redirect
        }
        requireNotNull(answer).toString().also{require(it.length<=180000)}
    } catch(e:Exception){
        diagnostic=when{
            e.message=="Only approved HTTPS origin permitted" -> "Cross-origin or non-HTTPS request refused"
            e.message=="Only read-only requests supported" -> "Unsupported request method or body"
            e.message=="Unsupported request header" -> "Unsupported request header"
            e.message=="Request budget exhausted" -> "Request budget exhausted or source cooldown"
            e.message=="Response exceeds bridge limit" -> "Response size limit exceeded"
            e is java.net.UnknownHostException -> "DNS or public address validation failed"
            e is java.net.SocketTimeoutException || e is java.io.InterruptedIOException -> "Network request timed out"
            e is javax.net.ssl.SSLException -> "TLS verification failed"
            e is java.io.IOException -> "Network connection failed"
            else -> "Request parameters or response exceeded bridge limits"
        }
        JSONObject().put("error",diagnostic).toString()
    }
    private fun allowed(value:String):String {
        val u=URI(base.resolve(value).toString());require(Policy.https(u.toString())!=null&&u.host.equals(base.host,true)&&u.port in listOf(-1,443)&&base.port in listOf(-1,443)){"Only approved HTTPS origin permitted"};return u.toASCIIString()
    }
    companion object {
        fun mediaClient(origin:String,redirects:Boolean=true):okhttp3.OkHttpClient {
            val approved=URI(origin)
            return Network.client.newBuilder().proxy(Proxy.NO_PROXY).followRedirects(redirects).followSslRedirects(false)
                .dns(object : Dns {
                    override fun lookup(hostname: String): List<InetAddress> {
                        if (!hostname.equals(approved.host, ignoreCase = true)) {
                            throw java.net.UnknownHostException("Unapproved host")
                        }
                        return Dns.SYSTEM.lookup(hostname).filter { publicAddress(it) }.also { addresses ->
                            if (addresses.isEmpty()) throw java.net.UnknownHostException("Non-public address refused")
                        }
                    }
                }).addInterceptor { chain ->
                    val u=chain.request().url
                    if(!u.isHttps||!u.host.equals(approved.host,true)||u.port!=443)throw java.io.IOException("Unapproved origin")
                    chain.proceed(chain.request())
                }.addNetworkInterceptor { chain ->
                    val u=chain.request().url
                    if(!u.isHttps||!u.host.equals(approved.host,true)||u.port!=443)throw java.io.IOException("Unapproved redirect")
                    chain.proceed(chain.request())
                }.build()
        }

        fun publicAddress(a:InetAddress):Boolean {
            // IPv4 only in this first bridge: reject private, link-local, CGNAT, multicast and reserved ranges.
            val b=a.address;if(b.size!=4)return false
            val x=b[0].toInt() and 255;val y=b[1].toInt() and 255;val z=b[2].toInt() and 255
            return !a.isAnyLocalAddress&&!a.isLoopbackAddress&&!a.isLinkLocalAddress&&!a.isSiteLocalAddress&&!a.isMulticastAddress&&x !in listOf(0,10,127,169)&&!(x==192&&(y==168||y==0&&(z==0||z==2)||y==88&&z==99))&&!(x==198&&(y==18||y==19||y==51&&z==100))&&!(x==203&&y==0&&z==113)&&!(x==100&&y in 64..127)&&!(x==172&&y in 16..31)&&x<224
        }
    }
}
