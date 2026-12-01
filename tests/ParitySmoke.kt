package com.kinetiq.player.fireos
fun main(){
    val s=SpoilerShield;val d=SpoilerShield.Depth.entries
    check(!s.hide(false,d[0],false));check(s.hide(false,d[1],false));check(!s.hide(true,d[1],false));check(s.hide(true,d[2],false));check(!s.hide(false,d[2],true));check(s.protectExtras(d[2],false));check(!s.protectExtras(d[2],true))
    val t=TelevisionContinuity
    val ids=listOf("one","two","three")
    check(t.resumeIndex(ids,"one",{it=="one"},{100L})==1)
    check(t.resumeIndex(ids,"two",{false},{if(it=="two")50L else 100L})==1)
    check(t.resumeIndex(ids,null,{it=="one"},{0L})==1)
    check(t.progressPercent(150,100)==100);check(t.progressPercent(-1,100)==0);check(t.progressPercent(10,0)==0)
    check(t.matchesCategory("Anime","Anime"));check(!t.matchesCategory("Anime","Movies"));check(t.matchesCategory("Movies & TV","Movies"));check(!t.matchesCategory("Live TV","Series"))
    check(t.episodeMatches("3","Secret death","3",true));check(!t.episodeMatches("3","Secret death","death",true));check(t.episodeMatches("3","Secret death","death",false))
    check(ScenePolicy.valid(1000,6000));check(!ScenePolicy.valid(7000,6000));check(!ScenePolicy.compatible(100000,120000));check(ScenePolicy.map(50000,100000,101000)==50500L);check(ScenePolicy.map(50000,100000,120000)==null)
    println("25 portable parity assertions passed")
}
