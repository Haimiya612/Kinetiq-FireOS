package com.kinetiq.player.fireos

import org.junit.Assert.*
import org.junit.Test

class InfinityTest {
    @Test fun rankOnlyChangesPresentation(){
        val a=OmegaPolicy.Entry("a","id","Blue Box");val b=OmegaPolicy.Entry("b","id","Blue Box");val other=OmegaPolicy.Entry("a","other","Toradora")
        assertEquals(listOf(a,b,other),InfinityPolicy.ranked("blue-box",listOf(other,a,b)){it.title})
        assertNotEquals(a.key,b.key)
        assertEquals(1.0,InfinityPolicy.titleScore("Kori",listOf("Kōri")),0.0)
    }
    @Test fun collectionsAndRecentAreBounded(){
        val entry=OmegaPolicy.Entry("source","id","Title")
        val c=InfinityPolicy.collection("id","  Weekend  ",listOf(entry,entry))!!
        assertEquals("Weekend",c.name);assertEquals(listOf(entry),c.entries)
        assertFalse(InfinityPolicy.uniqueName("weekend",listOf(c)))
        assertTrue(InfinityPolicy.uniqueName("weekend",listOf(c),"id"))
        assertEquals(listOf("ABC","old"),InfinityPolicy.recent(listOf("abc","old")," ABC "))
        assertEquals(20,InfinityPolicy.recent((1..30).map{it.toString()},"new").size)
    }
    @Test fun libraryFiltersAndProgress(){
        val a=InfinityPolicy.LibraryItem(OmegaPolicy.Entry("a","1","Blue Box"),updated=4)
        val b=InfinityPolicy.LibraryItem(OmegaPolicy.Entry("b","1","Blue Box"),updated=8)
        assertEquals(listOf(b,a),InfinityPolicy.filter(listOf(a,b),"blue",null,InfinityPolicy.LibrarySort.RECENT))
        assertEquals(listOf(a),InfinityPolicy.filter(listOf(a,b),"blue","a",InfinityPolicy.LibrarySort.SAVED))
        assertEquals(29,InfinityPolicy.percent(29,100));assertNull(InfinityPolicy.percent(5,0))
    }
    @Test fun supportedLanguageAndMetadataBounds(){
        assertEquals("dub",InfinityPolicy.preferredLanguage(InfinityPolicy.Language.DUB,true,true))
        assertNull(InfinityPolicy.preferredLanguage(InfinityPolicy.Language.DUB,true,false))
        assertEquals(13,InfinityPolicy.DiscoveryFilter(maximum=12).exclusiveMaximum)
        assertNull(InfinityPolicy.DiscoveryFilter().exclusiveMaximum)
        assertTrue(runCatching{InfinityPolicy.DiscoveryFilter(maximum=151)}.isFailure)
    }
    @Test fun urlKeyboardIsReachable(){
        for(page in 0..2)assertEquals(40,TvInputPolicy.keys(page,false).size)
        for(c in listOf(":","/","?","=","&","%","-","_","@","+"))assertTrue(c in TvInputPolicy.keys(2,false))
    }
}
