package com.kinetiq.player.fireos
import org.junit.Assert.*
import org.junit.Test
import org.json.JSONArray
import org.json.JSONObject
class ParityIIITest {
    @Test fun gridFitsTvWidths(){for(w in listOf(320,480,640,720,960,1280,1920,2400))for(wide in listOf(false,true)){val g=TvDiscoveryPolicy.grid(w,wide);assertTrue(g.columns*(g.width+12)<=w);assertEquals(if(wide)g.width*9/16 else g.width*3/2,g.height)}}
    @Test fun calendarMatchNeverLinksDifferentSeasons(){assertTrue(TvDiscoveryPolicy.favoriteMatch(listOf("Blue Box"),setOf("bluebox")));assertFalse(TvDiscoveryPolicy.favoriteMatch(listOf("Blue Box Season 2"),setOf("bluebox")));assertFalse(TvDiscoveryPolicy.future(1,200,100,200));assertNull(TvDiscoveryPolicy.nextPage(7,true))}
    @Test fun trailerAcceptsOnlyYoutubeIdentifier(){assertEquals("https://www.youtube.com/watch?v=AbCdEf_12-3",TvDiscoveryPolicy.youtube("AbCdEf_12-3"));assertNull(TvDiscoveryPolicy.youtube("https://example.org"))}
    @Test fun backdropIsOptionalAndDoesNotChangeSourceIdentity(){val data=JSONArray().put(JSONObject().put("title","Fixture").put("id","a").put("href","/title/a").put("poster","/p.jpg").put("backdrop","/b.jpg"));val m=ModuleResultDecoder.search(data,"https://example.org",10).single();assertEquals("a",m.id);assertEquals("/title/a",m.href);assertEquals("https://example.org/p.jpg",m.artwork);assertEquals("https://example.org/b.jpg",m.backdrop);val changed=ModuleResultDecoder.details(JSONObject().put("backdrop","file:///bad"),"https://example.org",m);assertEquals(m,changed)}
}
