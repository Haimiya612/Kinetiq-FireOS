package com.kinetiq.player.fireos

fun main(){
    var count=0
    fun verify(value:Boolean){check(value){"assertion ${count+1}"};count++}
    for(symbols in listOf(false,true))for(upper in listOf(false,true)){
        val keys=TvInputPolicy.keys(symbols,upper);verify(keys.size==40);verify(keys.none{it.isEmpty()})
    }
    verify("ä" in TvInputPolicy.keys(true,false));verify("Ä" in TvInputPolicy.keys(true,true));verify("a" in TvInputPolicy.keys(false,false));verify("A" in TvInputPolicy.keys(false,true));verify("0" in TvInputPolicy.keys(false,false));verify(TvInputPolicy.limit("ab\nc",8)=="abc");verify(TvInputPolicy.append("abc","d",3)=="abc");verify(TvInputPolicy.limit("ab😀",3)=="ab");verify(TvInputPolicy.delete("a😀")=="a");verify(TvInputPolicy.delete("")=="");verify(TvInputPolicy.limit("abc",-1)=="")
    for(from in listOf(2,5,10))for(to in listOf(2,5,10))for(c in 0 until from)verify(TvInputPolicy.column(c,from,to) in 0 until to)
    val r=MirrorRecovery();verify(r.next(1,6){it!=0}==2);verify(r.original==1);verify(r.next(2,6){true}==0);verify(r.next(0,6){true}==3);verify(r.next(3,6){true}==null);r.reset();verify(r.original==null);verify(r.next(0,2){true}==1);verify(r.next(1,2){true}==null);verify(MirrorRecovery(0).next(0,3){true}==null);verify(r.next(6,2){true}==null)
    for(http in listOf(401,403,429,503,451))verify(!MirrorRecovery.permitted(http,2004,false,true))
    for(http in listOf(404,408,410,500,502,504))verify(MirrorRecovery.permitted(http,2004,false,true))
    verify(!MirrorRecovery.permitted(null,2001,false,false));verify(!MirrorRecovery.permitted(null,2001,true,true));verify(!MirrorRecovery.permitted(null,6001,false,true));verify(MirrorRecovery.permitted(null,4004,false,true));verify(!MirrorRecovery.permitted(null,2006,false,true))
    verify(ResolutionEvidence.percent(1,1)==null);verify(ResolutionEvidence.percent(2,1)==67);verify(ResolutionEvidence.percent(0,3)==0);verify(ResolutionEvidence.percent(3,0)==100);verify(ResolutionEvidence.percent(-1,4)==null)
    SourceLab.clear();SourceLab.recordResolution("fixture",true);SourceLab.recordResolution("fixture",false);verify(SourceLab.resolutionSummary("fixture")==null);SourceLab.recordResolution("fixture",true);verify(SourceLab.resolutionSummary("fixture")?.contains("67% (2/3)")==true);SourceLab.clear();verify(SourceLab.resolutionSummary("fixture")==null)
    println("$count PARITY IV portable assertions passed")
}
