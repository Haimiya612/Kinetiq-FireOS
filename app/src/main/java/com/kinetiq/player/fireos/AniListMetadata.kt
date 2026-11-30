package com.kinetiq.player.fireos

import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import okhttp3.MediaType.Companion.toMediaType
import org.json.JSONObject
import java.util.concurrent.TimeUnit

/** Optional public metadata lookup; never used to rewrite a module or episode identity. */
object AniListMetadata {
    data class Supplement(val name:String,val cover:String,val episodeCount:Int?,val description:String,val year:Int?,val genres:List<String>)
    private data class Cached(val result:Supplement?,val expires:Long)
    private val cache=linkedMapOf<String,Cached>()
    private var nextRequest=0L
    @Synchronized fun lookup(title:String):Supplement? {
        val key=MetadataPolicy.normalized(title);require(key.isNotBlank()&&title.length<=240)
        val now=System.currentTimeMillis();cache[key]?.takeIf{it.expires>now}?.let{return it.result}
        // Documented iOS conservative provider-specific policy, never a global throttle.
        if(nextRequest>now)Thread.sleep(nextRequest-now)
        nextRequest=System.currentTimeMillis()+2200L
        val payload=JSONObject().put("query","query (\$search: String) { Page(page:1,perPage:8){ media(search:\$search,type:ANIME){ id title{romaji english native userPreferred} synonyms coverImage{large extraLarge} episodes description(asHtml:false) seasonYear genres } } }").put("variables",JSONObject().put("search",title))
        val req=Request.Builder().url("https://graphql.anilist.co").header("Accept","application/json").post(payload.toString().toRequestBody("application/json".toMediaType())).build()
        val call=Network.client.newCall(req);call.timeout().timeout(12,TimeUnit.SECONDS)
        val result=call.execute().use{r->
            if(!r.isSuccessful)throw java.io.IOException("Metadata HTTP ${r.code}")
            val body=requireNotNull(r.body);require(body.contentLength()<=512*1024)
            val bytes=java.io.ByteArrayOutputStream();body.byteStream().use{input->val buf=ByteArray(4096);while(true){val n=input.read(buf);if(n<0)break;require(bytes.size()+n<=512*1024);bytes.write(buf,0,n)}}
            val data=JSONObject(bytes.toString("UTF-8")).optJSONObject("data")?.optJSONObject("Page")?.optJSONArray("media")?.objects(8).orEmpty()
            val exact=data.filter{m->val titles=m.optJSONObject("title")?:JSONObject();val syn=m.optJSONArray("synonyms");(listOf("romaji","english","native","userPreferred").map{titles.first(it)}+(0 until minOf(syn?.length()?:0,50)).map{syn?.optString(it).orEmpty()}).any{MetadataPolicy.exact(it,title)}}
            exact.singleOrNull()?.let{m->val t=m.optJSONObject("title")?:JSONObject();val cover=m.optJSONObject("coverImage")?.first("extraLarge","large").orEmpty();val safeCover=Policy.https(cover)?.takeIf{Policy.host(it) in listOf("s4.anilist.co","s3.anilist.co","img.anili.st")}.orEmpty();val genres=m.optJSONArray("genres");Supplement(t.first("english","romaji","native").ifBlank{title},safeCover,m.optInt("episodes").takeIf{it>0},m.first("description").replace(Regex("<[^>]*>")," ").take(1500),m.optInt("seasonYear").takeIf{it>0},(0 until minOf(genres?.length()?:0,12)).map{genres?.optString(it).orEmpty()})}
        }
        if(cache.size>=100)cache.clear();cache[key]=Cached(result,System.currentTimeMillis()+if(result==null)600_000L else 86_400_000L);return result
    }
}
