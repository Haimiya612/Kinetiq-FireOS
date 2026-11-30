package com.kinetiq.player.fireos
import org.junit.Test
import org.junit.Assert.*
import java.net.InetAddress
import org.json.JSONObject
class AscensionIITest {
    @Test fun brokeredPromise(){val result=RuntimeCore.executeNetwork("function searchResults(q){return fetch(q).then(function(r){return r.json();});}","searchResults","[\"/query\"]"){url,_,method,_,_->assertEquals("/query",url);assertEquals("GET",method);"""{"ok":true,"status":200,"body":"{\"title\":\"Fixture\"}"}"""};assertTrue(result.contains("Fixture"))}
    @Test fun args(){assertEquals("[\"ep\",\"dub\"]",RuntimeCore.executeNetwork("function extractStreamUrl(x,y){return [x,y];}","extractStreamUrl","[\"ep\",\"dub\"]"){_,_,_,_,_->error("Unexpected request")})}
    @Test fun origin(){assertNotNull(ModuleMedia.sameOrigin("https://example.org/a","/file.mp4"));assertNull(ModuleMedia.sameOrigin("https://example.org/a","https://other.example/file.mp4"));assertNull(ModuleMedia.sameOrigin("https://example.org/a","http://example.org/file.mp4"));assertNull(ModuleMedia.sameOrigin("https://example.org/a","https://example.org:8080/file.mp4"))}
    @Test fun streams(){assertEquals(1,ModuleMedia.streams(JSONObject("""{"streams":[{"url":"/a.m3u8"},{"url":"https://other.example/video.mp4"},{"url":"/page","type":"embed"}]}"""),"https://example.org").size);assertTrue(ModuleMedia.streams(JSONObject("""{"url":"/a.mp4","headers":{"Authorization":"secret"}}"""),"https://example.org").isEmpty())}
    @Test fun noPrivateAddress(){for(ip in listOf("127.0.0.1","10.0.0.1","192.168.1.1","100.64.0.1","169.254.169.254","172.16.0.1","::1"))assertFalse(ip,ModuleBridge.publicAddress(InetAddress.getByName(ip)));assertTrue(ModuleBridge.publicAddress(InetAddress.getByName("1.1.1.1")))}
    @Test fun metadataExact(){assertTrue(MetadataPolicy.exact("Anime 2nd Season","Anime Season 2"));assertFalse(MetadataPolicy.exact("Anime","Anime Season 2"));assertNull(MetadataPolicy.episodeIndex("S2E1"))}
}
