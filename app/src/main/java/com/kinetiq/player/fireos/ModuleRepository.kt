package com.kinetiq.player.fireos

import android.content.Context
import org.json.JSONObject
import java.io.ByteArrayInputStream
import java.io.ByteArrayOutputStream
import java.io.File
import java.security.MessageDigest
import java.util.zip.ZipInputStream

data class ModuleCandidate(val id:String,val version:String,val url:String,val digest:String,val family:String,val identity:String,val number:Int,val category:String,val language:String)
data class ReviewedModule(val script:String,val base:String,val maxBytes:Int,val timeout:Int,val streamHeaders:Map<String,String> = emptyMap())
object ModuleContract {
    const val DEFAULT_URL="https://raw.githubusercontent.com/Haimiya612/Kinetiq-Modules/main/repository.json"
    const val MAX_INDEX=4*1024*1024
    const val MAX_PACKAGE=8*1024*1024
    fun index(raw:String):List<ModuleCandidate>{
        val root=JSONObject(raw)
        require(root.optInt("schemaVersion")==1 && root.optString("repositoryId")=="kinetiq-custom-modules" && root.optBoolean("enabled",true)){"Unsupported or disabled repository"}
        val array=root.getJSONArray("modules");require(array.length()<=1000)
        val candidates=array.objects(1000).mapNotNull{m->
            if(m.optString("contentType").lowercase()!="video")return@mapNotNull null
            val id=m.first("moduleId");val version=m.first("version");val url=Policy.https(m.first("packageUrl"))?:return@mapNotNull null
            val digest=m.first("sha256").lowercase();val family=m.first("moduleFamilyId");val identity=m.first("moduleIdentity");val number=m.optInt("moduleIdentityNumber")
            if(!id.matches(Regex("[A-Za-z0-9._-]{1,160}"))||version.isBlank()||version.length>80||!digest.matches(Regex("[a-f0-9]{64}"))||family.isBlank()||identity.isBlank()||number<=0)return@mapNotNull null
            val p=m.optJSONObject("presentation")?:JSONObject()
            ModuleCandidate(id,version,url,digest,family,identity,number,p.first("category").take(100),p.first("language").take(100))
        }
        // Do not silently choose conflicting identities or versions; publisher index is authoritative.
        return candidates.distinct().groupBy{it.id}.values.filter{it.size==1}.map{it.single()}.sortedBy{it.id}
    }
    fun digest(bytes:ByteArray)=MessageDigest.getInstance("SHA-256").digest(bytes).joinToString(""){"%02x".format(it)}
    fun validate(bytes:ByteArray,m:ModuleCandidate):String=decode(bytes,m).script
    fun decode(bytes:ByteArray,m:ModuleCandidate):ReviewedModule{
        require(bytes.size<=MAX_PACKAGE && digest(bytes)==m.digest){"Package checksum mismatch"}
        var total=0;var count=0;val seen=mutableSetOf<String>();var manifest:ByteArray?=null;var script:ByteArray?=null;var manifestParent:String?=null;var scriptParent:String?=null
        ZipInputStream(ByteArrayInputStream(bytes)).use{zip->
            while(true){val entry=zip.nextEntry?:break;count++;require(count<=128){"Too many entries"}
                val name=entry.name.trimEnd('/');require(name.isNotEmpty()&&!name.contains('\\')&&name.split('/').none{it.isEmpty()||it=="."||it==".."||it.contains(':')||it.any{c->c.code<32}}&&seen.add(name.lowercase())){"Unsafe ZIP entry"}
                if(!entry.isDirectory){val isManifest=name.endsWith(".json",true);val isScript=name.substringAfterLast('/')=="index.js";val capture=isManifest||isScript;val out=ByteArrayOutputStream();val buf=ByteArray(8192);var entrySize=0
                    while(true){val n=zip.read(buf);if(n<0)break;total+=n;entrySize+=n;require(total<=16*1024*1024){"Package expansion limit"};if(capture){require(entrySize<=if(isManifest)256*1024 else 4*1024*1024);out.write(buf,0,n)}}
                    if(isManifest){require(manifest==null){"Multiple manifests"};manifest=out.toByteArray();manifestParent=name.substringBeforeLast('/',"")}
                    if(isScript){require(script==null){"Multiple entry scripts"};script=out.toByteArray();scriptParent=name.substringBeforeLast('/',"")}
                };zip.closeEntry()
            }
        }
        require(manifestParent==scriptParent && script!=null){"Missing local index.js"}
        val j=JSONObject(requireNotNull(manifest).toString(Charsets.UTF_8));val config=j.getJSONObject("config");val runtime=config.getJSONObject("runtime");val caps=config.getJSONObject("caps")
        require(j.first("id","moduleId")==m.id && j.first("moduleVersion","version")==m.version && j.first("moduleFamilyId")==m.family && j.first("moduleIdentity")==m.identity && j.optInt("moduleIdentityNumber")==m.number){"Package identity mismatch"}
        require(j.first("name","moduleName","displayName").isNotBlank()&&j.optString("contentType").lowercase()=="video"&&j.optInt("contractVersion",j.optInt("formatVersion"))>=3&&j.optString("releaseTrack").lowercase() in listOf("stable","beta","nightly")){"Unsupported video manifest"}
        require(!j.has("scriptUrl")&&!config.has("scriptUrl")&&runtime.optString("mode")=="local"&&runtime.optString("entry")=="index.js"&&Policy.https(config.optString("baseUrl"))!=null){"Unsupported runtime configuration"}
        require(caps.optInt("timeoutMs") in 500..30000&&caps.optInt("maxResponseBytes") in 1..8000000&&caps.optInt("homeMaxResults") in 1..100&&caps.optInt("maxConcurrentRequests") in 1..12){"Unsupported runtime limits"}
        val js=requireNotNull(script).toString(Charsets.UTF_8)
        require(js.isNotBlank()&&'\uFFFD' !in js&&listOf("searchResults","liveHome","discoveryHome").any{it in js}&&("extractStreamUrl" in js||("liveHome" in js&&"extractLiveEvent" in js))){"Missing expected handler names"}
        // Return validated entry text; execution remains isolated and explicitly user initiated.
        return ReviewedModule(js,config.getString("baseUrl"),caps.getInt("maxResponseBytes"),caps.getInt("timeoutMs"),ModuleBridge.cleanMediaHeaders(config.optJSONObject("streamHeaders"))?:emptyMap())
    }
}
class ModuleRepository(context:Context){
    private val approvals=context.getSharedPreferences("kinetiq_module_approvals_v2",Context.MODE_PRIVATE)
    fun enabled(m:ModuleCandidate)=reviewed(m)&&approvals.getBoolean(m.digest,false)
    fun setEnabled(m:ModuleCandidate,value:Boolean){require(!value||reviewed(m));approvals.edit().putBoolean(m.digest,value).apply()}
    private val cache=File(context.filesDir,"module-index.json")
    private val dir=File(context.filesDir,"reviewed-module-packages")
    fun cached():List<ModuleCandidate> = runCatching{if(cache.length()>ModuleContract.MAX_INDEX)emptyList() else ModuleContract.index(cache.readText())}.getOrDefault(emptyList())
    fun refresh():List<ModuleCandidate>{val bytes=Network.bytes(ModuleContract.DEFAULT_URL,ModuleContract.MAX_INDEX);val list=ModuleContract.index(bytes.toString(Charsets.UTF_8));val temp=File(cache.parentFile,"module-index.tmp");temp.writeBytes(bytes);check(temp.renameTo(cache));return list}
    private fun file(m:ModuleCandidate)=File(dir,"${m.digest}.zip")
    fun reviewed(m:ModuleCandidate)=file(m).isFile
    fun review(m:ModuleCandidate){val bytes=Network.bytes(m.url,ModuleContract.MAX_PACKAGE);ModuleContract.validate(bytes,m);dir.mkdirs();val target=file(m);if(!target.exists()){val used=dir.listFiles()?.sumOf{it.length()}?:0L;require(used+bytes.size<=32L*1024*1024){"Module review storage limit reached; clear reviewed packages"};val temp=File(dir,"${m.digest}.tmp");temp.writeBytes(bytes);check(temp.renameTo(target))}}
    fun reviewedScript(m:ModuleCandidate):String{val f=file(m);require(f.isFile&&f.length() in 1..ModuleContract.MAX_PACKAGE.toLong());return ModuleContract.validate(f.readBytes(),m)}
    fun load(m:ModuleCandidate):ReviewedModule {val f=file(m);require(f.isFile&&f.length() in 1..ModuleContract.MAX_PACKAGE.toLong());return ModuleContract.decode(f.readBytes(),m)}
    fun clear(){approvals.edit().clear().apply();dir.listFiles()?.forEach{it.delete()}}
}
