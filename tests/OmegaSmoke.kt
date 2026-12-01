package com.kinetiq.player.fireos

fun main(){
    val p=OmegaPolicy; var n=0
    fun verify(value:Boolean){check(value){"OMEGA assertion ${n+1}"};n++}
    verify(p.experiences.size==14);verify(p.experiences.values.distinct().size==14)
    verify(p.experience("invalid")==p.experience("signature"))
    for((id,e) in p.experiences){
        verify(e.radius in 0..24);verify(e.spacing in 4..12);verify(e.tint in 0f..1f);verify(e.font.isNotBlank());verify(e.titleSize in 20f..32f)
        verify(p.poster(id,"LIBRARY"));verify(!p.hero(id,"LIBRARY"));verify(p.hero(id,"CINEMATIC"));verify(!p.poster(id,"CINEMATIC"));verify(p.poster(id,"THEME")==e.poster);verify(p.hero(id,"THEME")==!e.poster)
    }
    verify(p.cardLimit(true,true)<p.cardLimit(false,true));verify(p.cardLimit(true,false)<p.cardLimit(false,false));verify(TvDiscoveryPolicy.layout("THEME")==TvDiscoveryPolicy.Layout.THEME)
    val a=p.entry("source-a","id","  Title  ")!!;val b=p.entry("source-b","id","Title")!!;val c=p.entry("source-a","id2","Other")!!
    verify(a.title=="Title");verify(a.key!=b.key);verify(a.key!=c.key);verify(p.entry("","id","Title")==null);verify(p.entry("source","","Title")==null);verify(p.entry("source","id"," ")==null);verify(p.entry("a\n","id","Title")==null);verify(p.entry("a","i\n","Title")==null);verify(p.entry("a","i","t".repeat(500))!!.title.length==350)
    verify(p.add(listOf(a),a)==listOf(a));verify(p.add(listOf(a),b)==listOf(a,b));verify(p.add(listOf(a),b,1)==listOf(a));verify(p.move(listOf(a,b,c),a.key,1)==listOf(b,a,c));verify(p.move(listOf(a,b,c),c.key,-1)==listOf(a,c,b));verify(p.move(listOf(a,b),a.key,-1)==listOf(a,b));verify(p.move(listOf(a,b),c.key,1)==listOf(a,b));verify(p.move(listOf(a,b),a.key,2)==listOf(a,b));verify(p.recent(listOf(a,b,c),b)==listOf(b,a,c));verify(p.recent((0..40).map{p.entry("src","id$it","Title")!!},a).size==30)
    val plan=p.plan("p-1"," Blue Box "," 4 ",1000,"note",0)!!;val later=plan.copy(id="p-2",start=2000)
    verify(plan.series=="Blue Box");verify(plan.episode=="4");verify(p.plan("bad id","a","1",1,"",0)==null);verify(p.plan("ok","","1",1,"",0)==null);verify(p.plan("ok","a","",1,"",0)==null);verify(p.plan("ok","a","1",-1,"",0)==null);verify(p.plan("ok","a","1",4102444800001L,"",0)==null);verify(p.plan("ok","a","1",1,"x".repeat(400),0)!!.note.length==200)
    verify(p.plans(listOf(later,plan,plan),true,0)==listOf(plan,later));verify(p.plans(listOf(later,plan),true,1500)==listOf(later));verify(p.plans(listOf(later,plan),false,1500)==listOf(later,plan));verify(p.invitation(plan).contains("1970-01-01T00:00:01Z"));verify(p.invitation(plan).contains("authorized playback source"))
    verify(p.portableId("episode-123"));verify(!p.portableId("https://example.org/a"));verify(!p.portableId("token?a=b"));verify(!p.portableId("content:secret"));verify(!p.portableId("a".repeat(161)));verify(!p.portableId(""));verify(p.portableKey(Policy.key("source-a","title_2","1")));verify(p.portableKey(Policy.key("source-a","title_2","")));verify(!p.portableKey(Policy.key("source-a","https://example.org","1")));verify(!p.portableKey("malformed"));verify(OmegaPolicy.Settings.entries.size==5)
    println("$n OMEGA portable assertions passed")
}
