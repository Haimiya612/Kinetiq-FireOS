package com.kinetiq.player.fireos

import org.junit.Test
import org.junit.Assert.*
import java.io.ByteArrayOutputStream
import java.util.zip.ZipEntry
import java.util.zip.ZipOutputStream

class ModuleContractTest {
    private val manifest = """{"moduleId":"fixture","moduleVersion":"1.0.0","name":"Fixture","contentType":"video","contractVersion":3,"releaseTrack":"stable","moduleFamilyId":"fixture-v1","moduleIdentity":"TEST-001","moduleIdentityNumber":1,"config":{"baseUrl":"https://example.org","runtime":{"mode":"local","entry":"index.js"},"caps":{"timeoutMs":1000,"maxResponseBytes":1000,"homeMaxResults":10,"maxConcurrentRequests":1}}}"""
    private val js = "globalThis.searchResults=()=>[]; globalThis.extractDetails=()=>({}); globalThis.extractEpisodes=()=>[]; globalThis.extractStreamUrl=()=>[];"
    private fun zip(vararg entries:Pair<String,String>):ByteArray { val b=ByteArrayOutputStream();ZipOutputStream(b).use{z->entries.forEach{(n,v)->z.putNextEntry(ZipEntry(n));z.write(v.toByteArray());z.closeEntry()}};return b.toByteArray() }
    private fun candidate(bytes:ByteArray) = ModuleCandidate("fixture","1.0.0","https://example.org/fixture.zip",ModuleContract.digest(bytes),"fixture-v1","TEST-001",1,"Movies","en")
    private fun entry(id:String="fixture",version:String="1.0.0",type:String="video") = """{"moduleId":"$id","version":"$version","contentType":"$type","packageUrl":"https://example.org/fixture.zip","sha256":"${"a".repeat(64)}","moduleFamilyId":"fixture-v1","moduleIdentity":"TEST-001","moduleIdentityNumber":1}"""
    private fun index(vararg entries:String) = """{"schemaVersion":1,"repositoryId":"kinetiq-custom-modules","enabled":true,"modules":[${entries.joinToString(",")}]}"""
    @Test fun defaultUrl(){assertEquals("https://raw.githubusercontent.com/Haimiya612/Kinetiq-Modules/main/repository.json",ModuleContract.DEFAULT_URL)}
    @Test fun indexFiltersMangaAndConflicts(){assertEquals(listOf("fixture"),ModuleContract.index(index(entry(),entry("reader",type="manga"))).map{it.id});assertTrue(ModuleContract.index(index(entry(),entry(version="2.0.0"))).isEmpty())}
    @Test fun goodPackage(){val bytes=zip("module/manifest.json" to manifest,"module/index.js" to js);ModuleContract.validate(bytes,candidate(bytes))}
    @Test(expected=IllegalArgumentException::class) fun rejectDigest(){val bytes=zip("manifest.json" to manifest,"index.js" to js);ModuleContract.validate(bytes,candidate(bytes).copy(digest="0".repeat(64)))}
    @Test(expected=IllegalArgumentException::class) fun rejectTraversal(){val bytes=zip("manifest.json" to manifest,"index.js" to js,"../escape" to "bad");ModuleContract.validate(bytes,candidate(bytes))}
    @Test(expected=IllegalArgumentException::class) fun rejectWrongIdentity(){val bytes=zip("manifest.json" to manifest,"index.js" to js);ModuleContract.validate(bytes,candidate(bytes).copy(identity="OTHER"))}
    @Test(expected=IllegalArgumentException::class) fun rejectRemoteScript(){val bytes=zip("manifest.json" to manifest.replace("\"mode\":\"local\"","\"mode\":\"remote\""),"index.js" to js);ModuleContract.validate(bytes,candidate(bytes))}
    @Test(expected=IllegalArgumentException::class) fun rejectMissingHandlers(){val bytes=zip("manifest.json" to manifest,"index.js" to "globalThis.searchResults=()=>[]");ModuleContract.validate(bytes,candidate(bytes))}
    @Test(expected=IllegalArgumentException::class) fun rejectDifferentRoots(){val bytes=zip("a/manifest.json" to manifest,"b/index.js" to js);ModuleContract.validate(bytes,candidate(bytes))}
}
