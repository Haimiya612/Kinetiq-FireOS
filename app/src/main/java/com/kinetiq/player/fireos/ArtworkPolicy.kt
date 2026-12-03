package com.kinetiq.player.fireos

/** Geometry uses source pixels, not the file's compression or an invented resolution. */
object ArtworkPolicy {
    /** Owner-thread generation guard: old requests cannot refill a released/detached view. */
    class RequestEpoch {
        private var value=0L
        fun next():Long=++value
        fun invalidate(){value++}
        fun current(token:Long)=value==token
    }

    fun sample(width:Int,height:Int,targetWidth:Int,targetHeight:Int):Int {
        if(minOf(width,height,targetWidth,targetHeight)<=0)return 1
        var n=1
        while(width/(n*2)>=targetWidth&&height/(n*2)>=targetHeight&&n<64)n*=2
        return n
    }
    fun adequate(width:Int,height:Int,targetWidth:Int,targetHeight:Int):Boolean =
        width>=targetWidth&&height>=targetHeight
    fun score(width:Int,height:Int,targetWidth:Int,targetHeight:Int):Double =
        minOf(width.toDouble()/targetWidth.coerceAtLeast(1),height.toDouble()/targetHeight.coerceAtLeast(1))
}
