package com.kinetiq.player.fireos

import org.junit.Test
import org.junit.Assert.*
import org.json.JSONObject

class QuantumTest {
    @Test fun modernAsync(){
        val raw=RuntimeCore.executeNetwork("""async function searchResults(q){const r=await fetch('/q',{method:'POST',body:'{}'});return {title:(await r.json())?.title??q, type:r.headers.get('Content-Type'), b64:btoa(atob('SGVsbG8='))};}""","searchResults","[\"Kinetiq\"]"){url,_,method,body,_->assertEquals("/q",url);assertEquals("POST",method);assertEquals("{}",body);"""{"ok":true,"status":200,"body":"{\"title\":\"Fixture\"}","headers":{"content-type":"application/json"}}"""}
        val result=JSONObject(raw);assertEquals("Fixture",result.getString("title"));assertEquals("application/json",result.getString("type"));assertEquals("SGVsbG8=",result.getString("b64"))
    }
    @Test fun concurrentPromises(){val raw=RuntimeCore.executeNetwork("""async function searchResults(q){const a=await Promise.all([fetch('/a'),fetch('/b')]);return Promise.all(a.map(r=>r.text()));}""","searchResults","[]"){url,_,_,_,_->JSONObject().put("ok",true).put("status",200).put("body",url).toString()};assertEquals("[\"/a\",\"/b\"]",raw)}
    @Test fun timer(){assertEquals("\"ok\"",RuntimeCore.execute("async function searchResults(){return new Promise(r=>setTimeout(()=>r('ok'),5));}","searchResults",""))}
    @Test fun safeCdn(){assertNotNull(ModuleBridge.publicUrl("https://example.org","https://cdn.example.net/stream.m3u8"));for(s in listOf("http://example.org/x","https://127.0.0.1/x","https://[::1]/x","https://router.local/x","https://example.org:8080/x","https://x@example.org/x"))assertNull(s,ModuleBridge.publicUrl("https://example.org",s))}
    @Test fun scopedHeaders(){val a=ModuleMedia.streams(JSONObject("""{"headers":{"Referer":"https://example.org/"},"streams":[{"url":"https://cdn.example.net/s.m3u8"}]}"""),"https://example.org");assertEquals(1,a.size);assertEquals("https://example.org/",a[0].headers["referer"]);assertTrue(ModuleMedia.streams(JSONObject("""{"headers":{"Authorization":"secret"},"streams":[{"url":"/a.mp4"}]}"""),"https://example.org").isEmpty())}
    @Test fun sourceOwnedDiscovery(){val s=ModuleDiscovery.home("""{"sections":[{"id":"trending","title":"Trending","items":[{"id":"opaque","title":"Example"}],"viewAll":{"mode":"feed","feedId":"trending"}}]}""","https://example.org");assertEquals("trending",s.single().feedId);assertEquals("opaque",s.single().cards.single().href);val feed=ModuleDiscovery.feed("""{"items":[{"id":"x","title":"X"}],"page":2,"hasMore":true}""","https://example.org",2);assertTrue(feed.more);assertEquals(2,feed.page)}
    @Test fun opaqueLiveChannel(){val rows=ModuleDiscovery.channels("""{"items":[{"kind":"channel","id":"opaque-channel","title":"Public broadcast","category":"News"},{"kind":"movie","id":"not-channel","title":"Not live"}]}""","https://example.org");assertEquals("opaque-channel",rows.single().id);assertEquals("News",rows.single().category)}
}
