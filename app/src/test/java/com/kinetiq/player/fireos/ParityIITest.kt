package com.kinetiq.player.fireos
import org.junit.Assert.*
import org.junit.Test
class ParityIITest {
    @Test fun quickDeckRejectsUnknownDuplicatesAndOverflow(){val a=QuickDeckPolicy.Action.entries;assertEquals(listOf(a[0]),QuickDeckPolicy.normalized(listOf(a[0].name,"unknown",a[0].name)));assertEquals(8,QuickDeckPolicy.normalized(a.map{it.name}).size);assertEquals(a.take(8),QuickDeckPolicy.add(a.take(8),a[8]))}
    @Test fun quickDeckReordersWithinBounds(){val a=QuickDeckPolicy.Action.entries.take(3);assertEquals(listOf(a[1],a[0],a[2]),QuickDeckPolicy.move(a,a[0],1));assertEquals(a,QuickDeckPolicy.move(a,a[0],-1))}
    @Test fun qualityAndSpeedAreNormalized(){assertEquals(1f,PlayerPersonalization.speed(Float.NaN),0f);assertEquals(Int.MAX_VALUE,PlayerPersonalization.qualityHeight(0));assertEquals("Up to 720p",PlayerPersonalization.qualityLabel(720))}
    @Test fun seekCannotPassEndOrOperateWithoutDuration(){assertEquals(9999L,PlayerPersonalization.offset(9000,10000,10)?:-1L);assertEquals(0L,PlayerPersonalization.offset(1000,10000,-5)?:-1L);assertNull(PlayerPersonalization.target(0,50));assertNull(PlayerPersonalization.target(10000,100))}
    @Test fun trackRestoreRejectsAmbiguousAndDifferentRoles(){val t=TrackContinuity.Identity("en","English","text/vtt",0,-1);assertEquals(1,TrackContinuity.match(t,listOf(t.copy(language="de"),t))?:-1);assertNull(TrackContinuity.match(t,listOf(t,t)));assertNull(TrackContinuity.match(t,listOf(t.copy(roles=2))))}
}
