package com.kinetiq.player.fireos

import org.json.JSONObject
import org.junit.Assert.*
import org.junit.Test

class UnityTest {
    private val request=UnityPolicy.Request("profile-a","Movies","romance",1,1)
    @Test fun collectionIsolation(){
        assertTrue(UnityPolicy.accepts(request,request,"profile-a"))
        assertFalse(UnityPolicy.accepts(request,request,"profile-b"))
        assertFalse(UnityPolicy.accepts(request.copy(epoch=2),request,"profile-a"))
        assertEquals(10749,UnityPolicy.genreId(request))
        assertFalse(UnityPolicy.valid(request.copy(kind="Series")))
    }
    @Test fun safeMetadataDecoding(){
        val data=JSONObject("""{"page":1,"total_pages":9999,"results":[{"id":1,"adult":false,"title":"Movie","release_date":"2026-01-02","genre_ids":[10749],"poster_path":"/poster.jpg","backdrop_path":"/backdrop.jpg"},{"id":1,"adult":false,"title":"Duplicate","genre_ids":[10749]},{"id":2,"adult":true,"title":"Adult","genre_ids":[10749]},{"id":3,"adult":false,"title":"Wrong genre","genre_ids":[28]},{"id":4,"title":"Unknown adult flag","genre_ids":[10749]},{"id":5,"adult":false,"title":"Unsafe art","genre_ids":[10749],"poster_path":"https://bad.example/x"}]}""")
        val decoded=TmdbMetadata.decodeDiscovery(data,request)
        assertEquals(listOf(1,5),decoded.titles.map{it.id});assertEquals(7,decoded.pages)
        assertEquals("2026",decoded.titles.first().year);assertEquals("https://image.tmdb.org/t/p/w500/poster.jpg",decoded.titles.first().poster)
        assertEquals("",decoded.titles.last().poster)
    }
    @Test fun seriesUsesSeparateNamesAndIds(){
        val data=JSONObject("""{"page":1,"total_pages":1,"results":[{"id":1,"adult":false,"name":"Show","first_air_date":"2025-01-01","genre_ids":[10759]},{"id":2,"adult":false,"title":"Movie","genre_ids":[10759]}]}""")
        val decoded=TmdbMetadata.decodeDiscovery(data,request.copy(kind="Series",genre="action"));assertEquals("Show",decoded.titles.single().title)
        assertTrue(runCatching{TmdbMetadata.decodeDiscovery(data,request.copy(page=2))}.isFailure)
    }
    @Test fun layoutAndEpisodeBounds(){
        assertEquals(0,UnityPolicy.clampPage(9,0,20));assertEquals(2,UnityPolicy.clampPage(9,41,20))
        assertTrue(UnityPolicy.episodeWindow(true)<UnityPolicy.episodeWindow(false));assertNull(UnityPolicy.nextPage(7,999))
    }
}
