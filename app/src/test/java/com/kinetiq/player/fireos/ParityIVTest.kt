package com.kinetiq.player.fireos

import org.junit.Test
import org.junit.Assert.*

class ParityIVTest {
    private val base="https://example.org/"
    @Test fun remoteKeysAndUnicode(){assertEquals(40,TvInputPolicy.keys(false,false).size);assertTrue("Ä" in TvInputPolicy.keys(true,true));assertEquals("a",TvInputPolicy.delete("a😀"));assertEquals("ab",TvInputPolicy.limit("ab😀",3));assertEquals(1,TvInputPolicy.column(9,10,2))}
    @Test fun missingShelfIdDoesNotLoseTitleOrInventFeed(){val shelf=ModuleDiscovery.home("""{"data":{"shelves":[{"title":"Newest","cards":[{"anime_id":"fixture","title":"Example"}]}]}}""",base).single();assertEquals("display:section:0",shelf.id);assertNull(shelf.feedId);assertEquals("fixture",shelf.cards.single().id);assertEquals("fixture",shelf.cards.single().href)}
    @Test fun flatDiscoveryAndWrappedFeed(){val flat=ModuleDiscovery.home("""[{"title":"Example","href":"/title"}]""",base).single();assertEquals("/title",flat.cards.single().href);assertNull(flat.feedId);val feed=ModuleDiscovery.feed("""{"data":{"results":[{"id":"x","title":"X"}],"page":2,"hasMore":true}}""",base,2);assertTrue(feed.more);assertEquals(2,feed.page)}
    @Test fun invalidShapesStayEmpty(){assertTrue(ModuleDiscovery.home("""{"metadata":{"title":"Fake","id":"fake"}}""",base).isEmpty());assertTrue(ModuleDiscovery.home("""{"sections":[{"title":"Empty","items":[{"title":"No reference"}]}]}""",base).isEmpty())}
    @Test fun recoveryBudgetSkipsOriginAndCooldown(){val r=MirrorRecovery();assertEquals(2,r.next(1,5){it!=0});assertEquals(0,r.next(2,5){true});assertEquals(3,r.next(0,5){true});assertNull(r.next(3,5){true});assertEquals(1,r.original);r.reset();assertEquals(1,r.next(0,2){true})}
    @Test fun recoveryNeverCrossesAccessGates(){for(code in listOf(401,403,429,503,451))assertFalse(MirrorRecovery.permitted(code,2004,false,true));assertFalse(MirrorRecovery.permitted(null,6001,false,true));assertFalse(MirrorRecovery.permitted(null,2001,false,false));assertTrue(MirrorRecovery.permitted(404,2004,false,true))}
}
