package com.kinetiq.player.fireos

import org.junit.Assert.*
import org.junit.Test

class MotionPolicyTest {
    @Test fun respectsBothMotionSettings() {
        assertFalse(MotionPolicy.enabled(true,false))
        assertFalse(MotionPolicy.enabled(false,true))
        assertEquals(0L,MotionPolicy.focus(true,true,true,false,false).millis)
        assertEquals(1f,MotionPolicy.focus(true,true,true,false,false).scale,0f)
    }
    @Test fun lowMemoryUsesSmallerBudgets() {
        assertTrue(MotionPolicy.cacheBytes(true)<MotionPolicy.cacheBytes(false))
        assertTrue(MotionPolicy.decodePixelBudget(true)<MotionPolicy.decodePixelBudget(false))
        assertEquals(0L,MotionPolicy.heroDuration(true,true))
        assertTrue(MotionPolicy.focus(true,true,true,true,true).scale<MotionPolicy.focus(true,true,true,false,true).scale)
    }
    @Test fun reservesCapacityAndPrioritizesHero() {
        val q=ArtworkWorkQueue<Int>(4,1)
        assertTrue(q.offer(1,false));assertTrue(q.offer(2,false));assertTrue(q.offer(3,false))
        assertFalse(q.offer(4,false));assertTrue(q.offer(4,true));assertEquals(4,q.poll()?:-1)
        q.promote(3);assertEquals(3,q.poll()?:-1);assertEquals(1,q.poll()?:-1);assertEquals(2,q.poll()?:-1);assertNull(q.poll())
    }
    @Test fun cancelledQueueEntryDoesNotConsumeCapacity() {
        val q=ArtworkWorkQueue<String>(3,1)
        assertTrue(q.offer("a",false));assertTrue(q.offer("b",false));assertTrue(q.remove("a"))
        assertTrue(q.offer("c",false));assertTrue(q.offer("b",true));assertEquals(2,q.size)
        assertEquals("b",q.poll());assertEquals("c",q.poll());assertNull(q.poll())
    }
}
