package com.kinetiq.player.fireos

import org.json.JSONArray
import org.json.JSONObject
import org.json.JSONTokener

/** Port of Kinetiq iOS's source-owned discovery and live-channel DTO contracts. */
object ModuleDiscovery {
    data class Shelf(val id:String,val title:String,val feedId:String?,val cards:List<ModuleResultDecoder.Media>,val style:String="poster")
    data class Feed(val cards:List<ModuleResultDecoder.Media>,val page:Int,val more:Boolean)
    data class Channel(val id:String,val title:String,val category:String,val language:String,val artwork:String,val reference:String=id)
    private fun cards(rows:JSONArray,base:String,limit:Int):List<ModuleResultDecoder.Media>{
        val normalized=JSONArray()
        rows.objects(limit*3).forEach{item->
            val reference=item.first("href","url","link","id","animeId","seriesId")
            if(reference.isNotBlank())normalized.put(JSONObject(item.toString()).put("href",reference))
        }
        return ModuleResultDecoder.search(normalized,base,limit)
    }
    fun home(raw:String,base:String):List<Shelf>{
        val root=JSONTokener(raw).nextValue() as? JSONObject?:return emptyList()
        return root.array("sections").objects(24).mapNotNull{section->
            val id=section.first("id","key").take(160);val list=cards(section.array("items"),base,40)
            if(id.isBlank()||list.isEmpty())return@mapNotNull null
            val view=section.optJSONObject("viewAll")
            val feed=view?.takeIf{it.first("mode").equals("feed",true)}?.first("feedId","feedID")?.takeIf{it.isNotBlank()&&it.length<=160}
            Shelf(id,section.first("title","name").ifBlank{id}.take(100),feed,list,section.first("style").ifBlank{"poster"}.take(35))
        }.distinctBy{it.id}.take(12)
    }
    fun homeDiagnostic(raw:String,base:String):String {
        val root=runCatching{JSONTokener(raw).nextValue()}.getOrNull()
        if(root !is JSONObject)return "Discovery response is not an object"
        val sections=root.array("sections").objects(24)
        val incoming=sections.sumOf{it.array("items").length()}
        val missingId=sections.count{it.first("id","key").isBlank()}
        val accepted=runCatching{home(raw,base)}.getOrDefault(emptyList())
        return "${accepted.size} decoded shelves • ${sections.size} input sections • $incoming input items • $missingId sections missing ID"
    }
    fun feed(raw:String,base:String,requested:Int):Feed{
        val root=JSONTokener(raw).nextValue();val obj=root as? JSONObject
        val rows=when(root){is JSONArray->root;is JSONObject->root.array("items");else->JSONArray()}
        val items=cards(rows,base,60.coerceAtMost(100));val page=(obj?.optInt("page",requested)?:requested).coerceIn(1,1000)
        return Feed(items,page,obj?.optBoolean("hasMore")==true&&items.isNotEmpty()&&page<1000)
    }
    fun channels(raw:String,base:String,legacySearch:Boolean=false):List<Channel>{
        val root=JSONTokener(raw).nextValue();val rows=when(root){is JSONArray->root;is JSONObject->root.array("items");else->JSONArray()}
        return rows.objects(500).mapNotNull{j->
            if(j.first("kind").ifBlank{"channel"}.lowercase()!="channel")return@mapNotNull null
            val id=j.first("id","channelId","channelID");val title=j.first("title","name","label")
            if(id.isBlank()||id.length>512||title.isBlank()||title.length>350||id.any{it.isISOControl()}||title.any{it.isISOControl()})return@mapNotNull null
            Channel(id,title,j.first("category").ifBlank{"Channels"}.take(80),j.first("language").take(80),ModuleBridge.publicUrl(base,j.first("imageUrl","imageURL","posterUrl","poster","image","logo")).orEmpty(),if(legacySearch)j.first("href","url","link").takeIf{it.length<=2048&&it.none{c->c.isISOControl()}}?.ifBlank{id}?:id else id)
        }.distinctBy{it.id}
    }
}
