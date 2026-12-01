package com.kinetiq.player.fireos

import java.net.URI

/** Export only finite diagnostic categories and bounded numeric counters, not logcat or raw errors. */
object DeveloperReportPolicy {
    private val source=Regex("[A-Za-z0-9][A-Za-z0-9._-]{0,63}")
    private val stages=setOf("searchResults","discoveryHome","discoveryFeed","extractEpisodes","extractStreamUrl","extractLiveEvent","liveHome","Media3","Video frame","releaseFeed","latestRelease","releaseList","selection","download","archive","install","installerResult")
    private val fixed=setOf("Package not approved or changed","Handler returned","Provider cooldown or request budget","Handler missing","Runtime or network timeout","DNS or destination validation","TLS verification failed","Runtime or response size limit","Destination rejected","JavaScript syntax failure","Unsupported runtime capability or request","No network request issued","Handler or response decoding failed","Preparing media","Not rendered yet","Playing (Media3 isPlaying)","First video frame rendered","Ready (not necessarily playing)","Metadata verified","Timeout","DNS failure","TLS failure","Network or I/O failure","Verification failed","Cached APK verified","Matching update found","Signing mismatch","No verified metadata","Already current","Started","SHA-256 verified","APK identity verified","Insufficient storage","Permission required","Session committed","Standard installer opened")
    private val patterns=listOf(Regex("[0-9]{1,6} decoded (titles|shelves|episodes|media candidates|releases)"),Regex("HTTP [1-5][0-9]{2}"),Regex("Provider denied access \\(HTTP (401|403)\\)"),Regex("Provider unavailable or rate limited \\(HTTP (429|503)\\)"),Regex("Last network response HTTP [1-5][0-9]{2}"),Regex("Playback failed • (HTTP [1-5][0-9]{2}|Media3 error [0-9]{1,6})"),Regex("Installer status -?[0-9]{1,3}"))
    fun result(raw:String):String? {
        val prefix="No compatible direct media • "
        val value=raw.removePrefix(prefix)
        return raw.takeIf{it.length<=120&&(value in fixed||patterns.any{p->p.matches(value)})}
    }
    data class Row(val source:String,val stage:String,val result:String)
    fun rows(snapshot:Map<String,Map<String,String>>,known:Set<String>):List<Row> = snapshot.entries.sortedByDescending{it.key=="updater"}.flatMap{(id,entries)->
        if(!source.matches(id)||(id !in known&&id !in setOf("updater","diagnostic")))emptyList() else entries.mapNotNull{(stage,value)->if(stage !in stages)null else result(value)?.let{Row(id,stage,it)}}
    }.take(100)
    fun endpoint(raw:String):String?=runCatching{
        val u=URI(raw.trim());val h=u.host.orEmpty().lowercase(java.util.Locale.ROOT)
        require(u.scheme=="https"&&u.userInfo==null&&u.port==-1&&u.query==null&&u.fragment==null&&(u.path.isNullOrEmpty()||u.path=="/")&&h.matches(Regex("[a-z0-9-]{1,63}\\.[a-z0-9-]{1,63}\\.workers\\.dev")))
        "https://$h"
    }.getOrNull()
    fun validToken(token:String)=token.matches(Regex("[A-Za-z0-9_-]{24,128}"))
}
