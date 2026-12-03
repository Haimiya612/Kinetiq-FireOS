package com.kinetiq.player.fireos

import org.junit.Assert.*
import org.junit.Test

class ImmersionTest {
    @Test fun smallDisplaysUseScrollingHero() {
        assertFalse(ImmersionPolicy.stickyAllowed(539,720))
        assertFalse(ImmersionPolicy.stickyAllowed(720,399))
        assertTrue(ImmersionPolicy.stickyAllowed(540,400))
    }
    @Test fun fixedHeroLeavesSpaceForRail() {
        for (height in 400..1080 step 20) for (width in 540..1920 step 40) for (low in listOf(false,true)) {
            val hero=ImmersionPolicy.stickyHeight(height,low)
            val poster=ImmersionPolicy.posterWidth(width,height,low)
            assertTrue(hero+poster*3/2+81<=height)
            assertTrue(hero+ImmersionPolicy.landscapeWidth(width,low)*9/16+81<=height)
        }
    }
    @Test fun previewCannotLeakBetweenProfilesSourcesOrFilters() {
        val c=ImmersionPolicy.Context("p1","s1","old","FOR_YOU","","")
        val key=Policy.key("s1","id","")
        assertEquals(key,ImmersionPolicy.restoreKey(c,c,key,listOf(key)))
        for (other in listOf(c.copy(profile="p2"),c.copy(source="s2"),c.copy(digest="new"),c.copy(scope="SHOWS"),c.copy(genre="drama"),c.copy(category="news")))
            assertNull(ImmersionPolicy.restoreKey(c,other,key,listOf(key)))
        assertNull(ImmersionPolicy.restoreKey(c,c,key,emptyList()))
    }
    @Test fun sourceOwnedRanksAreNotInvented() {
        assertFalse(ImmersionPolicy.directVisible("NEW_HOT","anime"))
        assertFalse(ImmersionPolicy.directVisible("MOVIES","series"))
        assertTrue(ImmersionPolicy.directVisible("SHOWS","anime"))
        assertFalse(ImmersionPolicy.directVisible("FOR_YOU","manga"))
    }
    @Test fun detachedArtworkCannotRefillAReusedView() {
        val epoch=ArtworkPolicy.RequestEpoch()
        val first=epoch.next()
        assertTrue(epoch.current(first))
        epoch.invalidate()
        assertFalse(epoch.current(first))
        val second=epoch.next()
        assertFalse(epoch.current(first))
        assertTrue(epoch.current(second))
    }
    @Test fun repeatedTitlesGetDistinctShelfFocusKeys() {
        val title=Policy.key("provider","title","")
        assertNotEquals(Policy.key("Continue watching",title,""),Policy.key("My List",title,""))
        assertNotEquals(Policy.key("provider","title","a"),Policy.key("provider","title","b"))
    }
}
