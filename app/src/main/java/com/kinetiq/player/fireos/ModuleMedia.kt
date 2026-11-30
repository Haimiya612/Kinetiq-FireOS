package com.kinetiq.player.fireos

import org.json.JSONObject
import org.json.JSONArray
import org.json.JSONTokener
import java.net.URI

object ModuleMedia {
    private val urlKeys=arrayOf("url","streamUrl","streamURL","file","src","link","href","videoUrl","videoURL","video_url","stream_url","playUrl","playURL","playbackUrl","manifestUrl","manifestURL","hlsUrl","hlsURL","masterUrl","playlistUrl","mediaUrl","hls","m3u8","mp4","streamLink","downloadUrl")
    private val wrappers=listOf("streams","sources","servers","links","mirrors","qualities","variants","videos","files","data","result","stream","source","video","playback","playlist","media","serverList","server_list","availableStreams","available_servers","urlList","streamList","sourceList","videoSources","video_sources","playbackSources","payload","response","renditions","formats","videoLinks","streamUrls","stream_urls","sourcesByQuality")
    private val metadata=setOf("poster","image","cover","thumbnail","artwork","banner","icon","subtitles","captions","tracks","subtitletracks","subtitle_tracks","texttracks","description","title","name","headers","requestheaders","type","streamtype","provider","language","lang","id","episode","quality","duration","metadata")
    fun sameOrigin(base:String,value:String):String?=runCatching {val b=URI(base);val u=b.resolve(value);require(value.isNotBlank()&&Policy.https(u.toString())!=null&&u.host.equals(b.host,true)&&u.port in listOf(-1,443)&&b.port in listOf(-1,443));u.toASCIIString()}.getOrNull()
    // JSON objects have no defined ordering. Preserve explicit array order, but make mirror maps deterministic.
    private fun orderedMediaKeys(obj:JSONObject)=obj.keys().asSequence().filter{it.lowercase() !in metadata}.sorted().take(24)
    private fun merge(a:Map<String,String>,b:Map<String,String>)=(a.entries+b.entries).associate{it.key.lowercase() to it.value}
    private fun subtitles(obj:JSONObject?,base:String):List<Subtitle>{if(obj==null)return emptyList();return listOf("subtitles","captions","tracks","subtitleTracks","subtitle_tracks","textTracks").flatMap{key->obj.optJSONArray(key)?.objects(12).orEmpty()}.mapNotNull{j->val u=ModuleBridge.publicUrl(base,j.first("url","file","src","href"))?:return@mapNotNull null;val path=URI(u).path.orEmpty().lowercase();val type=j.first("type","format","mimeType").lowercase();val mime=when{path.endsWith(".vtt")||type in listOf("vtt","webvtt","text/vtt")->"text/vtt";path.endsWith(".srt")||type in listOf("srt","application/x-subrip")->"application/x-subrip";path.endsWith(".ass")||path.endsWith(".ssa")||type in listOf("ass","ssa","text/x-ssa")->"text/x-ssa";else->return@mapNotNull null};Subtitle(u,j.first("language","lang","label","name").ifBlank{"und"},mime)}.distinctBy{it.url}.take(12)}
    fun streams(raw:Any?,base:String,defaults:Map<String,String> = emptyMap()):List<Stream>{
        val found=mutableListOf<Stream>();val seen=mutableSetOf<Pair<String,Map<String,String>>>()
        fun visit(value:Any?,depth:Int,headers:Map<String,String>,label:String="",inheritedType:String="",subs:List<Subtitle> = emptyList()){
            if(depth>6||found.size>=24)return
            fun append(candidate:String,name:String,type:String,h:Map<String,String>,captions:List<Subtitle>){
                val ref=candidate.trim();if(ref.isBlank()||(!ref.startsWith("https://",true)&&!ref.startsWith('/')&&!ref.contains('/')&&!Regex("(?i)\\.(m3u8|mp4|mpd|m4v|webm|mkv|ts)(?:[?#].*)?$").containsMatchIn(ref)))return
                val u=ModuleBridge.publicUrl(base,ref)?:return;val path=URI(u).path.orEmpty().lowercase();val t=type.lowercase();if(t in listOf("embed","iframe","html","web","browser","webview","playerpage")||path.split('/').any{it in listOf("embed","iframe")}||Regex("\\.(jpg|jpeg|png|webp|gif|svg|vtt|srt|ass|ssa|json|html|xml|pdf|zip)$").containsMatchIn(path))return
                val mime=when{path.endsWith(".m3u8")||t in listOf("hls","m3u8","application/x-mpegurl","application/vnd.apple.mpegurl")->"application/x-mpegURL";path.endsWith(".mpd")||t in listOf("dash","mpd","application/dash+xml")->"application/dash+xml";path.endsWith(".mp4")||path.endsWith(".m4v")||t in listOf("mp4","video/mp4")->"video/mp4";path.endsWith(".webm")||path.endsWith(".mkv")||path.endsWith(".ts")||t in listOf("direct","auto","video","progressive","","webm","mkv","ts")->"";else->return}
                if(seen.add(u to h)&&found.size<24)found+=Stream(u,name.takeIf{it.isNotBlank()&&!it.contains("://")&&!it.contains("token=",true)}?.take(100)?:URI(u).host.orEmpty(),mime,captions,h)
            }
            when(value){
                is String->if(value.trimStart().firstOrNull() in listOf('[','{')&&value.length<=RuntimeCore.MAX_RESULT)runCatching{visit(JSONTokener(value).nextValue(),depth+1,headers,label,inheritedType,subs)}else append(value,label,inheritedType,headers,subs)
                is JSONArray->{val n=minOf(value.length(),48);val pairs=n>=2&&n%2==0&&(0 until n step 2).all{i->val name=value.opt(i) as? String;val url=value.opt(i+1) as? String;name!=null&&!name.contains('/')&&url!=null&&(url.startsWith("https://")||url.startsWith('/'))};if(pairs){for(i in 0 until n step 2)append(value.getString(i+1),value.getString(i),inheritedType,headers,subs)}else for(i in 0 until n)visit(value.opt(i),depth+1,headers,label,inheritedType,subs)}
                is JSONObject->{if(value.has("drm")||value.has("licenseUrl"))return
                    if(value.has("headers")&&value.optJSONObject("headers")==null||value.has("requestHeaders")&&value.optJSONObject("requestHeaders")==null)return
                    val a=ModuleBridge.cleanMediaHeaders(value.optJSONObject("requestHeaders"))?:return;val b=ModuleBridge.cleanMediaHeaders(value.optJSONObject("headers"))?:return;val h=merge(merge(headers,a),b)
                    val name=value.first("label","name","title","server","quality","provider").ifBlank{label};val type=value.first("streamType","stream_type","type","mimeType","mime_type","mime","format").ifBlank{inheritedType};val cc=(subs+subtitles(value,base)).distinctBy{it.url}.take(12)
                    val url=value.first(*urlKeys);if(url.isNotBlank())append(url,name,type,h,cc)
                    wrappers.forEach{key->val child=value.opt(key);if(child is JSONObject&&urlKeys.none{child.has(it)}&&wrappers.none{child.has(it)}){orderedMediaKeys(child).forEach{k->visit(child.opt(k),depth+1,h,k,type,cc)}}else visit(child,depth+1,h,name,type,cc)}
                    if(url.isBlank()&&wrappers.none{value.has(it)})orderedMediaKeys(value).forEach{k->val child=value.opt(k);if(child is JSONObject||child is JSONArray||child is String&&child.startsWith("https://"))visit(child,depth+1,h,k,type,cc)}
                }
            }
        }
        visit(raw,0,merge(emptyMap(),defaults));return found.take(24)
    }
}
