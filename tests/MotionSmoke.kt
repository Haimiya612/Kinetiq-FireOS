package com.kinetiq.player.fireos

fun main(){
    var n=0
    fun verify(value:Boolean){check(value){"Motion assertion ${n+1}"};n++}
    for(low in listOf(false,true))for(profile in listOf(false,true))for(system in listOf(false,true)){
        val enabled=MotionPolicy.enabled(profile,system)
        verify(enabled==(profile&&system))
        for(focused in listOf(false,true))for(art in listOf(false,true))for(lift in listOf(false,true)){
            val spec=MotionPolicy.focus(focused,art,lift,low,enabled)
            verify(spec.scale in 1f..1.045f)
            verify((spec.millis==0L)==(!enabled||low&&!art))
            verify((spec.scale>1f)==(enabled&&focused&&(art||lift)&&(!low||art)))
        }
        verify((MotionPolicy.heroDuration(low,enabled)>0)==(!low&&enabled))
        verify((MotionPolicy.pageDuration(low,enabled)>0)==(!low&&enabled))
        verify((MotionPolicy.navDuration(low,enabled)>0)==(!low&&enabled))
    }
    verify(MotionPolicy.cacheBytes(true)==4*1024*1024);verify(MotionPolicy.decodePixelBudget(true)==900_000L)
    verify((0..5).map{MotionPolicy.retryDelay(it)}==listOf(null,500L,1000L,2000L,null,null))
    for(capacity in 1..16)for(reserve in 0..capacity){
        val q=ArtworkWorkQueue<Int>(capacity,reserve)
        repeat(capacity-reserve){verify(q.offer(it,false))}
        verify(!q.offer(-1,false))
        repeat(reserve){verify(q.offer(capacity+it,true))}
        verify(!q.offer(-1,true));verify(q.size==capacity)
        repeat(reserve){verify(q.poll()==capacity+it)}
        repeat(capacity-reserve){verify(q.poll()==it)}
        verify(q.poll()==null)
    }
    val q=ArtworkWorkQueue<String>(4,1)
    verify(q.offer("poster-a",false));verify(q.offer("poster-b",false));verify(q.offer("poster-c",false));verify(!q.offer("poster-d",false))
    verify(q.remove("poster-b"));verify(!q.remove("poster-b"));verify(q.offer("hero",true));q.promote("poster-c")
    verify(q.poll()=="poster-c");verify(q.poll()=="hero");verify(q.poll()=="poster-a");verify(q.poll()==null)
    verify(q.offer("same",false));verify(q.offer("same",true));verify(q.size==1);q.clear();verify(q.size==0)
    val epoch=ArtworkPolicy.RequestEpoch();val old=epoch.next();epoch.invalidate();val new=epoch.next();verify(!epoch.current(old));verify(epoch.current(new))
    println("$n MOTION portable assertions passed")
}
