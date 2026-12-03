package com.kinetiq.player.fireos

import org.junit.Assert.*
import org.junit.Test

class VisionPolicyTest {
    private data class Media(val id:Int,val genres:List<String>)
    @Test fun collectionsUseSupportedGenres(){
        assertEquals(9,VisionPolicy.collections.size)
        assertEquals(9,VisionPolicy.collections.map{it.id}.distinct().size)
        assertTrue(VisionPolicy.collections.all{TvDiscoveryPolicy.validGenre(it.genre)})
    }
    @Test fun staleRequestsAreRejected(){
        val request=VisionPolicy.Request("a","romance",1,1)
        assertTrue(VisionPolicy.accepts(request,request,"a"))
        assertFalse(VisionPolicy.accepts(request,request,"b"))
        assertFalse(VisionPolicy.accepts(request.copy(epoch=2),request,"a"))
        assertFalse(VisionPolicy.accepts(null,request,"a"))
        assertFalse(VisionPolicy.valid(request.copy(page=8)))
    }
    @Test fun genresAreVerifiedAndIdsDeduplicated(){
        val collection=VisionPolicy.collections.first{it.id=="romance"}
        val titles=listOf(Media(1,listOf("Action")),Media(2,listOf("Romance")),Media(2,listOf("Romance")),Media(0,listOf("Romance")))
        assertEquals(listOf(2),VisionPolicy.visible(collection,titles,{it.id},{it.genres}).map{it.id})
    }
    @Test fun catalogueMatchesRejectAmbiguousAndDifferentSeasons(){
        data class Candidate(val id:String,val name:String,val year:Int?)
        val a=Candidate("a","Blue Box",2024);val b=Candidate("b","Blue Box",2025)
        fun match(values:List<Candidate>,year:Int?)=VisionPolicy.uniqueTitleMatch(listOf("Blue Box"),year,values,{it.id},{it.name},{it.year})
        assertEquals(a,match(listOf(a,b),2024));assertNull(match(listOf(a,b),null));assertNull(match(listOf(b),2024))
        assertNull(match(listOf(a.copy(name="Blue Box Season 2")),2024))
    }
    @Test fun metadataArtworkRejectsUntrustedHosts(){
        assertEquals("https://s4.anilist.co/a.jpg",VisionPolicy.metadataArtwork("https://s4.anilist.co/a.jpg"))
        assertEquals("",VisionPolicy.metadataArtwork("https://s4.anilist.co.evil.example/a.jpg"))
        assertEquals("",VisionPolicy.metadataArtwork("http://s4.anilist.co/a.jpg"))
        assertEquals("",VisionPolicy.metadataArtwork("https://user@s4.anilist.co/a.jpg"))
    }
    @Test fun paginationAndMemory(){
        assertEquals(7,VisionPolicy.nextPage(6,true))
        assertNull(VisionPolicy.nextPage(7,true))
        assertNull(VisionPolicy.nextPage(1,false))
        assertTrue(VisionPolicy.pageSize(true)<VisionPolicy.pageSize(false))
    }
    @Test fun trailersRespectOptInAndSpoilers(){
        assertTrue(VisionPolicy.trailerLookup(true,false,"Trailers",42,false,false,""))
        assertFalse(VisionPolicy.trailerLookup(true,true,"Trailers",42,false,false,""))
        assertFalse(VisionPolicy.trailerLookup(false,false,"Trailers",42,false,false,""))
        assertFalse(VisionPolicy.trailerLookup(true,false,"Trailers",null,false,false,""))
        assertFalse(VisionPolicy.trailerLookup(true,false,"Trailers",42,false,false,"error"))
    }
}
