package com.kinetiq.player.fireos

import org.junit.Assert.*
import org.junit.Test

class OmegaTest {
    @Test fun experiencesAndLayout(){
        assertEquals(14,OmegaPolicy.experiences.size)
        assertEquals(14,OmegaPolicy.experiences.values.distinct().size)
        for((id,e) in OmegaPolicy.experiences){
            assertTrue(OmegaPolicy.poster(id,"LIBRARY"))
            assertTrue(OmegaPolicy.hero(id,"CINEMATIC"))
            assertEquals(e.poster,OmegaPolicy.poster(id,"THEME"))
        }
        assertEquals(OmegaPolicy.experience("signature"),OmegaPolicy.experience("unknown"))
    }
    @Test fun queueRespectsSourceIdentity(){
        val a=OmegaPolicy.entry("a","id","Title")!!;val b=OmegaPolicy.entry("b","id","Title")!!
        assertNotEquals(a.key,b.key)
        assertEquals(listOf(a,b),OmegaPolicy.add(listOf(a),b))
        assertEquals(listOf(a),OmegaPolicy.add(listOf(a),a))
        assertEquals(listOf(b,a),OmegaPolicy.move(listOf(a,b),a.key,1))
    }
    @Test fun watchPlansBounded(){
        val p=OmegaPolicy.plan("p","Title","1",100,"x".repeat(300),0)!!
        assertEquals(200,p.note.length)
        assertTrue(OmegaPolicy.plans(listOf(p),true,101).isEmpty())
        assertNull(OmegaPolicy.plan("p","Title","1",-1,"",0))
    }
    @Test fun portableIdentitiesRejectUrls(){
        assertTrue(OmegaPolicy.portableKey(Policy.key("a","title","1")))
        assertFalse(OmegaPolicy.portableKey(Policy.key("a","https://example.org","1")))
        assertFalse(OmegaPolicy.portableId("token?a=b"))
        assertFalse(OmegaPolicy.portableId("content:secret"))
    }
}
