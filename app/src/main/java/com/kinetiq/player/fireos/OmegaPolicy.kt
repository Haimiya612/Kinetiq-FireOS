package com.kinetiq.player.fireos

/** TV adaptation of the iOS appearance, Watch Plans and playback queue policies. */
object OmegaPolicy {
    enum class Focus { OUTLINE, LIFT, GLOW, BAR }
    data class Experience(val name:String,val radius:Int,val focus:Focus,val font:String,val spacing:Int,val poster:Boolean,val sidebar:Boolean,val tint:Float,val titleSize:Float)
    val experiences=linkedMapOf(
        "signature" to Experience("Signature",12,Focus.GLOW,"sans-serif",8,true,true,.16f,25f),
        "cinema" to Experience("Cinema",4,Focus.LIFT,"sans-serif-condensed",6,false,true,.08f,26f),
        "anime" to Experience("Anime",10,Focus.OUTLINE,"sans-serif-medium",8,true,false,.22f,24f),
        "aurora" to Experience("Aurora",16,Focus.GLOW,"sans-serif-light",10,false,true,.18f,24f),
        "nocturne" to Experience("Nocturne",18,Focus.LIFT,"sans-serif-light",12,false,false,.06f,28f),
        "studio" to Experience("Studio",8,Focus.BAR,"sans-serif-medium",6,false,true,.12f,23f),
        "prism" to Experience("Prism",18,Focus.GLOW,"sans-serif",10,true,true,.25f,26f),
        "atelier" to Experience("Atelier",2,Focus.OUTLINE,"serif",12,false,false,.06f,25f),
        "signal" to Experience("Signal",5,Focus.BAR,"sans-serif-medium",6,false,true,.09f,22f),
        "ember" to Experience("Ember",11,Focus.LIFT,"sans-serif-condensed",8,true,false,.19f,23f),
        "vault" to Experience("Vault",6,Focus.OUTLINE,"sans-serif",4,true,true,.08f,22f),
        "zen" to Experience("Zen",0,Focus.BAR,"serif",10,true,false,.04f,23f),
        "nebula" to Experience("Nebula",20,Focus.GLOW,"sans-serif-light",12,false,true,.22f,27f),
        "synthetiq" to Experience("Synthetiq",7,Focus.OUTLINE,"sans-serif-medium",4,true,true,.10f,22f)
    )
    fun experience(id:String)=experiences[id]?:experiences.getValue("signature")
    // Saved explicit layouts win. Theme-native is a third, opt-in mode.
    fun poster(theme:String,layout:String)=when(layout){"LIBRARY"->true;"THEME"->experience(theme).poster;else->false}
    fun hero(theme:String,layout:String)=layout=="CINEMATIC"||layout=="THEME"&&!experience(theme).poster
    fun cardLimit(lowMemory:Boolean,library:Boolean)=if(lowMemory)if(library)18 else 12 else if(library)30 else 18
    fun text(value:String,max:Int)=TvInputPolicy.limit(value.trim(),max)
    data class Entry(val source:String,val id:String,val title:String){val key get()=Policy.key(source,id,"")}
    fun entry(source:String,id:String,title:String):Entry? {
        if(source.isBlank()||source.length>160||id.isBlank()||id.length>8192||source.any{it.isISOControl()}||id.any{it.isISOControl()})return null
        val clean=text(title,350);return if(clean.isEmpty())null else Entry(source,id,clean)
    }
    fun add(queue:List<Entry>,entry:Entry,max:Int=100)=if(queue.any{it.key==entry.key})queue else (queue+entry).take(max.coerceIn(1,100))
    fun move(queue:List<Entry>,key:String,delta:Int):List<Entry>{val i=queue.indexOfFirst{it.key==key};if(i<0||delta !in listOf(-1,1)||i+delta !in queue.indices)return queue;return queue.toMutableList().apply{val entry=removeAt(i);add(i+delta,entry)}}
    fun recent(list:List<Entry>,entry:Entry)= (listOf(entry)+list.filterNot{it.key==entry.key}).take(30)
    data class Plan(val id:String,val series:String,val episode:String,val start:Long,val note:String,val created:Long)
    fun plan(id:String,series:String,episode:String,start:Long,note:String,created:Long):Plan?{
        if(!id.matches(Regex("[A-Za-z0-9-]{1,80}"))||start !in 0..4102444800000L||created !in 0..4102444800000L)return null
        val s=text(series,160);val e=text(episode,100);if(s.isBlank()||e.isBlank())return null
        return Plan(id,s,e,start,text(note,200),created)
    }
    fun plans(list:List<Plan>,upcoming:Boolean,now:Long)=list.distinctBy{it.id}.filter{!upcoming||it.start>=now}.let{if(upcoming)it.sortedBy{p->p.start}else it.sortedByDescending{p->p.start}}.take(100)
    fun invitation(p:Plan):String="Kinetiq Watch Plan\n${p.series} · Episode ${p.episode}\n${java.time.Instant.ofEpochMilli(p.start)} UTC\n"+(if(p.note.isBlank())"" else "Note: ${p.note}\n")+"Bring your own authorized playback source. No stream link or live synchronization."
    // Only opaque identifiers are allowed in portable exports. URLs/queries/credentials are never exported.
    fun portableId(s:String)=s.matches(Regex("[A-Za-z0-9._~-]{1,160}"))&&!s.contains("://")&&!s.startsWith("http",true)
    fun portableKey(key:String)=NexusIdentity.parse(key)?.let{portableId(it.source)&&portableId(it.title)&&(it.episode.isEmpty()||portableId(it.episode))}==true
    enum class Settings(val label:String){EXPERIENCE("Experience"),PLAYER("Playback"),PROFILE("Profile & library"),SOURCES("Sources & metadata"),SYSTEM("Updates & support")}
}
