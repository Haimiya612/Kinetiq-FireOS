package com.kinetiq.player.fireos

import org.junit.Assert.*
import org.junit.Test

class CinemaHomeTest {
    @Test fun scopesRespectProviderLabels(){
        val cards=listOf("movie","Movie","", "series")
        assertEquals(listOf("movie","Movie"),CinemaHomePolicy.visibleCards(CinemaHomePolicy.Scope.MOVIES,"Titles",cards){it})
        assertEquals(listOf("","series"),CinemaHomePolicy.visibleCards(CinemaHomePolicy.Scope.SHOWS,"Titles",cards){it})
        assertTrue(CinemaHomePolicy.visibleCards(CinemaHomePolicy.Scope.NEW_HOT,"Archive",cards){it}.isEmpty())
        assertFalse(CinemaHomePolicy.allowProviderFeed(CinemaHomePolicy.Scope.MOVIES))
    }
    @Test fun sourceOwnedGenres(){
        assertEquals(65,CinemaHomePolicy.genres.size)
        val romance=checkNotNull(CinemaHomePolicy.genre("romance"));assertTrue(CinemaHomePolicy.genreMatches("id","Romantik",null,romance));assertFalse(CinemaHomePolicy.genreMatches("action","Comedy",null,romance));assertTrue(romance.examples.isNotEmpty())
    }
    @Test fun previewsPreserveIdentityAndScope(){
        val a="a" to "same";val b="b" to "same";assertEquals(listOf(b),CinemaHomePolicy.recent(listOf(a,b,b),listOf(a),emptyList()){it})
        assertNull(CinemaHomePolicy.featured(emptyList(),CinemaHomePolicy.Scope.MOVIES,false,listOf(a),emptyList(),emptyList()))
        assertEquals(a,CinemaHomePolicy.featured(emptyList(),CinemaHomePolicy.Scope.FOR_YOU,false,listOf(a),emptyList(),emptyList()))
    }
    @Test fun seasonAndWatchFilters(){
        assertEquals(2,CinemaHomePolicy.season("S02E04"));assertEquals(3,CinemaHomePolicy.season("3x10"));assertNull(CinemaHomePolicy.season("Episode 12"));assertFalse(CinemaHomePolicy.episodeMatches(CinemaHomePolicy.EpisodeFilter.UNWATCHED,true,null,"S02E04"));assertFalse(CinemaHomePolicy.episodeMatches(CinemaHomePolicy.EpisodeFilter.ALL,false,1,"Episode 1"))
    }
}
