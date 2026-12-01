package com.kinetiq.player.fireos
fun main(){
    val p=InfinityPolicy;var n=0
    fun verify(value:Boolean){check(value){"Infinity assertion ${n+1}"};n++}
    verify(p.normalized("  Épisode —  1 ")=="episode 1");verify(p.similarity("Blue Box","blue-box")==1.0);verify(p.similarity("Clannad","Clannnad") in .8..1.0);verify(p.similarity("AB","AC")==0.0);verify(p.similarity("A","a")==1.0);verify(p.similarity("","abc")==0.0);verify(p.similarity("Blue Box","blue box second season")==0.0);verify(p.titleScore("blue box",listOf("Ao no Hako","Blue Box"))==1.0);verify(p.titleScore("blue box",emptyList())==0.0)
    val names=listOf("Toradora","Blue Box season two","Blue Box","Blue-Box");verify(p.ranked("blue box",names){it}.take(2)==listOf("Blue Box","Blue-Box"))
    verify(p.recent(listOf("ABC","Other")," abc ")==listOf("abc","Other"));verify(p.recent(listOf("old")," ")==listOf("old"));verify(p.recent((1..25).map{it.toString()},"new").size==20);verify(p.query(" a\nb ")=="ab");verify(p.query("a".repeat(300)).length==200)
    val a=OmegaPolicy.Entry("s1","id","Blue Box");val b=OmegaPolicy.Entry("s2","id","Blue Box");val c=OmegaPolicy.Entry("s1","c","A Title")
    verify(a.key!=b.key);verify(p.collection("id","  Romance  ",listOf(a,a,b))?.entries==listOf(a,b));verify(p.collection("id","  Romance  ",emptyList())?.name=="Romance");verify(p.collection("bad id","name",emptyList())==null);verify(p.collection("id"," ",emptyList())==null);verify(p.collection("id","n",(0..150).map{OmegaPolicy.Entry("s","$it","a")})?.entries?.size==100)
    val collection=p.collection("id","Romance",listOf(a))!!;verify(!p.uniqueName(" romance ",listOf(collection)));verify(p.uniqueName("Romance",listOf(collection),"id"));verify(p.uniqueName("Action",listOf(collection)));verify(!p.uniqueName("",listOf(collection)))
    val aa=InfinityPolicy.LibraryItem(a,updated=20);val bb=InfinityPolicy.LibraryItem(b,updated=10);val cc=InfinityPolicy.LibraryItem(c,updated=30);val items=listOf(aa,bb,cc,aa)
    verify(p.filter(items,"",null,InfinityPolicy.LibrarySort.SAVED)==listOf(aa,bb,cc));verify(p.filter(items,"blue",null,InfinityPolicy.LibrarySort.TITLE)==listOf(aa,bb));verify(p.filter(items,"", "s1",InfinityPolicy.LibrarySort.RECENT)==listOf(cc,aa));verify(p.filter(items,"",null,InfinityPolicy.LibrarySort.TITLE)==listOf(cc,aa,bb));verify(p.filter(items,"",null,InfinityPolicy.LibrarySort.SOURCE)==listOf(cc,aa,bb));verify(p.filter(items,"missing",null,InfinityPolicy.LibrarySort.SAVED).isEmpty())
    for(pos in 0L..100L)verify(p.percent(pos,100)==pos.toInt());verify(p.percent(101,100)==null);verify(p.percent(-1,100)==null);verify(p.percent(0,0)==null)
    verify(InfinityPolicy.DiscoveryFilter().exclusiveMaximum==null);verify(InfinityPolicy.DiscoveryFilter(maximum=12).exclusiveMaximum==13);verify(InfinityPolicy.DiscoveryFilter(maximum=150).exclusiveMaximum==151);verify(runCatching{InfinityPolicy.DiscoveryFilter(maximum=0)}.isFailure);verify(runCatching{InfinityPolicy.DiscoveryFilter(maximum=151)}.isFailure);verify(InfinityPolicy.DiscoverySort.entries.map{it.api}.distinct().size==4)
    for(sub in listOf(false,true))for(dub in listOf(false,true)){verify(p.preferredLanguage(InfinityPolicy.Language.ASK,sub,dub)==null);verify(p.preferredLanguage(InfinityPolicy.Language.SUB,sub,dub)==if(sub)"sub" else null);verify(p.preferredLanguage(InfinityPolicy.Language.DUB,sub,dub)==if(dub)"dub" else null)}
    for(page in 0..2)for(upper in listOf(false,true)){verify(TvInputPolicy.keys(page,upper).size==40);verify(TvInputPolicy.keys(page,upper).none{it.isBlank()&&it!=" "})}
    for(c in listOf(":","/","?","=","&","%","_","-","@","+"))verify(c in TvInputPolicy.keys(2,false))
    println("$n INFINITY portable assertions passed")
}
