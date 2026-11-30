package com.kinetiq.player.fireos
import org.junit.Test
import org.junit.Assert.*
class CatalogTest {
    private val source=Source("one","Test","https://example.org/catalog.json")
    @Test fun directAndEpisodes(){val data=Catalog.decode("""{"contractVersion":1,"contentType":"video","items":[{"id":"a","title":"Movie","streams":[{"url":"/a.m3u8","type":"hls","subtitles":[{"url":"/en.vtt","language":"en"}]}]},{"id":"b","title":"Series","kind":"series","episodes":[{"id":"1","streams":[{"url":"/1.mp4"}]},{"id":"2","streams":[{"url":"/2.mp4"}]}]}]}""",source);assertEquals(2,data.size);assertEquals("https://example.org/a.m3u8",data[0].episodes[0].streams[0].url);assertEquals("text/vtt",data[0].episodes[0].streams[0].subtitles[0].mime);assertEquals(2,data[1].episodes.size);assertNotEquals(data[1].episodeKey(data[1].episodes[0]),data[1].episodeKey(data[1].episodes[1]))}
    @Test fun rejectsUnsupported(){val data=Catalog.decode("""{"contractVersion":1,"contentType":"video","items":[{"id":"a","title":"HTTP","streams":[{"url":"http://example.org/a.mp4"}]},{"id":"b","title":"Embed","streams":[{"url":"https://example.org/iframe","type":"embed"}]},{"id":"c","title":"Manga","kind":"manga","url":"https://example.org/a.mp4"}]}""",source);assertTrue(data.isEmpty())}
    @Test(expected=IllegalArgumentException::class) fun rejectsLegacy(){Catalog.decode("""{"contractVersion":4,"contentType":"video","config":{"runtime":{"mode":"local"}}}""",source)}
}
