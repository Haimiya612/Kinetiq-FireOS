package com.kinetiq.player.fireos

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject
import java.util.UUID

/** Separate profile-scoped feature data. Deleting a profile also removes this namespace via Store. */
class OmegaStore(context:Context){
    private val prefs=context.getSharedPreferences("kinetiq_aurora",Context.MODE_PRIVATE)
    private fun key(profile:String,field:String)="p:$profile:omega:$field"
    private fun array(profile:String,field:String)=runCatching{JSONArray(prefs.getString(key(profile,field),"[]"))}.getOrDefault(JSONArray())
    private fun write(profile:String,field:String,value:JSONArray){prefs.edit().putString(key(profile,field),value.toString()).apply()}
    private fun entries(profile:String,field:String)=array(profile,field).objects(100).mapNotNull{OmegaPolicy.entry(it.optString("source"),it.optString("id"),it.optString("title"))}.distinctBy{it.key}
    private fun save(profile:String,field:String,items:List<OmegaPolicy.Entry>){write(profile,field,JSONArray(items.map{JSONObject().put("source",it.source).put("id",it.id).put("title",it.title)}))}
    fun queue(profile:String)=entries(profile,"queue")
    fun queued(profile:String,source:String,id:String)=queue(profile).any{it.key==Policy.key(source,id,"")}
    fun toggle(profile:String,source:String,id:String,title:String){val entry=OmegaPolicy.entry(source,id,title)?:return;val old=queue(profile);save(profile,"queue",if(old.any{it.key==entry.key})old.filterNot{it.key==entry.key}else OmegaPolicy.add(old,entry))}
    fun remove(profile:String,key:String)=save(profile,"queue",queue(profile).filterNot{it.key==key})
    fun move(profile:String,key:String,delta:Int)=save(profile,"queue",OmegaPolicy.move(queue(profile),key,delta))
    fun recents(profile:String)=entries(profile,"live")
    fun recent(profile:String,source:String,id:String,title:String){val item=OmegaPolicy.entry(source,id,title)?:return;save(profile,"live",OmegaPolicy.recent(recents(profile),item))}
    fun clearRecents(profile:String)=save(profile,"live",emptyList())
    fun plans(profile:String)=array(profile,"plans").objects(100).mapNotNull{OmegaPolicy.plan(it.optString("id"),it.optString("series"),it.optString("episode"),it.optLong("start",-1),it.optString("note"),it.optLong("created",-1))}
    private fun savePlans(profile:String,plans:List<OmegaPolicy.Plan>){write(profile,"plans",JSONArray(OmegaPolicy.plans(plans,false,0).map{JSONObject().put("id",it.id).put("series",it.series).put("episode",it.episode).put("start",it.start).put("note",it.note).put("created",it.created)}))}
    fun savePlan(profile:String,series:String,episode:String,start:Long,note:String,old:OmegaPolicy.Plan?=null):Boolean{
        val plan=OmegaPolicy.plan(old?.id?:UUID.randomUUID().toString(),series,episode,start,note,old?.created?:System.currentTimeMillis())?:return false
        savePlans(profile,(listOf(plan)+plans(profile).filterNot{it.id==plan.id}).take(100));return true
    }
    fun removePlan(profile:String,id:String)=savePlans(profile,plans(profile).filterNot{it.id==id})
    fun lastProfile()=prefs.getString("omega:lastProfile",null)
    fun setLastProfile(id:String){prefs.edit().putString("omega:lastProfile",id).apply()}
    fun resumeProfile()=prefs.getBoolean("omega:resumeProfile",false)
    fun setResumeProfile(value:Boolean){prefs.edit().putBoolean("omega:resumeProfile",value).apply()}
}
