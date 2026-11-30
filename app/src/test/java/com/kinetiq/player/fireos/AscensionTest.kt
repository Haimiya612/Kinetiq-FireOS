package com.kinetiq.player.fireos
import org.junit.Test
import org.junit.Assert.*
class AscensionTest {
 @Test fun promiseHandler(){assertTrue(RuntimeCore.execute("function searchResults(q){return Promise.resolve([{title:q}]);}","searchResults","Kinetiq").contains("Kinetiq"))}
 @Test fun noHostAccess(){assertEquals("\"undefined\"",RuntimeCore.execute("function searchResults(q){return typeof Packages;}","searchResults",""))}
 @Test fun boundedLoop(){assertTrue(runCatching{RuntimeCore.execute("function searchResults(q){while(true){}}","searchResults","")}.isFailure)}
 @Test fun sourceIdentity(){assertEquals(NexusIdentity.Media("s:1","title","ep"),NexusIdentity.parse(Policy.key("s:1","title","ep")));assertNull(NexusIdentity.parse("99:x"))}
}
