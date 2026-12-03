package com.kinetiq.player.fireos
fun main(){
    val p=ExperiencePresentation;var assertions=0
    fun verify(v:Boolean){check(v){"EXPERIENCE assertion ${assertions+1}"};assertions++}
    val ids=OmegaPolicy.experiences.keys
    verify(ids.size==14);verify(ids.all(p::supported));verify(!p.supported("unknown"));verify(p.spec("unknown")==p.spec("signature"));verify(ids.map{p.spec(it)}.distinct().size==14)
    for(id in ids){
        val s=p.spec(id);verify(s.radius in 0..24);verify(s.inset in 16..32);verify(s.ambient in 0f..0.2f);verify(s.compactTitle<s.heroTitle)
        for(width in listOf(200,320,480,540,720,960,1280,1920,2400)){
            verify(p.infoWidth(id,width) in 1..width)
            for(low in listOf(false,true))for(sticky in listOf(false,true))for(wide in listOf(false,true)){
                val base=if(wide)ImmersionPolicy.landscapeWidth(width,low)else if(sticky)ImmersionPolicy.posterWidth(width,480,low)else CinematicPresentation.posterWidth(width,low)
                verify(p.railWidth(id,base,width,low,sticky,false,wide)==base)
                val result=p.railWidth(id,base,width,low,sticky,true,wide)
                verify(result in 1..width);verify(result<=if(wide)if(low)184 else 260 else if(low)144 else 200)
                if(sticky)verify(result<=base)
                val grid=TvDiscoveryPolicy.grid(width,wide);val cols=p.wallColumns(id,width,grid.columns,wide)
                verify(cols in 1..if(wide)6 else 10);verify(cols*92<=width)
            }
        }
    }
    for(width in 200..2400 step 10){val c=p.galleryColumns(width);verify(c in 1..5);verify((width-c*12)/c>=100)}
    for(count in 1..10)for(index in -4..14){verify(p.nearestColumn(index,count) in 0 until count);verify(p.nearestColumn(index,count)==index.coerceIn(0,count-1))}
    println("$assertions EXPERIENCE portable assertions passed")
}
