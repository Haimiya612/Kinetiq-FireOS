package com.kinetiq.player.fireos

import org.json.JSONObject
import org.json.JSONArray
import org.json.JSONTokener
import java.net.URI

/** Decode explicit, direct media only. No opaque tokens, browser embeds, DRM or guessed URLs. */
object ModuleMedia {
    private val urlKeys=arrayOf("url","streamUrl","streamURL","file","src","videoUrl","playbackUrl","manifestUrl","hlsUrl","m3u8","mp4","stream_url","video_url")
    private val wrappers=listOf("streams","sources","servers","links","qualities","variants","videos","files","data","result","stream","source","video","playback","media","payload","response")
    fun sameOrigin(base:String,value:String):String?=runCatching {
        require(value.isNotBlank());val b=URI(base);val u=b.resolve(value);require(Policy.https(u.toString())!=null&&u.host.equals(b.host,true)&&u.port in listOf(-1,443)&&b.port in listOf(-1,443));u.toASCIIString()
    }.getOrNull()
    fun streams(raw:Any?,base:String):List<Stream>{
        val found=mutableListOf<Stream>()
        fun visit(value:Any?,depth:Int,inherited:Map<String,String> = emptyMap()){
            if(depth>6||found.size>=24)return
            when(value){
                is String -> if(value.trimStart().firstOrNull() in listOf('[','{')&&value.length<=RuntimeCore.MAX_RESULT)runCatching{visit(JSONTokener(value).nextValue(),depth+1,inherited)} else visit(JSONObject().put("url",value),depth+1,inherited)
                is JSONArray -> (0 until minOf(value.length(),100)).forEach{visit(value.opt(it),depth+1,inherited)}
                is JSONObject -> {
                    val url=value.first(*urlKeys).takeIf{it.isNotBlank()}?.let{ModuleBridge.publicUrl(base,it)}
                    val path=url?.let{URI(it).path.lowercase()}.orEmpty()
                    val type=value.first("mimeType","type","streamType").lowercase()
                    val mime=when{type in listOf("embed","iframe","html","web","browser")->null;path.endsWith(".m3u8")||type in listOf("hls","m3u8","application/x-mpegurl","application/vnd.apple.mpegurl")->"application/x-mpegURL";path.endsWith(".mpd")||type in listOf("dash","application/dash+xml")->"application/dash+xml";path.endsWith(".mp4")||type in listOf("mp4","video/mp4")->"video/mp4";else->null}
                    if(value.has("drm")||value.has("licenseUrl"))return
                    if(value.has("headers")&&value.optJSONObject("headers")==null||value.has("requestHeaders")&&value.optJSONObject("requestHeaders")==null)return
                    val a=ModuleBridge.cleanMediaHeaders(value.optJSONObject("requestHeaders"))?:return
                    val b=ModuleBridge.cleanMediaHeaders(value.optJSONObject("headers"))?:return
                    val headers=(inherited+a+b).entries.associate{it.key.lowercase() to it.value}
                    if(url!=null&&mime!=null&&!value.has("drm")&&!value.has("licenseUrl")){
                        val subs=value.array("subtitles","captions").objects(12).mapNotNull{j->val u=ModuleBridge.publicUrl(base,j.first("url","file","src"))?:return@mapNotNull null;val p=URI(u).path.lowercase();val sm=when{p.endsWith(".vtt")->"text/vtt";p.endsWith(".srt")->"application/x-subrip";p.endsWith(".ass")||p.endsWith(".ssa")->"text/x-ssa";else->return@mapNotNull null};Subtitle(u,j.first("language","lang","label").ifBlank{"und"},sm)}
                        found.add(Stream(url,value.first("label","name","quality").take(100).ifBlank{"Source"},mime,subs,headers))
                    }
                    wrappers.forEach{visit(value.opt(it),depth+1,headers)}
                }
            }
        }
        visit(raw,0);return found.distinctBy{it.url}.take(24)
    }
}
