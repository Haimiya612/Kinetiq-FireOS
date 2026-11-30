package com.kinetiq.player.fireos
import org.junit.Test
import org.junit.Assert.*
class ModuleResultDecoderTest {
    @Test fun nestedGraphqlResults(){val r=ModuleResultDecoder.search("""{"payload":{"data":{"edges":[{"node":{"anime_id":"a","animeTitle":"A","detail_url":"/a","poster_url":"/a.jpg"}},{"node":{"title":"Incomplete"}}]}}}""","https://example.org",10);assertEquals(1,r.size);assertEquals("a",r[0].id);assertEquals("https://example.org/a.jpg",r[0].artwork)}
    @Test fun episodeIdentity(){val r=ModuleResultDecoder.episodes("""{"episode_list":[{"episode_id":"opaque-1","episode_title":"Episode 1","dubAvailable":true},{"episode_id":"opaque-1","number":1},{"episode_id":"opaque-2","episode_number":"2.5","thumbnail":"http://example.org/unsafe.jpg"}]}""","https://example.org");assertEquals(2,r.size);assertEquals("opaque-1",r[0].href);assertTrue(r[0].dub);assertEquals("2.5",r[1].number);assertEquals("",r[1].artwork)}
}
