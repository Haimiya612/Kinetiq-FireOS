package com.kinetiq.player.fireos

import org.json.JSONArray
import org.json.JSONObject
import org.json.JSONTokener

/** Port of Kinetiq iOS's source-owned discovery and live-channel DTO contracts. */
object ModuleDiscovery {
    data class Shelf(val id:String,val title:String,val feedId:String?,val cards:List<ModuleResultDecoder.Media>,val style:String="poster")
    data class Feed(val cards:List<ModuleResultDecoder.Media>,val page:Int,val more:Boolean)
    data class Channel(val id:String,val title:String,val category:String,val language:String,val artwork:String,val reference:String=id)
    private fun cards(rows:Any?,base:String,limit:Int)=ModuleResultDecoder.search(rows,base,limit)
    // Only named envelope keys are recognized; unknown nested metadata is never treated as titles.
    private fun envelope(value:Any?,depth:Int=0):Any? {
        if(depth>4)return null
        if(value is String&&value.length<=RuntimeCore.MAX_RESULT)return runCatching{envelope(JSONTokener(value).nextValue(),depth+1)}.getOrNull()
        if(value is JSONArray)return value
        if(value !is JSONObject)return null
        if(listOf("sections","shelves","rows","items","results","titles","entries").any{value.opt(it) is JSONArray})return value
        return listOf("data","result","payload","response").firstNotNullOfOrNull{envelope(value.opt(it),depth+1)}
    }
    private fun sectionRows(value:Any?):List<JSONObject> = when(value){
        is JSONObject->value.array("sections","shelves","rows").objects(24)
        is JSONArray->value.objects(24).filter{listOf("items","results","titles","entries","cards").any{k->it.optJSONArray(k)!=null}}
        else->emptyList()
    }
    private fun rows(section:JSONObject)=section.array("items","results","titles","entries","cards")
    fun home(raw:String,base:String):List<Shelf>{
        val root=envelope(JSONTokener(raw).nextValue())?:return emptyList()
        val sections=sectionRows(root)
        if(sections.isEmpty()){
            val list=cards(root,base,40)
            return if(list.isEmpty())emptyList() else listOf(Shelf("display:catalogue","Catalogue",null,list))
        }
        val used=mutableSetOf<String>()
        return sections.mapIndexedNotNull{index,section->
            val original=section.first("id","key").take(160)
            // Display-only ID: never invent a provider feed ID or change title identity.
            val id=original.ifBlank{"display:section:$index"};val list=cards(rows(section),base,40)
            if(list.isEmpty()||!used.add(id))return@mapIndexedNotNull null
            val view=section.optJSONObject("viewAll")
            val feed=view?.takeIf{it.first("mode").equals("feed",true)}?.first("feedId","feedID")?.takeIf{it.isNotBlank()&&it.length<=160&&it.none{c->c.isISOControl()}}
            Shelf(id,section.first("title","name","label").ifBlank{"Catalogue ${index+1}"}.take(100),feed,list,section.first("style").ifBlank{"poster"}.take(35))
        }.take(12)
    }
    fun homeDiagnostic(raw:String,base:String):String {
        val root=runCatching{envelope(JSONTokener(raw).nextValue())}.getOrNull()
        if(root==null)return "Unrecognized discovery response"
        val sections=sectionRows(root)
        val incoming=if(sections.isNotEmpty())sections.sumOf{rows(it).length()}else when(root){is JSONArray->root.length();is JSONObject->root.array("items","results","titles","entries").length();else->0}
        val missingId=sections.count{it.first("id","key").isBlank()}
        val accepted=runCatching{home(raw,base)}.getOrDefault(emptyList())
        return "${accepted.size} decoded shelves • ${sections.size} input sections • $incoming input items • $missingId sections missing ID"
    }
    fun feed(raw:String,base:String,requested:Int):Feed{
        val root=envelope(JSONTokener(raw).nextValue());val obj=root as? JSONObject
        val items=cards(root,base,60);val page=(obj?.optInt("page",requested)?:requested).coerceIn(1,1000)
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
