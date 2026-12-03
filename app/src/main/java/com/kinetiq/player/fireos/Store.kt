package com.kinetiq.player.fireos

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject
import java.util.UUID

data class Profile(val id: String, val name: String, val color: Int, val language: String = "en")
data class Progress(val position: Long, val duration: Long, val completed: Boolean, val updated: Long)
class Store(context: Context) {
    private val defaultLanguage = context.resources.configuration.locales[0].language.takeIf { it in listOf("en","de","tr") } ?: "en"
    private val prefs = context.getSharedPreferences("kinetiq_aurora",Context.MODE_PRIVATE)
    private fun arr(key: String) = runCatching { JSONArray(prefs.getString(key,"[]") ?: "[]") }.getOrDefault(JSONArray())
    fun profiles(): List<Profile> = arr("profiles").objects(8).map { Profile(it.getString("id"),it.getString("name"),it.getInt("color"),it.optString("language","en")) }
    private fun saveProfiles(items: List<Profile>) { prefs.edit().putString("profiles",JSONArray(items.map { JSONObject().put("id",it.id).put("name",it.name).put("color",it.color).put("language",it.language) }).toString()).apply() }
    fun addProfile(name: String): Profile { require(profiles().size < 8 && name.trim().isNotBlank()); val p=Profile(UUID.randomUUID().toString(),name.trim().take(30),profiles().size%6,defaultLanguage); saveProfiles(profiles()+p); return p }
    fun editProfile(p: Profile, name: String, language: String) { require(name.trim().isNotBlank()); saveProfiles(profiles().map { if(it.id==p.id) p.copy(name=name.trim().take(30),language=language) else it }) }
    fun deleteProfile(p: Profile) { saveProfiles(profiles().filterNot { it.id==p.id }); val e=prefs.edit(); prefs.all.keys.filter { it.startsWith("p:${p.id}:") }.forEach { e.remove(it) }; e.apply() }
    fun sources(): List<Source> = arr("sources").objects(20).map { Source(it.getString("id"),it.getString("name"),it.getString("url")) }
    private fun saveSources(s: List<Source>) { prefs.edit().putString("sources",JSONArray(s.map { JSONObject().put("id",it.id).put("name",it.name).put("url",it.url) }).toString()).apply() }
    fun addSource(name: String, url: String): Source { val u=Policy.https(url) ?: error("Enter a valid HTTPS URL"); val id=sha(u); val list=sources(); require(list.size<20 || list.any { it.id==id }); val s=Source(id,name.trim().take(60).ifBlank { Policy.host(u) ?: "Source" },u); saveSources(list.filterNot { it.id==id }+s); return s }
    fun removeSource(s: Source) = saveSources(sources().filterNot { it.id==s.id })
    private fun pk(p: String,k: String) = "p:$p:$k"
    fun favorites(p: String): Set<String> = prefs.getStringSet(pk(p,"favorites"),emptySet())?.toSet() ?: emptySet()
    fun toggleFavorite(p: String,k: String) { val f=favorites(p).toMutableSet(); if(!f.add(k)) f.remove(k); prefs.edit().putStringSet(pk(p,"favorites"),f).putLong(pk(p,"favoriteRevision:${sha(k)}"),System.currentTimeMillis()).putString(pk(p,"favoriteIdentity:${sha(k)}"),k).apply() }
    fun progress(p: String,k: String): Progress? = runCatching { JSONObject(prefs.getString(pk(p,"progress:${sha(k)}"),null) ?: return null).let { Progress(it.getLong("position"),it.getLong("duration"),it.getBoolean("completed"),it.getLong("updated")) } }.getOrNull()
    fun writeProgress(p: String,k: String,pos: Long,dur: Long,completed: Boolean) { if(pos<0 || dur<=0) return; prefs.edit().putString(pk(p,"progress:${sha(k)}"),JSONObject().put("position",pos.coerceAtMost(dur)).put("duration",dur).put("completed",completed).put("updated",System.currentTimeMillis()).put("identity",k).toString()).apply() }
    /** Local Nexus migration inventory only. Never transmits data; old hashed keys remain intact. */
    fun syncInventory(p:String):Pair<Int,Int>{
        val keys=prefs.all
        val identifiable=keys.filterKeys{it.startsWith(pk(p,"progress:"))}.values.count{v->runCatching{NexusIdentity.parse(JSONObject(v as String).optString("identity"))!=null}.getOrDefault(false)}
        return favorites(p).size to identifiable
    }
    fun rememberModule(p:String,source:String,item:ModuleResultDecoder.Media){
        val key=pk(p,"moduleTitles");val items=arr(key).objects(200).filterNot{it.optString("source")==source&&it.optString("id")==item.id}.take(199)
        val record=JSONObject().put("source",source).put("id",item.id).put("title",item.title).put("href",item.href).put("synopsis",item.synopsis).put("badge",item.badge).put("year",item.year).put("backdrop",item.backdrop.takeIf{Policy.https(it)!=null&&java.net.URI(it).rawQuery==null}.orEmpty()).put("artwork",item.artwork.takeIf{Policy.https(it)!=null&&java.net.URI(it).rawQuery==null}.orEmpty())
        prefs.edit().putString(key,JSONArray(listOf(record)+items).toString()).apply()
    }
    fun moduleTitles(p:String):List<Pair<String,ModuleResultDecoder.Media>> = arr(pk(p,"moduleTitles")).objects(200).mapNotNull{j->runCatching{j.getString("source") to ModuleResultDecoder.Media(j.getString("id"),j.getString("title"),j.getString("href"),j.optString("artwork"),j.optString("synopsis"),j.optString("badge"),j.optString("year"),j.optString("backdrop"))}.getOrNull()}
    fun lastModuleEpisode(p:String,source:String,id:String):String?=prefs.getString(pk(p,"lastModuleEpisode:${sha(Policy.key(source,id,""))}"),null)
    fun rememberModuleEpisode(p:String,source:String,id:String,episode:String){prefs.edit().putString(pk(p,"lastModuleEpisode:${sha(Policy.key(source,id,""))}"),episode).apply()}
    data class Scene(val id:String,val position:Long,val duration:Long,val savedAt:Long)
    private fun scenesKey(p:String,identity:String) = pk(p,"scenes:${sha(identity)}")
    fun scenes(p:String,identity:String):List<Scene> = arr(scenesKey(p,identity)).objects(30).mapNotNull{j->runCatching{Scene(j.getString("id"),j.getLong("position"),j.getLong("duration"),j.getLong("savedAt"))}.getOrNull()?.takeIf{ScenePolicy.valid(it.position,it.duration)}}
    private fun saveScenes(p:String,identity:String,items:List<Scene>){prefs.edit().putString(scenesKey(p,identity),JSONArray(items.take(30).map{JSONObject().put("id",it.id).put("position",it.position).put("duration",it.duration).put("savedAt",it.savedAt)}).toString()).apply()}
    fun addScene(p:String,identity:String,position:Long,duration:Long):Boolean {
        if(incognito(p)||!ScenePolicy.valid(position,duration))return false
        val current=scenes(p,identity);if(current.any{kotlin.math.abs(it.position-position)<1000&&ScenePolicy.compatible(it.duration,duration)})return false
        saveScenes(p,identity,listOf(Scene(UUID.randomUUID().toString(),position,duration,System.currentTimeMillis()))+current);return true
    }
    fun removeScene(p:String,identity:String,id:String){if(!incognito(p))saveScenes(p,identity,scenes(p,identity).filterNot{it.id==id})}
    fun spoilerDepth(p:String)=SpoilerShield.Depth.entries.getOrElse(prefs.getInt(pk(p,"spoilerDepth"),0)){SpoilerShield.Depth.OFF}
    fun setSpoilerDepth(p:String,depth:SpoilerShield.Depth){prefs.edit().putInt(pk(p,"spoilerDepth"),depth.ordinal).apply()}
    data class ViewingSummary(val started:Int,val completed:Int,val inProgress:Int,val favorites:Int)
    /** One scan of the profile ledger; never infers progress across source identities. */
    fun titleProgress(p:String):Map<String,Progress> {
        val latest=mutableMapOf<String,Progress>()
        prefs.all.filterKeys{it.startsWith(pk(p,"progress:"))}.values.forEach{v->
            val j=runCatching{JSONObject(v as String)}.getOrNull()?:return@forEach
            val id=NexusIdentity.parse(j.optString("identity"))?:return@forEach
            if(id.episode.isBlank())return@forEach
            val record=Progress(j.optLong("position",-1),j.optLong("duration",-1),j.optBoolean("completed"),j.optLong("updated"))
            if(record.duration<=0||record.position !in 0..record.duration)return@forEach
            val key=Policy.key(id.source,id.title,"")
            if((latest[key]?.updated?:-1)<record.updated)latest[key]=record
        }
        return latest
    }
    fun favoriteSources(p:String):List<Pair<String,Int>> = favorites(p).mapNotNull{NexusIdentity.parse(it)?.source}.groupingBy{it}.eachCount().toList().sortedWith(compareByDescending<Pair<String,Int>>{it.second}.thenBy{it.first})
    fun sceneCount(p:String):Int = prefs.all.filterKeys{it.startsWith(pk(p,"scenes:"))}.values.sumOf{v->runCatching{JSONArray(v as String).objects(30).count{ScenePolicy.valid(it.optLong("position"),it.optLong("duration"))}}.getOrDefault(0)}
    fun viewingSummary(p:String):ViewingSummary {
        val records=prefs.all.filterKeys{it.startsWith(pk(p,"progress:"))}.values.mapNotNull{v->runCatching{JSONObject(v as String)}.getOrNull()}
        val completed=records.count{it.optBoolean("completed",false)}
        val inProgress=records.count{!it.optBoolean("completed",false)&&it.optLong("position",0)>0}
        return ViewingSummary(completed+inProgress,completed,inProgress,favorites(p).size)
    }
    fun tvLayout(p:String)=TvDiscoveryPolicy.layout(prefs.getString(pk(p,"tvLayout"),null))
    fun setTvLayout(p:String,layout:TvDiscoveryPolicy.Layout){prefs.edit().putString(pk(p,"tvLayout"),layout.name).apply()}
    fun homeProvider(p:String)=prefs.getString(pk(p,"homeProvider"),"").orEmpty()
    fun setHomeProvider(p:String,id:String){prefs.edit().putString(pk(p,"homeProvider"),id).apply()}
    fun homeScope(p:String)=CinemaHomePolicy.scope(prefs.getString(pk(p,"homeScope"),null))
    fun setHomeScope(p:String,scope:CinemaHomePolicy.Scope){prefs.edit().putString(pk(p,"homeScope"),scope.name).apply()}
    fun sideNavigation(p:String)=prefs.getBoolean(pk(p,"sideNavigation"),OmegaPolicy.experience(theme(p)).sidebar)
    fun setSideNavigation(p:String,on:Boolean){prefs.edit().putBoolean(pk(p,"sideNavigation"),on).apply()}
    fun theme(p:String)=prefs.getString(pk(p,"theme"),"signature")?:"signature"
    fun setTheme(p:String,id:String){prefs.edit().putString(pk(p,"theme"),id).apply()}
    fun rgb(p:String):Int?=if(prefs.getBoolean(pk(p,"rgbEnabled"),false))prefs.getInt(pk(p,"rgbColor"),0xff40c2e8.toInt()) else null
    fun setRgb(p:String,color:Int?){val e=prefs.edit().putBoolean(pk(p,"rgbEnabled"),color!=null);if(color!=null)e.putInt(pk(p,"rgbColor"),color);e.apply()}
    fun reduceMotion(p:String)=prefs.getBoolean(pk(p,"reduceMotion"),false)
    fun toggleMotion(p:String){prefs.edit().putBoolean(pk(p,"reduceMotion"),!reduceMotion(p)).apply()}
    fun autoRecovery(p:String)=prefs.getBoolean(pk(p,"autoRecovery"),false)
    fun toggleRecovery(p:String){prefs.edit().putBoolean(pk(p,"autoRecovery"),!autoRecovery(p)).apply()}
    fun subtitleSize(p:String)=prefs.getInt(pk(p,"subtitleSize"),100).takeIf{it in PlayerPersonalization.sizes}?:100
    fun setSubtitleSize(p:String,v:Int){prefs.edit().putInt(pk(p,"subtitleSize"),v.takeIf{it in PlayerPersonalization.sizes}?:100).apply()}
    fun subtitleBackground(p:String)=prefs.getBoolean(pk(p,"subtitleBackground"),true)
    fun toggleSubtitleBackground(p:String){prefs.edit().putBoolean(pk(p,"subtitleBackground"),!subtitleBackground(p)).apply()}
    fun quickDeck(p:String):List<QuickDeckPolicy.Action> = prefs.getString(pk(p,"quickDeck"),null)?.let{QuickDeckPolicy.normalized(it.split(','))}?:QuickDeckPolicy.defaults
    fun setQuickDeck(p:String,actions:List<QuickDeckPolicy.Action>){prefs.edit().putString(pk(p,"quickDeck"),QuickDeckPolicy.normalized(actions.map{it.name}).joinToString(","){it.name}).apply()}
    fun playbackSpeed(p:String)=PlayerPersonalization.speed(prefs.getFloat(pk(p,"playbackSpeed"),1f))
    fun setPlaybackSpeed(p:String,v:Float){prefs.edit().putFloat(pk(p,"playbackSpeed"),PlayerPersonalization.speed(v)).apply()}
    fun fillVideo(p:String)=prefs.getBoolean(pk(p,"fillVideo"),false)
    fun setFillVideo(p:String,v:Boolean){prefs.edit().putBoolean(pk(p,"fillVideo"),v).apply()}
    fun subtitleInk(p:String)=PlayerPersonalization.Ink.entries.firstOrNull{it.name==prefs.getString(pk(p,"subtitleInk"),"")}?:PlayerPersonalization.Ink.WHITE
    fun setSubtitleInk(p:String,v:PlayerPersonalization.Ink){prefs.edit().putString(pk(p,"subtitleInk"),v.name).apply()}
    fun subtitleEdge(p:String)=PlayerPersonalization.Edge.entries.firstOrNull{it.name==prefs.getString(pk(p,"subtitleEdge"),"")}?:PlayerPersonalization.Edge.OUTLINE
    fun setSubtitleEdge(p:String,v:PlayerPersonalization.Edge){prefs.edit().putString(pk(p,"subtitleEdge"),v.name).apply()}
    fun subtitleOpacity(p:String)=prefs.getInt(pk(p,"subtitleOpacity"),100).takeIf{it in PlayerPersonalization.opacities}?:100
    fun setSubtitleOpacity(p:String,v:Int){require(v in PlayerPersonalization.opacities);prefs.edit().putInt(pk(p,"subtitleOpacity"),v).apply()}
    fun subtitleInset(p:String)=prefs.getInt(pk(p,"subtitleInset"),8).takeIf{it in PlayerPersonalization.bottomInsets}?:8
    fun setSubtitleInset(p:String,v:Int){require(v in PlayerPersonalization.bottomInsets);prefs.edit().putInt(pk(p,"subtitleInset"),v).apply()}
    fun subtitleSourceStyles(p:String)=prefs.getBoolean(pk(p,"subtitleSourceStyles"),true)
    fun toggleSubtitleSourceStyles(p:String){prefs.edit().putBoolean(pk(p,"subtitleSourceStyles"),!subtitleSourceStyles(p)).apply()}
    fun resetSubtitleStyle(p:String){val e=prefs.edit();listOf("subtitleInk","subtitleEdge","subtitleOpacity","subtitleInset","subtitleSourceStyles","subtitleSize","subtitleBackground").forEach{e.remove(pk(p,it))};e.apply()}
    fun favoriteRevision(p:String,k:String)=prefs.getLong(pk(p,"favoriteRevision:${sha(k)}"),0)
    fun historyResetAt(p:String)=prefs.getLong(pk(p,"historyResetAt"),0)
    fun keepSignature(p:String)=prefs.getBoolean(pk(p,"signatureBrand"),false)
    fun toggleSignature(p:String){prefs.edit().putBoolean(pk(p,"signatureBrand"),!keepSignature(p)).apply()}
    fun autoplay(p: String) = prefs.getBoolean(pk(p,"autoplay"),true)
    fun toggleAutoplay(p: String) { prefs.edit().putBoolean(pk(p,"autoplay"),!autoplay(p)).apply() }
    fun quality(p: String) = PlayerPersonalization.quality(prefs.getInt(pk(p,"quality"),1080))
    fun setQuality(p: String,v: Int) { prefs.edit().putInt(pk(p,"quality"),PlayerPersonalization.quality(v)).apply() }
    fun seekStep(p:String,forward:Boolean)=prefs.getInt(pk(p,if(forward)"seekForward" else "seekBack"),10).coerceIn(5,60)
    fun setSeekStep(p:String,forward:Boolean,value:Int){require(value in listOf(5,10,15,30,60));prefs.edit().putInt(pk(p,if(forward)"seekForward" else "seekBack"),value).apply()}
    fun bingeLimit(p:String)=prefs.getInt(pk(p,"bingeLimit"),0).coerceIn(0,3)
    fun setBingeLimit(p:String,n:Int){require(n in 0..3);prefs.edit().putInt(pk(p,"bingeLimit"),n).apply()}
    fun incognito(p:String)=prefs.getBoolean(pk(p,"incognito"),false)
    fun toggleIncognito(p:String){prefs.edit().putBoolean(pk(p,"incognito"),!incognito(p)).apply()}
    fun preferredAudio(p:String)=prefs.getString(pk(p,"preferredAudio"),"")?:""
    fun preferredSubtitle(p:String)=prefs.getString(pk(p,"preferredSubtitle"),"")?:""
    fun setTrackLanguage(p:String,audio:Boolean,lang:String){prefs.edit().putString(pk(p,if(audio)"preferredAudio" else "preferredSubtitle"),lang).apply()}
    /** Explicit local export only. Keep URLs, artwork, credentials and profile names out. */
    fun localNexusSnapshot(p:String):String {
        val all=prefs.all;val favorites=favorites(p)
        val identities=(favorites+all.filterKeys{it.startsWith(pk(p,"favoriteIdentity:"))}.values.filterIsInstance<String>()).filter{OmegaPolicy.portableKey(it)&&NexusIdentity.parse(it)?.episode==""}.distinct().sorted().take(400)
        val changes=identities.map{key->JSONObject().put("key",key).put("favorite",key in favorites).put("updated",prefs.getLong(pk(p,"favoriteRevision:${sha(key)}"),0))}
        val records=all.filterKeys{it.startsWith(pk(p,"progress:"))}.values.mapNotNull{value->runCatching{JSONObject(value as String)}.getOrNull()}.mapNotNull{j->
            val key=j.optString("identity");val pos=j.optLong("position",-1);val dur=j.optLong("duration",-1)
            if(!OmegaPolicy.portableKey(key)||NexusIdentity.parse(key)?.episode.isNullOrEmpty()||dur<=0||pos !in 0..dur)null
            else JSONObject().put("key",key).put("position",pos).put("duration",dur).put("completed",j.optBoolean("completed")).put("updated",j.optLong("updated"))
        }.sortedByDescending{it.optLong("updated")}.take(400)
        return JSONObject().put("schema","kinetiq-fireos-nexus-snapshot-v1").put("generatedAt",System.currentTimeMillis()).put("historyResetAt",prefs.getLong(pk(p,"historyResetAt"),0)).put("favorites",JSONArray(changes)).put("progress",JSONArray(records)).toString()
    }
    fun clearHistory(p: String) { val e=prefs.edit(); prefs.all.keys.filter { it.startsWith(pk(p,"progress:"))||it.startsWith(pk(p,"lastModuleEpisode:")) }.forEach { e.remove(it) }; e.putLong(pk(p,"historyResetAt"),System.currentTimeMillis()).apply() }
}
object PlaybackSession {
    data class Data(val profile: Profile,val title: Title,val episodeIndex: Int,val modulePrevious:Boolean=false,val moduleNext:Boolean=false,val completedInSession:Int=0,val moduleLanguage:String="",val livePrevious:Boolean=false,val liveNext:Boolean=false)
    var data: Data? = null
}
