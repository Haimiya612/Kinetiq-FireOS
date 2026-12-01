package com.kinetiq.player.fireos

import org.junit.Test
import org.junit.Assert.*
import org.json.JSONArray

class HorizonIITest {
    @Test fun highResolutionExplicitVariant(){
        val raw=JSONArray("""[{"id":"a","title":"Fixture","thumbnail":"/low.jpg","coverImage":{"large":"/medium.jpg","extraLarge":"/high.jpg"}}]""")
        assertEquals("https://example.org/high.jpg",ModuleResultDecoder.search(raw,"https://example.org/",10).single().artwork)
    }
    @Test fun invalidHighVariantFallsBack(){
        val raw=JSONArray("""[{"id":"a","title":"Fixture","coverImage":{"extraLarge":"http://example.org/unsafe.jpg","large":"/good.jpg"}}]""")
        assertEquals("https://example.org/good.jpg",ModuleResultDecoder.search(raw,"https://example.org/",10).single().artwork)
    }
    @Test fun artworkSamplingDoesNotUndershootNarrowAxis(){assertEquals(1,ArtworkPolicy.sample(240,1500,200,300));assertEquals(4,ArtworkPolicy.sample(1200,1800,300,450));assertFalse(ArtworkPolicy.adequate(100,300,200,300));assertTrue(ArtworkPolicy.score(400,600,200,300)>ArtworkPolicy.score(100,300,200,300))}
    @Test fun sourceLabDoesNotEchoPrivateDetails(){
        assertEquals("Provider denied access (HTTP 403)",SourceLab.failure("https://example.org/private?token=SECRET HTTP 403",""));assertFalse(SourceLab.failure("secret-text","").contains("secret-text"));assertEquals("Playback failed • Media3 error 2004",SourceLab.playback(null,2004))
    }
    @Test fun sourceLabRecordsStagesSeparately(){SourceLab.clear();SourceLab.record("fixture","searchResults","3 decoded titles");SourceLab.record("fixture","Media3","Playing");assertEquals(2,SourceLab.snapshot().getValue("fixture").size);SourceLab.clear();assertTrue(SourceLab.snapshot().isEmpty())}
}
