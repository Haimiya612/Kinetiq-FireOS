package com.kinetiq.player.fireos

import org.json.JSONObject

data class UpdateOffer(val version:String,val build:Long,val url:String,val bytes:Long,val sha:String,val certificate:String,val notes:String)
object UpdateContract {
    const val REPO="Haimiya612/Kinetiq-FireOS"
    const val API="https://api.github.com/repos/$REPO/releases/latest"
    const val MAX_BYTES=80L*1024*1024
    private val hex=Regex("[0-9a-f]{64}")
    fun parse(raw:String):UpdateOffer {
        val j=JSONObject(raw);require(!j.getBoolean("draft")&&!j.getBoolean("prerelease"))
        val tag=j.getString("tag_name");val build=Regex("aurora-build-([1-9][0-9]{0,9})").matchEntire(tag)?.groupValues?.get(1)?.toLong()?:error("Invalid release tag")
        require(build<=2100000000L)
        val body=j.getString("body");require(body.length<=80000)
        val identity=Regex("(?m)^Kinetiq Fire OS ([0-9]+\\.[0-9]+\\.[0-9]+) — build ([0-9]+)\\s*$").find(body)?:error("Missing build identity")
        require(identity.groupValues[2].toLong()==build)
        fun field(label:String):String {val matches=Regex("(?m)^${Regex.escape(label)}: `([0-9a-fA-F]{64})`\\s*$").findAll(body).toList();require(matches.size==1);return matches.single().groupValues[1].lowercase()}
        val sha=field("APK SHA-256");val cert=field("Signing certificate SHA-256");require(hex.matches(sha)&&hex.matches(cert))
        val assets=j.getJSONArray("assets");require(assets.length()==1);val a=assets.getJSONObject(0);require(a.getString("name")=="Kinetiq.apk"&&a.getString("state")=="uploaded")
        val url="https://github.com/$REPO/releases/download/$tag/Kinetiq.apk";require(a.getString("browser_download_url")==url)
        val size=a.getLong("size");require(size in 1..MAX_BYTES);val recorded=Regex("(?m)^APK size: ([0-9]+) bytes\\s*$").find(body)?.groupValues?.get(1)?.toLong();require(recorded==size)
        val digest=if(a.isNull("digest"))"" else a.optString("digest");require(digest.isBlank()||digest=="sha256:$sha")
        return UpdateOffer(identity.groupValues[1],build,url,size,sha,cert,body)
    }
    fun newer(offer:UpdateOffer,version:String,build:Long):Boolean {
        fun parts(v:String):List<Int> {return v.split('.').map{it.toIntOrNull()?:return emptyList()}}
        val a=parts(offer.version);val b=parts(version);if(a.size!=3||b.size!=3||offer.build<=build)return false
        for(i in 0..2)if(a[i]!=b[i])return a[i]>b[i]
        return true
    }
}
