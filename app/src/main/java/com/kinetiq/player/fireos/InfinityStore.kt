package com.kinetiq.player.fireos

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject
import java.util.UUID

/** Only local, profile-scoped, bounded storage. No credentials or raw streams. */
class InfinityStore(context:Context){
    private val prefs=context.getSharedPreferences("kinetiq_aurora",Context.MODE_PRIVATE)
    private fun key(p:String,field:String)="p:$p:infinity:$field"
    private fun array(p:String,f:String)=runCatching{JSONArray(prefs.getString(key(p,f),"[]"))}.getOrDefault(JSONArray())
    fun language(p:String)=InfinityPolicy.Language.entries.firstOrNull{it.name==prefs.getString(key(p,"language"),"")}?:InfinityPolicy.Language.ASK
    fun setLanguage(p:String,value:InfinityPolicy.Language){prefs.edit().putString(key(p,"language"),value.name).apply()}
    fun recent(p:String):List<String>{val a=array(p,"search");return (0 until minOf(a.length(),20)).mapNotNull{a.optString(it).let(InfinityPolicy::query).takeIf{v->v.isNotBlank()}}.distinctBy{it.lowercase(java.util.Locale.ROOT)}}
    fun remember(p:String,q:String){if(!prefs.getBoolean("p:$p:incognito",false)&&enabled(p))prefs.edit().putString(key(p,"search"),JSONArray(InfinityPolicy.recent(recent(p),q)).toString()).apply()}
    fun clear(p:String){prefs.edit().remove(key(p,"search")).apply()}
    fun enabled(p:String)=prefs.getBoolean(key(p,"searchEnabled"),true)
    fun toggle(p:String){val next=!enabled(p);prefs.edit().putBoolean(key(p,"searchEnabled"),next).apply();if(!next)clear(p)}
    fun collections(p:String)=array(p,"collections").objects(20).mapNotNull{j->InfinityPolicy.collection(j.optString("id"),j.optString("name"),j.array("entries").objects(100).mapNotNull{OmegaPolicy.entry(it.optString("source"),it.optString("id"),it.optString("title"))})}.distinctBy{it.id}
    private fun save(p:String,items:List<InfinityPolicy.Collection>):Boolean{val raw=JSONArray(items.take(20).map{c->JSONObject().put("id",c.id).put("name",c.name).put("entries",JSONArray(c.entries.map{e->JSONObject().put("source",e.source).put("id",e.id).put("title",e.title)}))}).toString();if(raw.toByteArray(Charsets.UTF_8).size>512*1024)return false;prefs.edit().putString(key(p,"collections"),raw).apply();return true}
    fun create(p:String,name:String):Boolean{val old=collections(p);if(old.size>=20||!InfinityPolicy.uniqueName(name,old))return false;val c=InfinityPolicy.collection(UUID.randomUUID().toString(),name,emptyList())?:return false;return save(p,old+c)}
    fun rename(p:String,id:String,name:String):Boolean{val old=collections(p);if(old.none{it.id==id}||!InfinityPolicy.uniqueName(name,old,id))return false;return save(p,old.map{if(it.id==id)it.copy(name=InfinityPolicy.name(name))else it})}
    fun delete(p:String,id:String){save(p,collections(p).filterNot{it.id==id})}
    fun toggleEntry(p:String,id:String,entry:OmegaPolicy.Entry):Boolean{val clean=OmegaPolicy.entry(entry.source,entry.id,entry.title)?:return false;val old=collections(p);val c=old.firstOrNull{it.id==id}?:return false;val present=c.entries.any{it.key==clean.key};if(!present&&c.entries.size>=100)return false;val list=if(present)c.entries.filterNot{it.key==clean.key}else c.entries+clean;return save(p,old.map{if(it.id==id)it.copy(entries=list)else it})}
    fun removeEntry(p:String,id:String,key:String){save(p,collections(p).map{if(it.id==id)it.copy(entries=it.entries.filterNot{e->e.key==key})else it})}
}

/** In-process display-only bridge. Direct catalogue streams remain in MainActivity. */
object LibrarySnapshot {
    private var owner:String?=null
    private var entries:List<InfinityPolicy.LibraryItem> = emptyList()
    fun set(profile:String,items:List<InfinityPolicy.LibraryItem>){owner=profile;entries=items.take(1000)}
    fun get(profile:String)=if(profile==owner)entries else emptyList()
    fun clear(){owner=null;entries=emptyList()}
}
