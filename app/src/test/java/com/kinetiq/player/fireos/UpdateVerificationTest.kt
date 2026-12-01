package com.kinetiq.player.fireos
import org.junit.Test
import org.junit.Assert.*
class UpdateVerificationTest {
    private val offer=UpdateOffer("1.0.1",101801,"",16_000_000,"a".repeat(64),"b".repeat(64),"")
    private val pkg="com.kinetiq.player.fireos"
    private fun failure(p:String=pkg,b:Long=offer.build,v:String?=offer.version,c:String=offer.certificate,installed:Long=101701,installedCert:String=offer.certificate)=UpdateVerification.identityFailure(offer,pkg,installed,installedCert,p,b,v,c)
    @Test fun exactIdentityRequired(){assertNull(failure());assertNotNull(failure(p="different"));assertNotNull(failure(b=101800));assertNotNull(failure(v="1.0.0"));assertNotNull(failure(v=null));assertNotNull(failure(c="a".repeat(64)));assertNotNull(failure(installedCert="a".repeat(64)));assertNotNull(failure(installed=offer.build))}
    @Test fun boundedDownload(){assertEquals(52_971_520L,UpdateVerification.minimumSpace(16_000_000));assertEquals(0,UpdateVerification.progressBucket(-1,100));assertEquals(9,UpdateVerification.progressBucket(99,100));assertEquals(10,UpdateVerification.progressBucket(101,100));assertTrue(runCatching{UpdateVerification.minimumSpace(0)}.isFailure)}
    @Test fun installedVersionNotCallbackAlone(){assertFalse(UpdateVerification.installedTarget(-1,101801));assertFalse(UpdateVerification.installedTarget(101801,101701));assertTrue(UpdateVerification.installedTarget(101801,101801))}
}
