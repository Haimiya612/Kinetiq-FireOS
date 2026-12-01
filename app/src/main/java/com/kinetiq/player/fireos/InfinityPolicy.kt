package com.kinetiq.player.fireos

import java.util.Locale
import kotlin.math.abs

/** TITAN 01N title similarity port. Ranking is presentation only, never identity matching. */
object InfinityPolicy {
    fun normalized(value:String)=java.text.Normalizer.normalize(value.take(240),java.text.Normalizer.Form.NFD).replace(Regex("\\p{M}+"),"").lowercase(Locale.ROOT).replace(Regex("[^\\p{L}\\p{N}]+")," ").trim()
    fun similarity(left:String,right:String):Double {
        val a=normalized(left).replace(" ","").codePoints().toArray();val b=normalized(right).replace(" ","").codePoints().toArray()
        if(a.isEmpty()||b.isEmpty())return 0.0
        if(a.contentEquals(b))return 1.0
        if(minOf(a.size,b.size)<5||abs(a.size-b.size)>maxOf(a.size,b.size)/3)return 0.0
        var row=IntArray(b.size+1){it};var next=IntArray(b.size+1)
        for(i in a.indices){next[0]=i+1;for(j in b.indices)next[j+1]=minOf(row[j+1]+1,next[j]+1,row[j]+if(a[i]==b[j])0 else 1);val previous=row;row=next;next=previous}
        return 1.0-row[b.size].toDouble()/maxOf(a.size,b.size)
    }
    fun titleScore(query:String,aliases:List<String>)=aliases.take(24).maxOfOrNull{similarity(query,it)}?:0.0
    fun <T> ranked(query:String,items:List<T>,title:(T)->String):List<T> = items.map{it to titleScore(query,listOf(title(it)))}.sortedByDescending{it.second}.map{it.first}
    fun query(value:String)=TvInputPolicy.limit(value.trim(),200)
    fun recent(old:List<String>,value:String):List<String>{val q=query(value);return if(q.isBlank())old else (listOf(q)+old.filterNot{it.equals(q,true)}).take(20)}
    fun name(value:String)=TvInputPolicy.limit(value.trim(),40)
    data class Collection(val id:String,val name:String,val entries:List<OmegaPolicy.Entry>)
    fun collection(id:String,name:String,entries:List<OmegaPolicy.Entry>):Collection?=id.takeIf{it.matches(Regex("[A-Za-z0-9-]{1,80}"))}?.let{valid->name(name).takeIf{it.isNotBlank()}?.let{Collection(valid,it,entries.distinctBy{e->e.key}.take(100))}}
    fun uniqueName(value:String,existing:List<Collection>,except:String?=null)=name(value).isNotBlank()&&existing.none{it.id!=except&&it.name.equals(name(value),true)}
    enum class LibrarySort(val label:String){RECENT("Recent"),TITLE("A–Z"),SOURCE("Source"),SAVED("Saved order")}
    data class LibraryItem(val entry:OmegaPolicy.Entry,val artwork:String="",val kind:String="",val favorite:Boolean=false,val watched:Boolean=false,val inProgress:Boolean=false,val updated:Long=0,val position:Long=0,val duration:Long=0,val completed:Boolean=false)
    fun filter(items:List<LibraryItem>,query:String,source:String?,sort:LibrarySort):List<LibraryItem>{
        val q=normalized(query);val matches=items.distinctBy{it.entry.key}.filter{(source==null||it.entry.source==source)&&(q.isBlank()||normalized(it.entry.title).contains(q))}
        return when(sort){LibrarySort.RECENT->matches.sortedByDescending{it.updated};LibrarySort.TITLE->matches.sortedBy{normalized(it.entry.title)};LibrarySort.SOURCE->matches.sortedWith(compareBy({it.entry.source},{normalized(it.entry.title)}));LibrarySort.SAVED->matches}
    }
    fun percent(pos:Long,dur:Long):Int?=if(dur<=0||pos<0||pos>dur)null else (pos.toDouble()*100/dur).toInt().coerceIn(0,100)
    enum class Language(val label:String){ASK("Ask every time"),SUB("Sub / original"),DUB("Dub")}
    fun preferredLanguage(preference:Language,sub:Boolean,dub:Boolean):String?=when(preference){Language.ASK->null;Language.SUB->"sub".takeIf{sub};Language.DUB->"dub".takeIf{dub}}
    enum class DiscoverySort(val label:String,val api:String){TRENDING("Trending","TRENDING_DESC"),POPULAR("Popular","POPULARITY_DESC"),RATING("Top rated","SCORE_DESC"),NEWEST("Newest","START_DATE_DESC")}
    data class DiscoveryFilter(val finished:Boolean=false,val maximum:Int?=null,val sort:DiscoverySort=DiscoverySort.TRENDING){init{require(maximum==null||maximum in 1..150)};val exclusiveMaximum get()=maximum?.plus(1)}
}
