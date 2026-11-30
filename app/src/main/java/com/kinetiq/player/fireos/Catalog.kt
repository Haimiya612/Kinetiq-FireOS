package com.kinetiq.player.fireos

import org.json.JSONArray
import org.json.JSONObject
import java.net.URI
import java.security.MessageDigest
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.Interceptor
import java.io.IOException
import java.util.concurrent.TimeUnit

internal fun JSONObject.first(vararg names: String): String = names.firstNotNullOfOrNull { n -> opt(n)?.takeIf { it is String || it is Number }?.toString()?.trim()?.takeIf { it.isNotEmpty() } } ?: ""
internal fun JSONArray.objects(limit: Int = 500): List<JSONObject> = (0 until minOf(length(),limit)).mapNotNull { optJSONObject(it) }
internal fun JSONObject.array(vararg names: String): JSONArray = names.firstNotNullOfOrNull { optJSONArray(it) } ?: JSONArray()
internal fun sha(s: String) = MessageDigest.getInstance("SHA-256").digest(s.toByteArray()).joinToString("") { "%02x".format(it) }

data class Stream(val url: String, val label: String, val mime: String = "", val subtitles: List<Subtitle> = emptyList(), val headers: Map<String,String> = emptyMap())
data class Subtitle(val url: String, val language: String, val mime: String)
data class Episode(val id: String, val label: String, val streams: List<Stream>)
data class Title(val source: String, val id: String, val name: String, val kind: String, val summary: String, val art: String, val episodes: List<Episode>, val moduleOrigin:String?=null) {
    val key get() = Policy.key(source,id,"")
    fun episodeKey(e: Episode) = Policy.key(source,id,e.id)
}
data class Source(val id: String, val name: String, val url: String)
object Network {
    val gate = RateGate()
    val client = OkHttpClient.Builder().connectTimeout(12,TimeUnit.SECONDS).readTimeout(20,TimeUnit.SECONDS)
        .followSslRedirects(false).addNetworkInterceptor(Interceptor { chain ->
            val u = chain.request().url.toString()
            if (Policy.https(u) == null) throw IOException("HTTPS required")
            if (gate.remaining(u) > 0) throw IOException("Source cooldown active")
            val response = chain.proceed(chain.request())
            gate.observe(response.request.url.toString(),response.code,response.header("Retry-After"))
            response
        }).build()
    fun bytes(url: String, limit: Int): ByteArray {
        require(Policy.https(url) != null)
        client.newCall(Request.Builder().url(url).build()).execute().use { r ->
            if (!r.isSuccessful) throw IOException("HTTP ${r.code}")
            val body = r.body ?: throw IOException("Empty response")
            if (body.contentLength() > limit) throw IOException("Response too large")
            body.byteStream().use { input ->
                val out = java.io.ByteArrayOutputStream(); val buf = ByteArray(8192)
                while (true) { val n = input.read(buf); if (n < 0) break; if (out.size()+n > limit) throw IOException("Response too large"); out.write(buf,0,n) }
                return out.toByteArray()
            }
        }
    }
}
object Catalog {
    const val MAX_BYTES = 2*1024*1024
    fun decode(raw: String, source: Source): List<Title> {
        val root = JSONObject(raw)
        require(root.optInt("contractVersion") == 1 && root.optString("contentType") == "video") { "Unsupported catalogue contract" }
        fun url(s: String): String? = if (s.isBlank()) null else runCatching { Policy.https(URI(source.url).resolve(s).toString()) }.getOrNull()
        fun streams(o: JSONObject): List<Stream> {
            val objects = o.array("streams","servers","sources").objects(24).ifEmpty { listOf(o) }
            return objects.mapNotNull { a ->
                val media = url(a.first("streamUrl","streamURL","url","file","src","playbackUrl","manifestUrl")) ?: return@mapNotNull null
                val type = a.first("type","streamType","mimeType").lowercase()
                if (type in listOf("embed","iframe","web","html","browser")) return@mapNotNull null
                val mime = when(type) { "hls","m3u8","application/x-mpegurl","application/vnd.apple.mpegurl" -> "application/x-mpegURL"; "dash","mpd","application/dash+xml" -> "application/dash+xml"; "mp4","video/mp4" -> "video/mp4"; else -> "" }
                val subs = a.array("subtitles","captions").objects(12).mapNotNull subtitle@{ sub ->
                    val link = url(sub.first("url","file","src")) ?: return@subtitle null
                    val path = URI(link).path.lowercase(); val fmt = sub.first("format","type").lowercase()
                    val sm = when { path.endsWith(".vtt") || fmt in listOf("vtt","text/vtt") -> "text/vtt"; path.endsWith(".srt") || fmt in listOf("srt","application/x-subrip") -> "application/x-subrip"; path.endsWith(".ass") || path.endsWith(".ssa") || fmt in listOf("ass","ssa","text/x-ssa") -> "text/x-ssa"; else -> null } ?: return@subtitle null
                    Subtitle(link,sub.first("language","lang","label").ifBlank { "und" },sm)
                }
                Stream(media,a.first("label","name","quality").ifBlank { "Source" },mime,subs)
            }.distinctBy { it.url }
        }
        return root.array("items","results","titles").objects(500).mapNotNull { item ->
            val id = item.first("id","mediaId","seriesId","animeId","href").take(512); val name = item.first("title","name","displayTitle","animeTitle").take(240)
            if (id.isBlank() || name.isBlank()) return@mapNotNull null
            val kind = item.first("kind","category").lowercase().ifBlank { "movie" }; if(kind !in listOf("movie","series","anime","live")) return@mapNotNull null
            val episodes = item.array("episodes").objects(300).mapNotNull { ep ->
                val eid = ep.first("id","number","episodeNumber").take(512); val ss = streams(ep); if(eid.isBlank() || ss.isEmpty()) null else Episode(eid,ep.first("title","label","name").ifBlank { "Episode $eid" }.take(160),ss)
            }.distinctBy { it.id }.ifEmpty { streams(item).takeIf { it.isNotEmpty() }?.let { listOf(Episode("main","Play",it)) } ?: emptyList() }
            if (episodes.isEmpty()) return@mapNotNull null
            Title(source.id,id,name,kind,item.first("description","synopsis","summary","overview").take(1800),url(item.first("poster","image","thumbnail","cover")) ?: "",episodes)
        }.distinctBy { it.key }
    }
    fun fetch(source: Source) = decode(Network.bytes(source.url,MAX_BYTES).toString(Charsets.UTF_8),source)
}
