package com.kinetiq.player.fireos
import org.junit.Assert.*
import org.junit.Test
class CinematicPresentationTest {
    @Test fun lowMemoryBudgets() {
        assertTrue(CinematicPresentation.heroHeight(1920,1080,true)<=280)
        assertTrue(CinematicPresentation.posterWidth(1920,true)<=144)
        assertTrue(CinematicPresentation.focusDelay(true)>CinematicPresentation.focusDelay(false))
    }
    @Test fun smallScreenAndLargeScreen() {
        assertEquals(190,CinematicPresentation.heroHeight(240,360,false))
        assertEquals(365,CinematicPresentation.heroHeight(1920,1080,false))
        assertEquals(106,CinematicPresentation.posterWidth(240,false))
        assertEquals(174,CinematicPresentation.posterWidth(1920,false))
        assertTrue(CinematicPresentation.heroHeight(800,540,false)<=297)
    }
}
