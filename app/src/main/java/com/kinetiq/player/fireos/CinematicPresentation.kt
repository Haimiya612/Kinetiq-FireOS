package com.kinetiq.player.fireos

/** Layout and focus budgets independent of Android and module metadata. */
object CinematicPresentation {
    fun heroHeight(width:Int,screenHeight:Int,lowMemory:Boolean):Int {
        val widthBudget=(width.coerceAtLeast(240)*.46f).toInt()
        val heightBudget=(screenHeight.coerceAtLeast(360)*.55f).toInt()
        return minOf(widthBudget,heightBudget).coerceIn(190,if(lowMemory)280 else 365)
    }
    fun posterWidth(width:Int,lowMemory:Boolean):Int =
        (width.coerceAtLeast(240)/5).coerceIn(106,if(lowMemory)144 else 174)
    fun focusDelay(lowMemory:Boolean):Long=if(lowMemory)380L else 220L
}
