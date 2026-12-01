package com.kinetiq.player.fireos

import org.json.JSONObject
import org.json.JSONArray

object UpdateContract {
    const val REPO="Haimiya612/Kinetiq-FireOS"
    const val API="https://api.github.com/repos/$REPO/releases?per_page=30"
    const val LATEST_STABLE="https://api.github.com/repos/$REPO/releases/latest"
    const val MANIFEST="https://raw.githubusercontent.com/$REPO/kinetiq-updates/update.json"
    const val MAX_BYTES=80L*1024*1024
    private val hex=Regex("[0-9a-f]{64}")
    fun parse(raw:String,allowTest:Boolean=false):UpdateOffer {
        val j=JSONObject(raw);require(!j.getBoolean("draft"))
        val test=j.getBoolean("prerelease");require(!test||allowTest)
        val kind=if(test) "test" else "build"
        val filename=if(test) "Kinetiq-test.apk" else "Kinetiq.apk"
        val tag=j.getString("tag_name");val build=Regex("aurora-$kind-([1-9][0-9]{0,9})").matchEntire(tag)?.groupValues?.get(1)?.toLong()?:error("Invalid release tag")
        require(build<=2100000000L)
        val body=j.getString("body");require(body.length<=80000)
        val identity=Regex("(?m)^Kinetiq Fire OS ([0-9]+\\.[0-9]+\\.[0-9]+) — build ([0-9]+)\\s*$").find(body)?:error("Missing build identity")
        require(identity.groupValues[2].toLong()==build)
        fun field(label:String):String {val matches=Regex("(?m)^${Regex.escape(label)}: `([0-9a-fA-F]{64})`\\s*$").findAll(body).toList();require(matches.size==1);return matches.single().groupValues[1].lowercase()}
        val sha=field("APK SHA-256");val cert=field("Signing certificate SHA-256");require(hex.matches(sha)&&hex.matches(cert))
        val assets=j.getJSONArray("assets");require(assets.length()==1);val a=assets.getJSONObject(0);require(a.getString("name")==filename&&a.getString("state")=="uploaded")
        val url="https://github.com/$REPO/releases/download/$tag/$filename";require(a.getString("browser_download_url")==url)
        val size=a.getLong("size");require(size in 1..MAX_BYTES);val recorded=Regex("(?m)^APK size: ([0-9]+) bytes\\s*$").find(body)?.groupValues?.get(1)?.toLong();require(recorded==size)
        val digest=if(a.isNull("digest"))"" else a.optString("digest");require(digest.isBlank()||digest=="sha256:$sha")
        return UpdateOffer(identity.groupValues[1],build,url,size,sha,cert,body,test)
    }
    /** Small stable feed generated only after successful release publication. */
    fun parseManifest(raw:String):UpdateOffer {
        val j=JSONObject(raw);require(j.getInt("schema")==1)
        val build=j.getLong("build");val version=j.getString("version");require(version.matches(Regex("[0-9]{1,4}\\.[0-9]{1,4}\\.[0-9]{1,4}")))
        val tag="aurora-build-$build";val url="https://github.com/$REPO/releases/download/$tag/Kinetiq.apk"
        require(j.getString("url")==url)
        val sha=j.getString("sha256");val cert=j.getString("certificate");val size=j.getLong("bytes")
        require(hex.matches(sha)&&hex.matches(cert))
        val body="Kinetiq Fire OS $version — build $build\n\nAPK SHA-256: `$sha`\n\nSigning certificate SHA-256: `$cert`\n\nAPK size: $size bytes\n"
        return parse(JSONObject().put("draft",false).put("prerelease",false).put("tag_name",tag).put("body",body).put("assets",JSONArray().put(JSONObject().put("name","Kinetiq.apk").put("state","uploaded").put("browser_download_url",url).put("size",size))).toString())
    }
    fun parseList(raw:String):List<UpdateOffer> {
        val a=JSONArray(raw)
        require(a.length()<=30) { "Unexpected release count" }
        return (0 until a.length()).mapNotNull { i ->
            a.optJSONObject(i)?.let { runCatching { parse(it.toString(),allowTest=true) }.getOrNull() }
        }
    }
    fun newer(offer:UpdateOffer,version:String,build:Long)=UpdateSelection.newer(offer,version,build)
}
