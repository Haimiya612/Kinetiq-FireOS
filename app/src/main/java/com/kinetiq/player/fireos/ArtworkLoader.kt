package com.kinetiq.player.fireos

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Color
import android.graphics.Rect
import android.os.Handler
import android.os.Looper
import android.util.LruCache
import android.view.View
import android.view.ViewTreeObserver
import android.widget.ImageView
import okhttp3.Request
import java.io.ByteArrayOutputStream
import java.io.File
import java.net.URI
import java.util.concurrent.ArrayBlockingQueue
import java.util.concurrent.RejectedExecutionException
import java.util.concurrent.ThreadPoolExecutor
import java.util.concurrent.TimeUnit
import java.util.concurrent.atomic.AtomicBoolean
import java.util.concurrent.atomic.AtomicReference
import okhttp3.Call

/** Visible artwork only; bounded queues, byte/pixel budget, no credential forwarding. */
class ArtworkLoader(private val context:Context,private val vault:MetadataVault) {
    private val ui=Handler(Looper.getMainLooper())
    private val lowMemory=(context.getSystemService(Context.ACTIVITY_SERVICE) as android.app.ActivityManager).let{it.isLowRamDevice||it.memoryClass<=128}
    private val images=ThreadPoolExecutor(2,2,0L,TimeUnit.MILLISECONDS,ArrayBlockingQueue<Runnable>(2))
    private val queue=ArtworkWorkQueue<String>()
    private var running=0
    private val metadata=ThreadPoolExecutor(1,1,0L,TimeUnit.MILLISECONDS,ArrayBlockingQueue<Runnable>(12))
    private val cache=object:LruCache<String,Bitmap>(MotionPolicy.cacheBytes(lowMemory)){override fun sizeOf(key:String,value:Bitmap)=value.byteCount}
    private val disk=File(context.cacheDir,"artwork-v2")
    private class Flight(val work:(Flight)->Unit){
        val subscribers=linkedMapOf<ImageView,(Bitmap?,Boolean)->Unit>()
        val cancelled=AtomicBoolean(false)
        val call=AtomicReference<Call?>(null)
        fun cancel(){cancelled.set(true);call.getAndSet(null)?.cancel()}
        fun attachCall(next:Call){call.set(next);if(cancelled.get())next.cancel()}
        fun detachCall(previous:Call){call.compareAndSet(previous,null)}
    }
    private val pending=mutableMapOf<String,Flight>()
    private fun pump(){
        while(!closed&&running<2){
            val key=queue.poll()?:return
            val flight=pending[key]?:continue
            if(flight.subscribers.isEmpty()){pending.remove(key);continue}
            running++
            try{images.execute{try{if(!flight.cancelled.get())flight.work(flight)}catch(_:Exception){complete(key,flight,null)}finally{ui.post{running--;pump()}}}}
            catch(_:RejectedExecutionException){running--;complete(key,flight,null)}
        }
    }
    private fun unsubscribe(key:String,img:ImageView){
        val flight=pending[key]?:return
        flight.subscribers.remove(img)
        if(flight.subscribers.isEmpty()){
            flight.cancel();queue.remove(key);pending.remove(key)
        }
    }
    // One scroll listener per live view tree instead of a listener for each poster.
    private class VisibleGroup(val observer:ViewTreeObserver){
        val requests=linkedMapOf<View,()->Unit>()
        val releases=linkedMapOf<View,()->Unit>()
        val listener=ViewTreeObserver.OnScrollChangedListener{requests.values.toList().forEach{it()}}
    }
    private val groups=mutableMapOf<ViewTreeObserver,VisibleGroup>()
    private fun attach(view:View,request:()->Unit,release:()->Unit):ViewTreeObserver {
        val observer=view.viewTreeObserver
        val group=groups.getOrPut(observer){VisibleGroup(observer).also{observer.addOnScrollChangedListener(it.listener)}}
        group.requests[view]=request;group.releases[view]=release;return observer
    }
    private fun detach(view:View,observer:ViewTreeObserver?){
        val group=groups[observer?:return]?:return;group.requests.remove(view);group.releases.remove(view)
        if(group.requests.isEmpty()){if(group.observer.isAlive)group.observer.removeOnScrollChangedListener(group.listener);groups.remove(group.observer)}
    }
    fun trimMemory(severe:Boolean){
        if(severe){cache.evictAll();groups.values.toList().forEach{group->group.releases.values.toList().forEach{it()}};pump()}
        else cache.trimToSize(cache.maxSize()/2)
    }
    companion object {private val diskLock=Any()}
    @Volatile private var closed=false
    private data class Decoded(val bitmap:Bitmap,val width:Int,val height:Int)
    private fun decode(bytes:ByteArray,w:Int,h:Int):Decoded?{
        val o=BitmapFactory.Options().apply{inJustDecodeBounds=true};BitmapFactory.decodeByteArray(bytes,0,bytes.size,o)
        val width=o.outWidth;val height=o.outHeight
        if(width<=0||height<=0||width>8192||height>8192||width.toLong()*height>32_000_000L)return null
        o.inJustDecodeBounds=false;o.inSampleSize=ArtworkPolicy.sample(width,height,w,h).coerceAtLeast(1)
        // A very wide/tall source can still decode too much: bound the actual decoded area.
        while((width/o.inSampleSize).toLong()*(height/o.inSampleSize)>MotionPolicy.decodePixelBudget(lowMemory))o.inSampleSize*=2
        return BitmapFactory.decodeByteArray(bytes,0,bytes.size,o)?.let{Decoded(it,width,height)}
    }
    private fun bytes(url:String,origin:String?,flight:Flight):ByteArray{
        val target=ModuleBridge.publicUrl(url,url)?:error("Unsafe artwork URL")
        val referer=origin?.let{runCatching{val u=URI(it);URI(u.scheme,null,u.host,-1,"/",null,null).toASCIIString()}.getOrNull()}?.takeIf{ModuleBridge.publicUrl(it,it)!=null}
        val headers=mapOf("Accept" to "image/webp,image/png,image/jpeg,image/*","User-Agent" to "Kinetiq/1.0.0")+(referer?.let{mapOf("Referer" to it)}?:emptyMap())
        val call=ModuleBridge.mediaClient(target,headers=headers).newCall(Request.Builder().url(target).build());call.timeout().timeout(9,TimeUnit.SECONDS)
        flight.attachCall(call)
        return try{call.execute().use{r->if(!r.isSuccessful)throw java.io.IOException("HTTP ${r.code}");val body=requireNotNull(r.body);require(body.contentLength()<=3*1024*1024);val out=ByteArrayOutputStream();body.byteStream().use{input->val buf=ByteArray(8192);while(true){val n=input.read(buf);if(n<0)break;require(out.size()+n<=3*1024*1024);out.write(buf,0,n)}};out.toByteArray()}}finally{flight.detachCall(call)}
    }
    private fun cachedFile(key:String)=File(disk,sha(key)+".jpg")
    private fun readDisk(key:String,w:Int,h:Int):Bitmap?=synchronized(diskLock){runCatching{
        val f=cachedFile(key);if(!f.isFile||f.length()>3*1024*1024||System.currentTimeMillis()-f.lastModified()>24*60*60*1000L){f.delete();return null}
        decode(f.readBytes(),w,h)?.bitmap
    }.getOrNull()}
    private fun saveDisk(key:String,b:Bitmap){synchronized(diskLock){runCatching{
        if(closed)return;disk.mkdirs();val f=cachedFile(key);val tmp=File.createTempFile("art-",".tmp",disk);try{val ok=tmp.outputStream().use{b.compress(Bitmap.CompressFormat.JPEG,90,it)};if(ok&&tmp.length() in 1..(3L*1024*1024))tmp.renameTo(f)}finally{tmp.delete()}
        val files=disk.listFiles()?.filter{it.isFile}?.sortedBy{it.lastModified()}.orEmpty();var total=files.sumOf{it.length()};for(old in files){if(total<=16L*1024*1024)break;val n=old.length();if(old.delete())total-=n}
    }}}
    private fun complete(key:String,flight:Flight,b:Bitmap?){ui.post{
        if(closed||pending[key]!==flight)return@post
        pending.remove(key);if(b!=null)cache.put(key,b)
        flight.subscribers.values.toList().forEach{it(b,true)};flight.subscribers.clear()
    }}
    private fun intermediate(key:String,flight:Flight,b:Bitmap){ui.post{
        if(!closed&&pending[key]===flight)flight.subscribers.values.toList().forEach{it(b,false)}
    }}
    fun view(t:Title,w:Int,h:Int,origin:String?,allowMetadata:Boolean,placeholder:Boolean=true,fade:Boolean=false,priority:Boolean=false,onReady:((Boolean)->Unit)?=null):ImageView{
        val img=ImageView(context).apply{scaleType=ImageView.ScaleType.CENTER_CROP;setBackgroundColor(if(placeholder)0xff292b35.toInt() else Color.TRANSPARENT);if(placeholder)setImageResource(R.drawable.kinetiq_icon);contentDescription=t.name}
        val canMeta=allowMetadata&&(t.kind=="anime"&&vault.autoAniList()||vault.hasToken())
        val key=Policy.key(t.source,t.id,"${t.art}|${w}x$h|${if(canMeta)"metadata" else "source"}|${origin.orEmpty()}")
        if(t.art.isBlank()&&!canMeta){img.post{onReady?.invoke(false)};return img}
        var requested=false;var retries=0;var retryTask:Runnable?=null;var ready=false;val epoch=ArtworkPolicy.RequestEpoch()
        val rect=Rect()
        fun visible()=img.isAttachedToWindow&&img.isShown&&img.windowVisibility==View.VISIBLE&&img.getGlobalVisibleRect(rect)&&rect.width()>0&&rect.height()>0
        fun cancelRetry(){retryTask?.let{ui.removeCallbacks(it)};retryTask=null}
        fun reset(){
            cancelRetry();unsubscribe(key,img);epoch.invalidate();requested=false;retries=0;ready=false;img.animate().cancel();img.alpha=1f
            if(placeholder)img.setImageResource(R.drawable.kinetiq_icon)else img.setImageDrawable(null)
        }
        fun release(){if(!visible()&&(ready||requested||retryTask!=null))reset()}
        fun show(bitmap:Bitmap){
            img.setImageBitmap(bitmap);img.contentDescription=t.name
            if(!ready){ready=true;if(fade&&android.animation.ValueAnimator.areAnimatorsEnabled()){img.alpha=.55f;img.animate().alpha(1f).setDuration(180).start()};onReady?.invoke(true)}
        }
        fun request(){
            if(closed)return
            if(!visible()){
                if(requested&&!ready||retryTask!=null)reset()
                else if(ready&&pending[key]?.subscribers?.containsKey(img)==true){unsubscribe(key,img);epoch.invalidate();requested=false}
                return
            }
            if(requested||retryTask!=null)return
            cache.get(key)?.let{requested=true;show(it);return}
            requested=true;val token=epoch.next()
            fun retry(){
                requested=false
                val delay=MotionPolicy.retryDelay(++retries)?:run{requested=true;if(!ready)onReady?.invoke(false);return}
                val task=Runnable{retryTask=null;request()};retryTask=task;ui.postDelayed(task,delay)
            }
            val callback:(Bitmap?,Boolean)->Unit={bitmap,final->
                if(epoch.current(token)&&img.isAttachedToWindow){
                    if(bitmap!=null){show(bitmap);retries=0}
                    else if(final&&!ready){img.contentDescription="${t.name} • artwork unavailable";onReady?.invoke(false)}
                }
            }
            val existing=pending[key]
            if(existing!=null){
                if(existing.subscribers.size>=16){retry();return}
                existing.subscribers[img]=callback;if(priority)queue.promote(key);return
            }
            val flight=Flight work@{job->
                val cached=readDisk(key,w,h);if(cached!=null){complete(key,job,cached);return@work}
                if(job.cancelled.get())return@work
                val original=if(t.art.isBlank())null else runCatching{val artHost=Policy.host(t.art);val ref=origin.takeUnless{artHost in listOf("image.tmdb.org","s4.anilist.co","s3.anilist.co","img.anili.st")};val data=try{bytes(t.art,ref,job)}catch(e:java.net.SocketTimeoutException){if(closed||job.cancelled.get()||Network.gate.remaining(t.art)>0)throw e;bytes(t.art,ref,job)};decode(data,w,h)}.getOrNull()
                if(job.cancelled.get())return@work
                if(original!=null&&ArtworkPolicy.adequate(original.width,original.height,w,h)){saveDisk(key,original.bitmap);complete(key,job,original.bitmap);return@work}
                if(!canMeta||closed){complete(key,job,original?.bitmap);return@work}
                if(original!=null)intermediate(key,job,original.bitmap)
                try{metadata.execute metadataWork@{
                    if(closed||job.cancelled.get())return@metadataWork
                    val alternate=runCatching{
                        val anilist=if(t.kind=="anime"&&vault.autoAniList())AniListMetadata.lookup(t.name)?.cover.orEmpty() else ""
                        val fallback=anilist.ifBlank{vault.read()?.let{TmdbMetadata.poster(t.name,t.kind,it)}.orEmpty()}
                        if(fallback.isBlank()||job.cancelled.get())null else decode(bytes(fallback,null,job),w,h)
                    }.getOrNull()
                    if(job.cancelled.get())return@metadataWork
                    val best=if(alternate!=null&&(original==null||ArtworkPolicy.score(alternate.width,alternate.height,w,h)>ArtworkPolicy.score(original.width,original.height,w,h)))alternate else original
                    if(best!=null&&ArtworkPolicy.adequate(best.width,best.height,w,h))saveDisk(key,best.bitmap)
                    complete(key,job,best?.bitmap)
                }}catch(_:RejectedExecutionException){complete(key,job,original?.bitmap)}
            }
            if(!queue.offer(key,priority)){retry();return}
            flight.subscribers[img]=callback;pending[key]=flight;pump()
        }
        val layout=View.OnLayoutChangeListener{_,_,_,_,_,_,_,_,_->request()}
        var observer:ViewTreeObserver?=null
        img.addOnLayoutChangeListener(layout)
        img.addOnAttachStateChangeListener(object:View.OnAttachStateChangeListener{
            override fun onViewAttachedToWindow(v:View){observer=attach(v,{request()},{release()});v.post{request()}}
            override fun onViewDetachedFromWindow(v:View){detach(v,observer);observer=null;reset()}
        })
        return img
    }
    fun close(){closed=true;groups.values.forEach{if(it.observer.isAlive)it.observer.removeOnScrollChangedListener(it.listener)};groups.clear();queue.clear();pending.values.forEach{it.cancel()};images.shutdownNow();metadata.shutdownNow();pending.clear();cache.evictAll();ui.removeCallbacksAndMessages(null)}
}
