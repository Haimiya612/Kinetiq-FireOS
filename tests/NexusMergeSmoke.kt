package com.kinetiq.player.fireos
fun main(){
    val key=Policy.key("source","title","episode");val title=Policy.key("source","title","");val s=NexusMerge.Snapshot("a")
    fun e(r:Long,k:NexusMerge.Kind,id:String=key,p:Long=0,f:Boolean=false)=NexusMerge.Event("a",r,"id$r",k,id,f,p,100,false)
    val a=NexusMerge.apply(s,e(1,NexusMerge.Kind.PROGRESS,p=90));val b=NexusMerge.apply(a,e(2,NexusMerge.Kind.PROGRESS,p=20));check(b.progress[key]?.position==20L)
    val c=NexusMerge.apply(b,e(3,NexusMerge.Kind.FAVORITE,title,f=true));val d=NexusMerge.apply(c,e(4,NexusMerge.Kind.FAVORITE,title,f=false));check(d.favorites[title]==false)
    val reset=NexusMerge.apply(d,e(5,NexusMerge.Kind.HISTORY_RESET));check(reset.progress.isEmpty());check(reset.favorites[title]==false);check(NexusMerge.apply(reset,e(2,NexusMerge.Kind.PROGRESS,p=90))==reset)
    check(runCatching{NexusMerge.apply(reset,e(7,NexusMerge.Kind.HISTORY_RESET))}.isFailure);check(runCatching{NexusMerge.apply(reset,e(6,NexusMerge.Kind.HISTORY_RESET).copy(profile="b"))}.isFailure)
    check(MetadataPolicy.exact("Anime 2nd Season","Anime Season 2"));check(!MetadataPolicy.exact("Anime","Anime Season 2"));check(MetadataPolicy.episodeIndex("S2E1")==null)
    println("10 Nexus/metadata assertions passed")
}
