package com.kinetiq.player.fireos
import org.junit.Assert.*
import org.junit.Test
class ExperiencePresentationTest {
    @Test fun allThemeIdsHaveDistinctTokens(){
        val ids=OmegaPolicy.experiences.keys
        assertEquals(14,ids.size)
        assertTrue(ids.all(ExperiencePresentation::supported))
        assertEquals(14,ids.map(ExperiencePresentation::spec).distinct().size)
        assertEquals(ExperiencePresentation.spec("signature"),ExperiencePresentation.spec("invalid"))
    }
    @Test fun cinematicOverrideAndMemoryBudget(){
        for(id in OmegaPolicy.experiences.keys){
            assertEquals(132,ExperiencePresentation.railWidth(id,132,960,true,true,false,false))
            assertTrue(ExperiencePresentation.railWidth(id,132,960,true,true,true,false)<=132)
            assertTrue(ExperiencePresentation.railWidth(id,220,960,true,false,true,true)<=184)
        }
    }
    @Test fun raggedGridNavigationAndGallery(){
        assertEquals(1,ExperiencePresentation.nearestColumn(4,2))
        assertEquals(0,ExperiencePresentation.nearestColumn(3,1))
        assertEquals(0,ExperiencePresentation.nearestColumn(-1,4))
        assertEquals(1,ExperiencePresentation.galleryColumns(320))
        assertEquals(5,ExperiencePresentation.galleryColumns(1920))
    }
}
