package com.kinetiq.player.fireos

import android.content.Context
import android.security.keystore.KeyGenParameterSpec
import android.security.keystore.KeyProperties
import okhttp3.Request
import okhttp3.HttpUrl.Companion.toHttpUrl
import org.json.JSONObject
import java.security.KeyStore
import javax.crypto.Cipher
import javax.crypto.KeyGenerator
import javax.crypto.SecretKey
import javax.crypto.spec.GCMParameterSpec
import java.util.Base64
import java.util.concurrent.TimeUnit

/** Optional user-owned read token; never exposed to modules, URLs, logs or sync. */
class MetadataVault(context:Context){
    private val prefs=context.getSharedPreferences("kinetiq_metadata_v1",Context.MODE_PRIVATE)
    private val alias="kinetiq_tmdb_read_token_v1"
    private fun key():SecretKey{
        val ks=KeyStore.getInstance("AndroidKeyStore").apply{load(null)}
        (ks.getKey(alias,null) as? SecretKey)?.let{return it}
        return KeyGenerator.getInstance(KeyProperties.KEY_ALGORITHM_AES,"AndroidKeyStore").apply{
            init(KeyGenParameterSpec.Builder(alias,KeyProperties.PURPOSE_ENCRYPT or KeyProperties.PURPOSE_DECRYPT).setBlockModes(KeyProperties.BLOCK_MODE_GCM).setEncryptionPaddings(KeyProperties.ENCRYPTION_PADDING_NONE).setKeySize(256).build())
        }.generateKey()
    }
    fun save(token:String){require(token.length in 20..4096&&token.none{it.isWhitespace()||it.isISOControl()});val cipher=Cipher.getInstance("AES/GCM/NoPadding");cipher.init(Cipher.ENCRYPT_MODE,key());val encrypted=cipher.doFinal(token.toByteArray(Charsets.UTF_8));check(prefs.edit().putString("token",Base64.getEncoder().encodeToString(encrypted)).putString("iv",Base64.getEncoder().encodeToString(cipher.iv)).commit())}
    fun read():String?=runCatching{val encrypted=prefs.getString("token",null)?:return null;val iv=prefs.getString("iv",null)?:return null;val cipher=Cipher.getInstance("AES/GCM/NoPadding");cipher.init(Cipher.DECRYPT_MODE,key(),GCMParameterSpec(128,Base64.getDecoder().decode(iv)));cipher.doFinal(Base64.getDecoder().decode(encrypted)).toString(Charsets.UTF_8)}.getOrNull()
    fun clear(){prefs.edit().remove("token").remove("iv").apply()}
    fun hasToken()=prefs.contains("token")
    fun autoAniList()=prefs.getBoolean("anilist",true)
    fun toggleAniList(){prefs.edit().putBoolean("anilist",!autoAniList()).apply()}
}
object TmdbMetadata {
    data class EpisodeInfo(val title:String,val image:String,val synopsis:String,val runtime:Int?,val airDate:String)
    data class Result(val name:String,val season:Int,val episodes:Map<Int,EpisodeInfo>)
    private val client=Network.client.newBuilder().followRedirects(false).followSslRedirects(false).build()
    private fun request(url:String,token:String):JSONObject{
        require(Policy.host(url)=="api.themoviedb.org")
        val call=client.newCall(Request.Builder().url(url).header("Authorization","Bearer $token").header("Accept","application/json").build());call.timeout().timeout(12,TimeUnit.SECONDS)
        return call.execute().use{r->if(!r.isSuccessful)throw java.io.IOException("TMDB HTTP ${r.code}");val b=requireNotNull(r.body);require(b.contentLength()<=1024*1024);val bytes=java.io.ByteArrayOutputStream();b.byteStream().use{input->val buf=ByteArray(8192);while(true){val n=input.read(buf);if(n<0)break;require(bytes.size()+n<=1024*1024);bytes.write(buf,0,n)}};JSONObject(bytes.toString("UTF-8"))}
    }
    data class DiscoveryTitle(val id:Int,val title:String,val year:String,val overview:String,val poster:String,val backdrop:String)
    data class DiscoveryPage(val titles:List<DiscoveryTitle>,val pages:Int)
    fun discover(query:UnityPolicy.Request,token:String):DiscoveryPage{
        require(UnityPolicy.valid(query));val endpoint=requireNotNull(UnityPolicy.endpoint(query.kind))
        val builder="https://api.themoviedb.org/3/discover/$endpoint".toHttpUrl().newBuilder()
            .addQueryParameter("include_adult","false").addQueryParameter("language","en-US")
            .addQueryParameter("sort_by","popularity.desc").addQueryParameter("page",query.page.toString())
        UnityPolicy.genreId(query)?.let{builder.addQueryParameter("with_genres",it.toString())}
        return decodeDiscovery(request(builder.build().toString(),token),query)
    }
    internal fun decodeDiscovery(json:JSONObject,query:UnityPolicy.Request):DiscoveryPage{
        require(UnityPolicy.valid(query)&&json.optInt("page",-1)==query.page)
        val movie=query.kind=="Movies"
        val items=json.optJSONArray("results")?.objects(20).orEmpty().mapNotNull{j->
            val id=j.optInt("id");val title=j.first(if(movie)"title" else "name").take(240)
            if(id<=0||title.isBlank()||j.optBoolean("adult",true))return@mapNotNull null
            val genres=j.optJSONArray("genre_ids");val ids=(0 until minOf(genres?.length()?:0,32)).mapNotNull{genres?.optInt(it)?.takeIf{n->n>0}}.toSet()
            if(!UnityPolicy.acceptsGenre(query,ids))return@mapNotNull null
            DiscoveryTitle(id,title,UnityPolicy.year(j.first(if(movie)"release_date" else "first_air_date")),j.first("overview").take(1800),UnityPolicy.image(j.first("poster_path")),UnityPolicy.image(j.first("backdrop_path"),true))
        }.distinctBy{it.id}
        return DiscoveryPage(items,json.optInt("total_pages",query.page).coerceIn(1,7))
    }
    fun validate(token:String):Boolean=request("https://api.themoviedb.org/3/authentication",token).optBoolean("success")
    fun poster(title:String,kind:String,token:String):String?{
        if(title.length !in 1..240)return null
        val url="https://api.themoviedb.org/3/search/multi".toHttpUrl().newBuilder().addQueryParameter("query",title).addQueryParameter("include_adult","false").build().toString()
        val match=request(url,token).optJSONArray("results")?.objects(20).orEmpty().filter{j->
            val type=j.first("media_type");type in listOf("tv","movie")&&(kind!="anime"||type=="tv")&&(kind!="movie"||type=="movie")&&listOf("name","title","original_name","original_title").any{MetadataPolicy.exact(j.first(it),title)}
        }.singleOrNull()?:return null
        val path=match.first("poster_path")
        return if(!path.contains("..")&&path.matches(Regex("/[A-Za-z0-9._-]{1,160}")))"https://image.tmdb.org/t/p/w500$path" else null
    }
    fun lookup(title:String,season:Int,token:String):Result?{
        require(season in 1..100&&title.length in 1..240)
        val base=title.replace(Regex("(?i)\\s+(?:season\\s+\\d+|\\d+(?:st|nd|rd|th)\\s+season)\\s*$"),"").trim()
        val search="https://api.themoviedb.org/3/search/tv".toHttpUrl().newBuilder().addQueryParameter("query",base).addQueryParameter("language","en-US").addQueryParameter("include_adult","false").build().toString()
        val match=request(search,token).optJSONArray("results")?.objects(20).orEmpty().filter{MetadataPolicy.exact(it.first("name"),base)||MetadataPolicy.exact(it.first("original_name"),base)}.singleOrNull()?:return null
        val id=match.optInt("id");if(id<=0)return null
        val items=request("https://api.themoviedb.org/3/tv/$id/season/$season",token).optJSONArray("episodes")?.objects(150).orEmpty().mapNotNull{e->
            val number=e.optInt("episode_number");if(number !in 1..10000)return@mapNotNull null
            val path=e.first("still_path");val image=if(!path.contains("..")&&path.matches(Regex("/[A-Za-z0-9._-]{1,160}")))"https://image.tmdb.org/t/p/w500$path" else ""
            number to EpisodeInfo(e.first("name").take(240),image,e.first("overview").take(600),e.optInt("runtime").takeIf{it>0},e.first("air_date").take(10))
        }.toMap()
        return Result(match.first("name").ifBlank{base},season,items)
    }
}
