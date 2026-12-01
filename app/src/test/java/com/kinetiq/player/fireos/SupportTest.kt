package com.kinetiq.player.fireos
import org.junit.Test
import org.junit.Assert.*
import org.json.JSONObject
class SupportTest {
    @Test fun safeReport(){val p=DeveloperReportPolicy;assertNull(p.result("https://example.com/token"));assertNotNull(p.result("Playback failed • HTTP 403"));assertNull(p.endpoint("https://example.com"));assertNotNull(p.endpoint("https://support.owner.workers.dev"));assertEquals(1,p.rows(mapOf("updater" to mapOf("selection" to "Already current","arbitrary" to "Handler returned"),"custom" to mapOf("Media3" to "Preparing media")),emptySet()).size)}
    @Test fun releaseFeed(){val cert="b".repeat(64);val sha="a".repeat(64);val manifest=JSONObject().put("schema",1).put("version","0.7.2").put("build",101401).put("certificate",cert).put("sha256",sha).put("bytes",15900000).put("url","https://github.com/${UpdateContract.REPO}/releases/download/aurora-build-101401/Kinetiq.apk");val offer=UpdateContract.parseManifest(manifest.toString());assertEquals(101401L,offer.build);assertEquals(sha,offer.sha);assertEquals(cert,offer.certificate);assertTrue(UpdateSelection.newer(offer,"0.7.0",101301));assertTrue(runCatching{UpdateContract.parseManifest(manifest.put("url","https://example.com/Kinetiq.apk").toString())}.isFailure)}
}
