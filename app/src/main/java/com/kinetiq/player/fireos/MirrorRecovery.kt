package com.kinetiq.player.fireos

/** TV adaptation of TITAN 01L's bounded same-identity recovery. No cross-provider guesses. */
class MirrorRecovery(private val maxAttempts:Int=3) {
    private val attempted=linkedSetOf<Int>()
    private var origin:Int?=null
    val original:Int? get()=origin
    fun reset(){attempted.clear();origin=null}
    fun next(current:Int,count:Int,eligible:(Int)->Boolean):Int? {
        if(current !in 0 until count||attempted.size>=maxAttempts.coerceIn(0,3))return null
        if(origin==null)origin=current
        val next=(0 until count).firstOrNull{it!=current&&it!=origin&&it !in attempted&&eligible(it)}?:return null
        attempted.add(next);return next
    }
    companion object {
        // Never retry authentication, permissions, DRM, cooldown, offline or unknown failures automatically.
        fun permitted(http:Int?,error:Int,blocked:Boolean,online:Boolean):Boolean {
            if(blocked||!online)return false
            if(http!=null)return http in setOf(404,408,410,500,502,504)
            return error in setOf(2001,2002,2003,2005,3001,3002,3003,3004,4001,4002,4003,4004,4005)
        }
    }
}

/** Swift TITAN 01L resolution evidence; deliberately not a trust or playback score. */
object ResolutionEvidence {
    fun percent(successes:Int,failures:Int):Int? {
        if(successes<0||failures<0)return null
        val total=successes.toDouble()+failures
        return if(total<3)null else kotlin.math.floor(successes/total*100+0.5).toInt()
    }
}
