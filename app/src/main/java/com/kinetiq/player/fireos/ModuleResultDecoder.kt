package com.kinetiq.player.fireos

import org.json.JSONArray
import org.json.JSONObject
import org.json.JSONTokener
import java.net.URI

/** Port of iOS ModuleRuntimeDecoder's bounded discovery/episode DTO contracts.
 * These are not playable catalogues; only a reviewed runtime can resolve them. */
object ModuleResultDecoder {
    data class Media(val id:String,val title:String,val href:String,val artwork:String,val synopsis:String,val badge:String="",val year:String="",val backdrop:String="")
    data class Chapter(val id:String,val number:String,val href:String,val title:String,val artwork:String,val synopsis:String,val sub:Boolean,val dub:Boolean)
    private val wrappers=listOf("results","items","episodes","data","anime","list","entries","records","result","payload","response","searchResults","search_results","titles","media","content","nodes","edges","episodeList","episode_list","chapterList","cards")
    private fun items(value:Any?,depth:Int=0):List<JSONObject>{
        if(depth>6)return emptyList()
        return when(value){
            is String->if(value.length<=524288&&value.trimStart().firstOrNull() in listOf('[','{')) runCatching{items(JSONTokener(value).nextValue(),depth+1)}.getOrDefault(emptyList()) else emptyList()
            is JSONArray->value.objects(5000).map{if(!it.has("title")&&!it.has("name"))it.optJSONObject("node")?:it else it}
            is JSONObject->wrappers.firstNotNullOfOrNull{k->items(value.opt(k),depth+1).takeIf{it.isNotEmpty()}}?:emptyList()
            else->emptyList()
        }
    }
    private fun url(base:String,s:String):String=if(s.isBlank())"" else runCatching{Policy.https(URI(base).resolve(s).toString())?:""}.getOrDefault("")
    /** Prefer explicit high-resolution variants; never construct or guess a CDN URL. */
    private fun artwork(j:JSONObject,base:String,keys:List<String>):String{
        fun candidate(value:Any?,depth:Int=0):String {
            if(depth>2)return ""
            return when(value){
                is String->url(base,value)
                is JSONObject->listOf("extraLarge","original","large","high","full","url","src","href","medium","small","thumbnail").firstNotNullOfOrNull{k->candidate(value.opt(k),depth+1).takeIf{it.isNotBlank()}}.orEmpty()
                else->""
            }
        }
        return keys.firstNotNullOfOrNull{k->candidate(j.opt(k)).takeIf{it.isNotBlank()}}.orEmpty()
    }
    fun search(raw:Any?,base:String,max:Int):List<Media> = items(raw).mapNotNull{j->
        val name=j.first("title","name","label","animeTitle","anime_title","seriesTitle","series_title","displayTitle")
        val href=j.first("href","url","link","detailUrl","detailURL","detail_url","animeUrl","anime_url","permalink","id","animeId","anime_id","seriesId","series_id","mediaId")
        if(name.isBlank()||href.isBlank()||href.length>8192||href.any{it.isISOControl()})return@mapNotNull null
        val id=j.first("id","animeId","anime_id","seriesId","series_id","mediaId").ifBlank{href}
        Media(id,name.take(240),href,artwork(j,base,listOf("posterHighRes","coverImage","posterImage","posterUrl","posterURL","poster_url","poster","coverUrl","coverURL","cover_url","cover","artwork","imageUrl","imageURL","image_url","image","thumbnailUrl","thumbnailURL","thumbnail")),j.first("description","synopsis","summary","overview").take(3500),if(listOf("streamCached","fast","isFast","cached").any{j.optBoolean(it,false)})"FAST" else if(j.optBoolean("isMovie",false))"Movie" else "",j.first("year","releaseYear").take(12),artwork(j,base,listOf("backdropUrl","backdropURL","backdrop","bannerImage","bannerUrl","landscapeImage","fanart")))
    }.distinctBy{it.id}.take(max.coerceIn(1,100))
    /** Hydrate display metadata without changing the selected source's stable identity or reference. */
    fun details(raw:Any?,base:String,fallback:Media):Media {
        val j=raw as? JSONObject ?: return fallback
        return fallback.copy(
            artwork=artwork(j,base,listOf("posterHighRes","coverImage","image","poster","thumbnail","cover","posterUrl","imageUrl")).ifBlank{fallback.artwork},
            synopsis=j.first("description","synopsis","summary","overview","plot").take(3500).ifBlank{fallback.synopsis},
            year=j.first("year","releaseYear").take(12).ifBlank{fallback.year},backdrop=artwork(j,base,listOf("backdropUrl","backdropURL","backdrop","bannerImage","bannerUrl","landscapeImage","fanart")).ifBlank{fallback.backdrop})
    }
    private fun flag(j:JSONObject,key:String,fallback:Boolean):Boolean=when(val value=j.opt(key)){is Boolean->value;is Number->value.toDouble()!=0.0;else->j.optBoolean(key,fallback)}
    fun episodes(raw:Any?,base:String):List<Chapter> = items(raw).mapIndexedNotNull{i,j->
        val href=j.first("href","url","link","episodeUrl","episodeURL","watchUrl","watchURL","episodeLink","episode_url","watch_url","episode_link","permalink","src","episodeId","episode_id","id")
        if(href.isBlank()||href.length>8192)return@mapIndexedNotNull null
        val title=j.first("episodeTitle","episode_title","episodeName","episode_name","name","title","englishTitle","english_title")
        val number=j.first("number","episode","episodeNumber","episode_number","episodeIndex","episode_index","ep").ifBlank{Regex("(?i)^(?:episode|ep\\.?)[ ]*([0-9]+(?:\\.[0-9]+)?)").find(title)?.groupValues?.get(1)?:"${i+1}"}
        Chapter(j.first("id","episodeId","episode_id","slug","key").ifBlank{href},number,href,title.ifBlank{"Episode $number"}.take(240),artwork(j,base,listOf("episodeThumbnail","episode_thumbnail","episodeImage","episode_image","still","stillUrl","still_path","thumbnailUrl","thumbnailURL","thumbnail_url","thumbnail","thumb","imageUrl","imageURL","image","poster","cover")),j.first("synopsis","description","summary","overview").take(600),flag(j,"subAvailable",true),flag(j,"dubAvailable",false))
    }.distinctBy{it.id}.take(500)
}
