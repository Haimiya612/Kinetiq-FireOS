package com.kinetiq.player.fireos

import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import okhttp3.MediaType.Companion.toMediaType
import org.json.JSONObject
import java.util.concurrent.TimeUnit

/** Optional public metadata lookup; never used to rewrite a module or episode identity. */
object AniListMetadata {
    data class Supplement(val name:String,val cover:String,val episodeCount:Int?,val description:String,val year:Int?,val genres:List<String>,val id:Int=0)
    data class PublicTitle(val id:Int,val title:String,val aliases:List<String>,val cover:String,val genres:List<String>,val year:Int?,val description:String="",val premiere:String="",val episodeCount:Int?=null,val averageScore:Int?=null,val status:String="",val banner:String="")
    data class Extras(val trailer:String?,val related:List<PublicTitle>,val recommendations:List<PublicTitle>)
    data class Airing(val id:Int,val episode:Int,val at:Long,val media:PublicTitle)
    data class PublicPage(val titles:List<PublicTitle>,val airings:List<Airing>,val more:Boolean)
    private fun strings(a:org.json.JSONArray?,max:Int)= (0 until minOf(a?.length()?:0,max)).mapNotNull{a?.optString(it)?.takeIf{v->v.isNotBlank()}}
    private fun publicTitle(m:JSONObject):PublicTitle? {
        if(m.optBoolean("isAdult",false)||m.optInt("id")<=0||m.first("type")!="ANIME")return null
        val t=m.optJSONObject("title")?:return null
        val name=t.first("english","userPreferred","romaji","native").take(240);if(name.isBlank())return null
        val cover=m.optJSONObject("coverImage")?.first("extraLarge","large").orEmpty()
        val safe=VisionPolicy.metadataArtwork(cover)
        val banner=VisionPolicy.metadataArtwork(m.first("bannerImage"))
        val date=m.optJSONObject("startDate");val y=date?.optInt("year")?.takeIf{it in 1900..2200};val month=date?.optInt("month")?.takeIf{it in 1..12};val day=date?.optInt("day")?.takeIf{it in 1..31}
        val premiere=if(y==null)"Date TBA" else if(month==null)"$y" else if(day==null)String.format(java.util.Locale.ROOT,"%04d-%02d",y,month) else runCatching{java.time.LocalDate.of(y,month,day).toString()}.getOrDefault("$y")
        return PublicTitle(m.optInt("id"),name,(listOf("english","romaji","native","userPreferred").map{t.first(it)}+strings(m.optJSONArray("synonyms"),24)).filter{it.isNotBlank()}.distinct(),safe,strings(m.optJSONArray("genres"),12),m.optInt("seasonYear").takeIf{it>0}?:y,m.first("description").replace(Regex("<[^>]*>")," ").take(800),premiere,m.optInt("episodes").takeIf{it>0},m.optInt("averageScore").takeIf{it in 1..100},m.first("status"),banner)
    }
    private const val PUBLIC_FIELDS="id type title{english romaji native userPreferred} synonyms genres coverImage{large extraLarge} isAdult seasonYear startDate{year month day} episodes averageScore status"
    @Synchronized fun publicPage(mode:String,page:Int,after:Long,before:Long,genre:String?=null,filter:InfinityPolicy.DiscoveryFilter=InfinityPolicy.DiscoveryFilter()):PublicPage {
        require(page in 1..7&&TvDiscoveryPolicy.validGenre(genre))
        val vars=JSONObject().put("page",page)
        val query=when(mode){
            "airing"->{require(before>after&&before-after<=15*86400L);vars.put("after",after).put("before",before);"query (\$page:Int!,\$after:Int!,\$before:Int!){ Page(page:\$page,perPage:50){pageInfo{hasNextPage} airingSchedules(airingAt_greater:\$after,airingAt_lesser:\$before,sort:TIME){id episode airingAt media{$PUBLIC_FIELDS}}}}"}
            "premieres"->"query (\$page:Int!){Page(page:\$page,perPage:40){pageInfo{hasNextPage} media(type:ANIME,status:NOT_YET_RELEASED,sort:START_DATE,isAdult:false){$PUBLIC_FIELDS}}}"
            "discover"->{vars.put("genre",genre?:JSONObject.NULL).put("status",if(filter.finished)"FINISHED" else JSONObject.NULL).put("max",filter.exclusiveMaximum?:JSONObject.NULL).put("sort",org.json.JSONArray(listOf(filter.sort.api)));"query (\$page:Int!,\$genre:String,\$status:MediaStatus,\$max:Int,\$sort:[MediaSort]){Page(page:\$page,perPage:30){pageInfo{hasNextPage} media(type:ANIME,genre:\$genre,status:\$status,episodes_lesser:\$max,sort:\$sort,isAdult:false){$PUBLIC_FIELDS bannerImage description(asHtml:false)}}}"}
            else->error("Unknown metadata mode")
        }
        val payload=JSONObject().put("query",query).put("variables",vars)
        val data=send(payload).optJSONObject("data")?.optJSONObject("Page")?:error("Metadata response unavailable")
        val titles=data.array("media").objects(50).mapNotNull{publicTitle(it)}.distinctBy{it.id}.filter{mode!="discover"||(!filter.finished||it.status=="FINISHED")&&(filter.maximum==null||it.episodeCount?.let{n->n<=filter.maximum}==true)}
        val airings=data.array("airingSchedules").objects(50).mapNotNull{e->val at=e.optLong("airingAt");val ep=e.optInt("episode");val media=e.optJSONObject("media")?.let{publicTitle(it)}?:return@mapNotNull null;val id=e.optInt("id");if(id<=0||!TvDiscoveryPolicy.future(ep,at,after,before))null else Airing(id,ep,at,media)}.distinctBy{it.id}.sortedBy{it.at}
        return PublicPage(titles,airings,data.optJSONObject("pageInfo")?.optBoolean("hasNextPage")==true)
    }
    /** Requested only on the Related screen, never for artwork thumbnails. */
    @Synchronized fun extras(id:Int):Extras {
        require(id>0)
        val query="query (\$id:Int!){Media(id:\$id,type:ANIME){id type isAdult trailer{id site} relations{nodes{$PUBLIC_FIELDS}} recommendations(perPage:12,sort:RATING_DESC){nodes{mediaRecommendation{$PUBLIC_FIELDS}}}}}"
        val m=send(JSONObject().put("query",query).put("variables",JSONObject().put("id",id))).optJSONObject("data")?.optJSONObject("Media")?:error("Metadata unavailable")
        require(m.optInt("id")==id&&m.first("type")=="ANIME"&&!m.optBoolean("isAdult",false))
        val related=m.optJSONObject("relations")?.array("nodes")?.objects(24).orEmpty().mapNotNull{publicTitle(it)}.filter{it.id!=id}.distinctBy{it.id}.take(12)
        val recommendations=m.optJSONObject("recommendations")?.array("nodes")?.objects(12).orEmpty().mapNotNull{it.optJSONObject("mediaRecommendation")?.let{v->publicTitle(v)}}.filter{it.id!=id&&related.none{r->r.id==it.id}}.distinctBy{it.id}.take(12)
        return Extras(m.optJSONObject("trailer")?.takeIf{it.first("site").equals("youtube",true)}?.first("id")?.let{TvDiscoveryPolicy.youtube(it)},related,recommendations)
    }
    private fun send(payload:JSONObject):JSONObject {
        val now=System.currentTimeMillis();if(nextRequest>now)Thread.sleep(nextRequest-now);nextRequest=System.currentTimeMillis()+2200L
        val req=Request.Builder().url("https://graphql.anilist.co").header("Accept","application/json").post(payload.toString().toRequestBody("application/json".toMediaType())).build()
        val call=Network.client.newCall(req);call.timeout().timeout(12,TimeUnit.SECONDS)
        return call.execute().use{r->if(!r.isSuccessful)throw java.io.IOException("Metadata HTTP ${r.code}");val body=requireNotNull(r.body);require(body.contentLength()<=512*1024);val bytes=java.io.ByteArrayOutputStream();body.byteStream().use{input->val buf=ByteArray(4096);while(true){val n=input.read(buf);if(n<0)break;require(bytes.size()+n<=512*1024);bytes.write(buf,0,n)}};JSONObject(bytes.toString("UTF-8"))}
    }
    private data class Cached(val result:Supplement?,val expires:Long)
    private val cache=linkedMapOf<String,Cached>()
    private var nextRequest=0L
    @Synchronized fun lookup(title:String):Supplement? {
        val key=MetadataPolicy.normalized(title);require(key.isNotBlank()&&title.length<=240)
        val now=System.currentTimeMillis();cache[key]?.takeIf{it.expires>now}?.let{return it.result}
        val payload=JSONObject().put("query","query (\$search: String) { Page(page:1,perPage:8){ media(search:\$search,type:ANIME){ id title{romaji english native userPreferred} synonyms coverImage{large extraLarge} episodes description(asHtml:false) seasonYear genres isAdult } } }").put("variables",JSONObject().put("search",title))
        val response=send(payload)
        val result=run {
            val data=response.optJSONObject("data")?.optJSONObject("Page")?.optJSONArray("media")?.objects(8).orEmpty().filter{!it.optBoolean("isAdult",false)}
            val exact=data.filter{m->val titles=m.optJSONObject("title")?:JSONObject();val syn=m.optJSONArray("synonyms");(listOf("romaji","english","native","userPreferred").map{titles.first(it)}+(0 until minOf(syn?.length()?:0,50)).map{syn?.optString(it).orEmpty()}).any{MetadataPolicy.exact(it,title)}}
            exact.singleOrNull()?.let{m->val t=m.optJSONObject("title")?:JSONObject();val cover=m.optJSONObject("coverImage")?.first("extraLarge","large").orEmpty();val safeCover=Policy.https(cover)?.takeIf{Policy.host(it) in listOf("s4.anilist.co","s3.anilist.co","img.anili.st")}.orEmpty();val genres=m.optJSONArray("genres");Supplement(t.first("english","romaji","native").ifBlank{title},safeCover,m.optInt("episodes").takeIf{it>0},m.first("description").replace(Regex("<[^>]*>")," ").take(1500),m.optInt("seasonYear").takeIf{it>0},(0 until minOf(genres?.length()?:0,12)).map{genres?.optString(it).orEmpty()},m.optInt("id"))}
        }
        if(cache.size>=100)cache.clear();cache[key]=Cached(result,System.currentTimeMillis()+if(result==null)600_000L else 86_400_000L);return result
    }
}
