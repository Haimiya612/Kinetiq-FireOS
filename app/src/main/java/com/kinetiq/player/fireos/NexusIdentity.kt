package com.kinetiq.player.fireos

/** Lossless decomposition of the existing source-scoped key. No fuzzy cross-source matching. */
object NexusIdentity {
    data class Media(val source:String,val title:String,val episode:String)
    fun parse(key:String):Media?=runCatching{
        var cursor=0
        fun next():String{val sep=key.indexOf(':',cursor);require(sep>cursor&&sep-cursor<=7);val n=key.substring(cursor,sep).toInt();require(n in 0..8192&&sep+1+n<=key.length);val value=key.substring(sep+1,sep+1+n);cursor=sep+1+n;return value}
        val media=Media(next(),next(),next());require(cursor==key.length&&media.source.isNotBlank()&&media.title.isNotBlank());media
    }.getOrNull()
}
