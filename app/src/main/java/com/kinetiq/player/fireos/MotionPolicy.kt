package com.kinetiq.player.fireos

/** Shared TV motion and artwork work budgets. No Android dependency. */
object MotionPolicy {
    data class Focus(val scale:Float,val millis:Long)
    fun enabled(profileAllows:Boolean,systemAllows:Boolean)=profileAllows&&systemAllows
    fun focus(focused:Boolean,art:Boolean,lift:Boolean,lowMemory:Boolean,enabled:Boolean):Focus {
        if(!enabled||lowMemory&&!art)return Focus(1f,0)
        return Focus(if(focused&&(art||lift))if(lowMemory)1.025f else 1.045f else 1f,
            if(lowMemory)95L else if(focused)145L else 115L)
    }
    fun heroDuration(lowMemory:Boolean,enabled:Boolean)=if(lowMemory||!enabled)0L else 190L
    fun pageDuration(lowMemory:Boolean,enabled:Boolean)=if(lowMemory||!enabled)0L else 150L
    fun navDuration(lowMemory:Boolean,enabled:Boolean)=if(lowMemory||!enabled)0L else 120L
    fun decodePixelBudget(lowMemory:Boolean)=if(lowMemory)900_000L else 2_000_000L
    fun cacheBytes(lowMemory:Boolean)=if(lowMemory)4*1024*1024 else 8*1024*1024
    fun retryDelay(attempt:Int):Long?=when(attempt){1->500L;2->1000L;3->2000L;else->null}
}

/** Owner-thread queue. Reserve capacity for interactive hero artwork, FIFO within each priority. */
internal class ArtworkWorkQueue<K>(private val capacity:Int=24,private val reserve:Int=4) {
    init { require(capacity>0&&reserve in 0..capacity) }
    private val entries=linkedMapOf<K,Boolean>()
    val size get()=entries.size
    fun offer(key:K,priority:Boolean):Boolean {
        if(entries.containsKey(key)){if(priority)entries[key]=true;return true}
        if(entries.size>=capacity||!priority&&entries.size>=capacity-reserve)return false
        entries[key]=priority;return true
    }
    fun promote(key:K){if(entries.containsKey(key))entries[key]=true}
    fun remove(key:K)=entries.remove(key)!=null
    fun poll():K? {
        val next=entries.entries.firstOrNull{it.value}?:entries.entries.firstOrNull()?:return null
        val key=next.key;entries.remove(key);return key
    }
    fun clear(){entries.clear()}
}
