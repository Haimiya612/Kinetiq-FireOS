package com.kinetiq.player.fireos

/** Geometry and selection rules for a fixed preview above independently scrolling TV shelves. */
object ImmersionPolicy {
    data class Context(val profile:String,val source:String,val digest:String,val scope:String,val genre:String,val category:String)
    fun stickyAllowed(width:Int,height:Int)=width>=540&&height>=400
    fun stickyHeight(height:Int,lowMemory:Boolean):Int = (height.coerceAtLeast(400)*.37f).toInt().coerceIn(148,if(lowMemory)210 else 270)
    fun navWidth(expanded:Boolean)=if(expanded)170 else 52
    fun posterWidth(width:Int,height:Int,lowMemory:Boolean):Int {
        val railBudget=(height.coerceAtLeast(400)-stickyHeight(height,lowMemory)-85)*2/3
        return minOf(width.coerceAtLeast(540)/6,railBudget).coerceIn(96,if(lowMemory)132 else 160)
    }
    fun landscapeWidth(width:Int,lowMemory:Boolean)=(width.coerceAtLeast(540)/4).coerceIn(140,if(lowMemory)184 else 220)
    fun restoreKey(previous:Context?,current:Context,key:String?,visible:Collection<String>):String? = key?.takeIf{previous==current&&it in visible}
    fun directVisible(scope:String,kind:String)=when(scope){
        "FOR_YOU","EXPLORE"->kind in setOf("movie","series","anime","live")
        "MOVIES"->kind=="movie"
        "SHOWS"->kind in setOf("series","anime")
        else->false
    }
}
