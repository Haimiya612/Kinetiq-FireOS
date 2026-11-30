package com.kinetiq.player.fireos

import org.junit.Test
import org.junit.Assert.*
import org.json.JSONObject
import org.json.JSONArray

class HorizonTest {
    private val base="https://example.org/catalogue/"
    @Test fun alternatingQualityPairs(){val items=ModuleMedia.streams(JSONArray("""["720p","https://cdn.example.net/v.m3u8","1080p","/file.mp4"]"""),base);assertEquals(listOf("720p","1080p"),items.map{it.label});assertEquals("application/x-mpegURL",items.first().mime)}
    @Test fun nestedTypedStreamsAndRootCaptions(){val items=ModuleMedia.streams(JSONObject("""{"streamType":"hls","subtitles":[{"file":"/sub.vtt","language":"en"}],"servers":{"Mirror A":{"streamURL":"https://cdn.example.net/tokenized"},"Mirror B":{"url":"/second","type":"mp4"}}}"""),base,mapOf("User-Agent" to "Fixture"));assertEquals(listOf("Mirror A","Mirror B"),items.map{it.label});assertEquals("application/x-mpegURL",items[0].mime);assertEquals("video/mp4",items[1].mime);for(item in items){assertEquals("Fixture",item.headers["user-agent"]);assertEquals("https://example.org/sub.vtt",item.subtitles.single().url)}}
    @Test fun objectMirrorsDeterministicButArrayPriorityPreserved(){
        val first=ModuleMedia.streams(JSONObject("""{"servers":{"Zulu":{"url":"/z.mp4"},"Alpha":{"url":"/a.m3u8"}}}"""),base)
        val reversed=ModuleMedia.streams(JSONObject("""{"servers":{"Alpha":{"url":"/a.m3u8"},"Zulu":{"url":"/z.mp4"}}}"""),base)
        assertEquals(listOf("Alpha","Zulu"),first.map{it.label});assertEquals(first,reversed)
        val fallback=ModuleMedia.streams(JSONObject("""{"Zulu":{"url":"/z.mp4"},"Alpha":{"url":"/a.m3u8"}}"""),base)
        assertEquals(first,fallback)
        val array=ModuleMedia.streams(JSONArray("""[{"label":"Zulu","url":"/z.mp4"},{"label":"Alpha","url":"/a.m3u8"}]"""),base)
        assertEquals(listOf("Zulu","Alpha"),array.map{it.label})
    }
    @Test fun unsafeAndOpaqueStreamsRejected(){val raw=JSONArray("""["opaque-id",{"url":"/embed/player","type":"hls"},{"url":"http://example.org/movie.mp4"},{"url":"https://127.0.0.1/a.mp4"},{"url":"/movie.mp4","drm":true},{"url":"/subtitle.vtt"}]""");assertTrue(ModuleMedia.streams(raw,base).isEmpty())}
    @Test fun sameUrlDifferentHeaderContext(){val a=ModuleMedia.streams(JSONArray("""[{"url":"/a.m3u8","headers":{"Referer":"https://example.org/one"}},{"url":"/a.m3u8","headers":{"referer":"https://example.org/two"}}]"""),base);assertEquals(2,a.size)}
    @Test fun opaqueTitleIdAcceptedWithoutGuessingMedia(){val a=ModuleResultDecoder.search("""[{"id":"abc","title":"Fixture"}]""",base,10);assertEquals("abc",a.single().href);assertTrue(ModuleMedia.streams("abc",base).isEmpty())}
    @Test fun liveReferenceSemantics(){val raw="""{"items":[{"id":"channel","title":"Fixture","href":"opaque-watch"}]}""";assertEquals("channel",ModuleDiscovery.channels(raw,base).single().reference);assertEquals("opaque-watch",ModuleDiscovery.channels(raw,base,true).single().reference)}
    @Test fun commonJsAndBrowserUtilities(){val s="""module.exports.searchResults=async function(){const u=new URL('/catalogue?q=old','https://example.org');u.searchParams.set('q','hello world');const h=new Headers({'X':'a'});h.append('X','b');const t=new TextDecoder().decode(new TextEncoder().encode('Grüße'));return {url:u.href,header:h.get('X'),text:t}};""";val a=JSONObject(RuntimeCore.execute(s,"searchResults",""));assertEquals("https://example.org/catalogue?q=hello+world",a.getString("url"));assertEquals("a, b",a.getString("header"));assertEquals("Grüße",a.getString("text"))}
    @Test fun noSecretInRuntimeDiagnostic(){val e=runCatching{RuntimeCore.execute("function searchResults(){throw Error('secret-url-token')}","searchResults","")}.exceptionOrNull()!!;assertFalse(RuntimeCore.diagnostic(e).contains("secret-url-token"))}
}
