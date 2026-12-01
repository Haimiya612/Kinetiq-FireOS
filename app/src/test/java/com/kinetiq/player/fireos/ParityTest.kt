package com.kinetiq.player.fireos

import org.junit.Test
import org.junit.Assert.*
import org.json.JSONObject

class ParityTest {
    @Test fun spoilerParity(){assertTrue(SpoilerShield.hide(false,SpoilerShield.Depth.UNWATCHED,false));assertFalse(SpoilerShield.hide(true,SpoilerShield.Depth.UNWATCHED,false));assertTrue(SpoilerShield.hide(true,SpoilerShield.Depth.STRICT,false));assertFalse(SpoilerShield.hide(true,SpoilerShield.Depth.STRICT,true));assertFalse(TelevisionContinuity.episodeMatches("2","Secret","Secret",true))}
    @Test fun detailsDoNotRewriteIdentity(){val original=ModuleResultDecoder.Media("original","Fixture","opaque","","");val updated=ModuleResultDecoder.details(JSONObject("""{"id":"other","href":"different","plot":"A synopsis","poster":"/poster.jpg","year":2025}"""),"https://example.org/",original);assertEquals("original",updated.id);assertEquals("opaque",updated.href);assertEquals("A synopsis",updated.synopsis);assertEquals("https://example.org/poster.jpg",updated.artwork);assertEquals("2025",updated.year)}
    @Test fun discoveryPresentation(){val raw="""{"sections":[{"id":"featured","title":"Featured","style":"landscape","items":[{"id":"item","title":"Title","fast":true,"year":2024}]}]}""";val shelf=ModuleDiscovery.home(raw,"https://example.org/").single();assertEquals("landscape",shelf.style);assertEquals("FAST",shelf.cards.single().badge);assertEquals("2024",shelf.cards.single().year)}
    @Test fun sceneCutAndResume(){assertNull(ScenePolicy.map(50000,100000,120000));assertEquals(50500L,ScenePolicy.map(50000,100000,101000));assertEquals(1,TelevisionContinuity.resumeIndex(listOf("one","two"),"one",{it=="one"},{100L}))}
}
