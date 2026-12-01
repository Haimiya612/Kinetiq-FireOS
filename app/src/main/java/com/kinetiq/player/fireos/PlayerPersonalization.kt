package com.kinetiq.player.fireos

/** Port of iOS QuickDeck policy; unsupported mobile-only actions are intentionally absent. */
object QuickDeckPolicy {
    enum class Action(val label:String) {
        playPause("Play / pause"), previousEpisode("Previous episode"), nextEpisode("Next episode"),
        seekBack5("Rewind 5s"), seekForward5("Forward 5s"), seekBack10("Rewind 10s"), seekForward10("Forward 10s"),
        seekBack15("Rewind 15s"), seekForward15("Forward 15s"), seekBack30("Rewind 30s"), seekForward30("Forward 30s"), seekBack60("Rewind 60s"), seekForward60("Forward 60s"), undoSeek("Undo last seek"),
        rateSlow("Speed 0.5x"), rateStudy("Speed 0.75x"), rateNormal("Speed 1x"), rateFine("Speed 1.25x"), rateFast("Speed 1.5x"), rateFaster("Speed 1.75x"), rateDouble("Speed 2x"),
        captionsOff("Turn subtitles off"), muteToggle("Mute / unmute"), aspectFit("Fit video"), aspectFill("Fill video"),
        autoplayToggle("Toggle autoplay"), retryServer("Retry current server"), bookmarkScene("Bookmark current scene"),
        pauseAfter1("Pause autoplay after one episode"), pauseAfter2("Pause autoplay after two episodes"), pauseAfter3("Pause autoplay after three episodes"), cancelBinge("Disable Binge Guard"),
        tracks("Audio and subtitles"), subStudio("SubStudio"), playbackInfo("Playback information"), seekPanel("Jump to position")
    }
    const val maximumPins=8
    val defaults=listOf(Action.playPause,Action.seekBack10,Action.seekForward10,Action.rateNormal,Action.bookmarkScene,Action.tracks)
    fun normalized(raw:List<String>):List<Action> = raw.mapNotNull{v->Action.entries.firstOrNull{it.name==v}}.distinct().take(maximumPins)
    fun add(pins:List<Action>,action:Action):List<Action> = if(action in pins||pins.size>=maximumPins)pins else pins+action
    fun move(pins:List<Action>,action:Action,direction:Int):List<Action>{
        val index=pins.indexOf(action);val next=index+direction
        if(direction !in listOf(-1,1)||index<0||next !in pins.indices)return pins
        return pins.toMutableList().apply{this[index]=this[next];this[next]=action}
    }
}
object PlayerPersonalization {
    val speeds=listOf(.5f,.75f,1f,1.25f,1.5f,1.75f,2f)
    val sizes=listOf(80,100,125,150,175)
    val opacities=listOf(25,50,75,100)
    val bottomInsets=listOf(8,12,16,20)
    val qualities=listOf(0,1080,720,480,360)
    enum class Ink(val label:String,val argb:Int){ WHITE("White",-1), YELLOW("Yellow",0xffffe66d.toInt()), CYAN("Cyan",0xff80deea.toInt()), MINT("Mint",0xffa7f3d0.toInt()) }
    enum class Edge(val label:String){ OUTLINE("Outline"), SHADOW("Shadow"), NONE("None") }
    fun speed(value:Float)=value.takeIf{it in speeds}?:1f
    fun quality(value:Int)=value.takeIf{it in qualities}?:1080
    fun qualityLabel(value:Int)=if(quality(value)==0)"Auto" else "Up to ${quality(value)}p"
    fun qualityHeight(value:Int)=quality(value).takeIf{it>0}?:Int.MAX_VALUE
    fun target(duration:Long,percent:Int):Long?=if(duration>0&&percent in 0..95)(duration.toDouble()*percent/100).toLong().coerceIn(0,duration-1) else null
    fun offset(position:Long,duration:Long,seconds:Int):Long?=if(duration>0&&position in 0..duration&&seconds in -60..60)(position+seconds*1000L).coerceIn(0,duration-1) else null
}
/** Stable, non-secret track metadata. Never use group indexes across media items. */
object TrackContinuity {
    data class Identity(val language:String,val label:String,val mime:String,val roles:Int,val channels:Int){
        fun identifiable()=language.isNotBlank()||label.isNotBlank()
    }
    fun match(wanted:Identity,candidates:List<Identity>):Int?{
        if(!wanted.identifiable())return null
        val matches=candidates.indices.filter{candidates[it]==wanted}
        return matches.singleOrNull()
    }
}
