package com.kinetiq.player.fireos

/** Direct port of KinetiqSpoilerShieldPolicy; reveal state belongs to one title visit. */
object SpoilerShield {
    enum class Depth(val label:String){ OFF("Off"), UNWATCHED("Unwatched"), STRICT("Strict") }
    fun hide(watched:Boolean,depth:Depth,revealed:Boolean)=!revealed&&(depth==Depth.STRICT||depth==Depth.UNWATCHED&&!watched)
    fun protectExtras(depth:Depth,revealed:Boolean)=depth==Depth.STRICT&&!revealed
}

/** A TV-specific presentation policy. No synthetic episode identity, no guessing across providers. */
object TelevisionContinuity {
    fun resumeIndex(ids:List<String>,last:String?,completed:(String)->Boolean,position:(String)->Long):Int {
        val index=ids.indexOf(last)
        if(index>=0&&!completed(ids[index])&&position(ids[index])>0)return index
        if(index>=0&&completed(ids[index])&&index+1<ids.size&&!completed(ids[index+1]))return index+1
        return ids.indexOfFirst{!completed(it)&&position(it)>0}.takeIf{it>=0}?:ids.indexOfFirst{!completed(it)}.coerceAtLeast(0)
    }
    fun progressPercent(position:Long,duration:Long):Int=if(duration<=0)0 else (position.coerceIn(0,duration).toDouble()/duration*100).toInt()
    fun matchesCategory(category:String,kind:String):Boolean {
        val c=category.lowercase(java.util.Locale.ROOT)
        return when(kind){"Anime"->c.contains("anime");"Movies","Series"->!c.contains("anime")&&!c.contains("live")&&(c.contains("movie")||c.contains("film")||c.contains("tv")||c.contains("series")||c.contains("drama"));else->!c.contains("live")}
    }
    fun episodeMatches(number:String,title:String,query:String,hidden:Boolean):Boolean = query.isBlank()||number.contains(query,true)||(!hidden&&title.contains(query,true))
}

/** Scene Passport adaptation: same episode and language only; refuse different cuts. */
object ScenePolicy {
    fun valid(position:Long,duration:Long)=duration>5000&&position in 0..duration
    fun compatible(original:Long,current:Long)=original>5000&&current>5000&&kotlin.math.abs(original.toDouble()-current.toDouble())/maxOf(original,current)<=0.02
    fun map(position:Long,original:Long,current:Long):Long?=if(valid(position,original)&&compatible(original,current))(position.toDouble()*current/original).toLong().coerceIn(0,current-1000) else null
}
