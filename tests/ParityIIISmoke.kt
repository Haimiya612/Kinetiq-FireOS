package com.kinetiq.player.fireos
fun main(){
    val p=TvDiscoveryPolicy;var n=0
    fun verify(value:Boolean){check(value);n++}
    verify(p.layout(null)==TvDiscoveryPolicy.Layout.CINEMATIC);verify(p.layout("LIBRARY")==TvDiscoveryPolicy.Layout.LIBRARY);verify(p.layout("unknown")==TvDiscoveryPolicy.Layout.CINEMATIC)
    for(w in listOf(320,480,640,720,960,1280,1920,2400))for(wide in listOf(false,true)){val g=p.grid(w,wide);verify(g.columns in 1..10);verify(g.columns*(g.width+12)<=w);verify(g.height==(if(wide)g.width*9/16 else g.width*3/2))}
    verify(p.titleKey("Kōri no Hana")=="korinohana");verify(p.favoriteMatch(listOf("Blue Box"),setOf("bluebox")));verify(!p.favoriteMatch(listOf("Blue Box Season 2"),setOf("bluebox")));verify(!p.favoriteMatch(listOf(""),setOf("")))
    verify(p.youtube("AbCdEf_12-3")=="https://www.youtube.com/watch?v=AbCdEf_12-3");verify(p.youtube("https://x.y")==null);verify(p.youtube("1234567890")==null);verify(p.youtube("AbCdEf_12/3")==null)
    verify(p.future(2,101,100,200));verify(!p.future(0,101,100,200));verify(!p.future(1,100,100,200));verify(!p.future(1,200,100,200));verify(p.nextPage(6,true)==7);verify(p.nextPage(7,true)==null);verify(p.nextPage(1,false)==null);verify(p.validGenre("Romance"));verify(!p.validGenre("made up"));verify(p.validGenre(null));println("$n PARITY III portable assertions passed")
}
