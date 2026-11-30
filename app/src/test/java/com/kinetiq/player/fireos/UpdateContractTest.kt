package com.kinetiq.player.fireos

import org.junit.Test
import org.junit.Assert.*
import org.json.JSONObject
import org.json.JSONArray

class UpdateContractTest {
    private val hash="a".repeat(64)
    private val cert="b".repeat(64)
    private fun release():JSONObject=JSONObject().put("draft",false).put("prerelease",false).put("tag_name","aurora-build-100401").put("body","Kinetiq Fire OS 0.3.0 — build 100401\n\nAPK SHA-256: `$hash`\n\nSigning certificate SHA-256: `$cert`\n\nAPK size: 12345 bytes\n").put("assets",JSONArray().put(JSONObject().put("name","Kinetiq.apk").put("state","uploaded").put("browser_download_url","https://github.com/${UpdateContract.REPO}/releases/download/aurora-build-100401/Kinetiq.apk").put("size",12345).put("digest","sha256:$hash")))
    private fun rejects(j:JSONObject){assertTrue(runCatching{UpdateContract.parse(j.toString())}.isFailure)}
    @Test fun stableOffer(){val o=UpdateContract.parse(release().toString());assertEquals(100401L,o.build);assertEquals("0.3.0",o.version);assertEquals(cert,o.certificate);assertTrue(UpdateContract.newer(o,"0.2.0",100301));assertFalse(UpdateContract.newer(o,"0.4.0",100301));assertFalse(UpdateContract.newer(o,"0.3.0",100401));assertFalse(UpdateContract.newer(o,"0.2.0",100501))}
    @Test fun rejectUntrustedMetadata(){rejects(release().put("prerelease",true));rejects(release().put("draft",true));rejects(release().put("tag_name","aurora-test-100401"));rejects(release().put("body","bad"));rejects(release().apply{getJSONArray("assets").getJSONObject(0).put("size",12344)});rejects(release().apply{getJSONArray("assets").getJSONObject(0).put("digest","sha256:$cert")});rejects(release().apply{getJSONArray("assets").getJSONObject(0).put("browser_download_url","https://example.org/Kinetiq.apk")});rejects(release().apply{getJSONArray("assets").put(JSONObject())})}
    @Test fun optionalGitHubDigest(){val r=release();r.getJSONArray("assets").getJSONObject(0).put("digest",JSONObject.NULL);assertEquals(hash,UpdateContract.parse(r.toString()).sha)}
    @Test fun testReleaseDiscoveryAndSelection(){
        val stable=release()
        val test=release().put("prerelease",true).put("tag_name","aurora-test-100401")
        test.getJSONArray("assets").getJSONObject(0).put("name","Kinetiq-test.apk").put("browser_download_url","https://github.com/${UpdateContract.REPO}/releases/download/aurora-test-100401/Kinetiq-test.apk")
        assertTrue(UpdateContract.parse(test.toString(),allowTest=true).test)
        rejects(test)
        val list=UpdateContract.parseList(JSONArray().put(stable).put(test).put(JSONObject()).toString())
        assertEquals(2,list.size)
        assertFalse(UpdateSelection.choose(list,"0.2.0",100301,cert).compatible!!.test)
        assertTrue(UpdateSelection.choose(list.filter{it.test},"0.2.0",100301,cert).compatible!!.test)
        val mismatch=UpdateSelection.choose(list,"0.2.0",100301,hash)
        assertNull(mismatch.compatible);assertNotNull(mismatch.newest)
    }
}
