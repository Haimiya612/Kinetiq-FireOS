package com.kinetiq.player.fireos
fun main(){
    val a=QuickDeckPolicy.Action.entries;val q=QuickDeckPolicy;val p=PlayerPersonalization
    check(q.maximumPins==8);check(q.defaults.size==6);check(q.normalized(listOf("playPause","bad","playPause","seekBack5"))==listOf(a[0],QuickDeckPolicy.Action.seekBack5));check(q.normalized(emptyList()).isEmpty());check(q.normalized(a.map{it.name}).size==8)
    check(q.add(q.defaults,q.defaults.first())==q.defaults);check(q.add(a.take(8),a[8])==a.take(8));check(q.add(emptyList(),a[0])==listOf(a[0]));check(q.move(a.take(3),a[0],1)==listOf(a[1],a[0],a[2]));check(q.move(a.take(3),a[0],-1)==a.take(3));check(q.move(a.take(3),a[2],2)==a.take(3));check(q.move(a.take(3),a[9],1)==a.take(3))
    check(p.speed(Float.NaN)==1f);check(p.speed(0f)==1f);check(p.speed(.5f)==.5f);check(p.speed(1.75f)==1.75f);check(p.quality(-1)==1080);check(p.qualityHeight(0)==Int.MAX_VALUE);check(p.qualityLabel(0)=="Auto");check(p.qualityLabel(720)=="Up to 720p");check(p.qualityHeight(360)==360)
    check(p.target(10000,90)==9000L);check(p.target(10000,0)==0L);check(p.target(10000,100)==null);check(p.target(0,50)==null);check(p.offset(1000,10000,-10)==0L);check(p.offset(8000,10000,30)==9999L);check(p.offset(0,0,10)==null);check(p.offset(20000,10000,10)==null);check(p.offset(1000,10000,61)==null)
    val en=TrackContinuity.Identity("en","English","text/vtt",0,-1);val de=en.copy(language="de",label="Deutsch");val forced=en.copy(roles=2);val empty=en.copy(language="",label="")
    check(TrackContinuity.match(en,listOf(de,en))==1);check(TrackContinuity.match(en,listOf(en,en))==null);check(TrackContinuity.match(en,listOf(forced))==null);check(TrackContinuity.match(empty,listOf(empty))==null);check(TrackContinuity.match(en,emptyList())==null);check(TrackContinuity.match(en,listOf(de))==null)
    println("36 PARITY II policy assertions passed")
}
