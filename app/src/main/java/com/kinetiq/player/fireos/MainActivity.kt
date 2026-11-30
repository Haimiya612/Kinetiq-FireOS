package com.kinetiq.player.fireos

import android.app.Activity
import android.content.Intent
import android.graphics.Color
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.graphics.drawable.StateListDrawable
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.util.LruCache
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.widget.*
import java.util.concurrent.Executors

class MainActivity : Activity() {
    private lateinit var store: Store
    private lateinit var modules: ModuleRepository
    private var moduleList: List<ModuleCandidate> = emptyList()
    private var moduleStatus = "Loading default Kinetiq repository…"
    private var moduleBusy = false
    private var moduleQuery = ""
    private var modulePage = 0
    private val moduleIo=Executors.newSingleThreadExecutor()
    private var profile: Profile? = null
    private var page="Home"
    private var query=""
    private var railPage=0
    private var selected: Title?=null
    private var generation=0
    private var loading=false
    private var status=""
    private var loaded: List<Title> = emptyList()
    private val io=Executors.newSingleThreadExecutor()
    private val artIo=Executors.newFixedThreadPool(2)
    private val main=Handler(Looper.getMainLooper())
    private val cache=object:LruCache<String,Bitmap>(8*1024*1024){ override fun sizeOf(key:String,value:Bitmap)=value.byteCount }
    private val ink=Color.rgb(16,17,22); private val panel=Color.rgb(35,37,44); private val red=Color.rgb(229,53,70)
    private val colors=listOf(0xffcc3d51,0xff427ca0,0xff537d60,0xff956bca,0xffaf7736,0xff447e82).map{it.toInt()}
    private fun dp(v:Int)=(v*resources.displayMetrics.density+0.5f).toInt()
    private fun tr(en:String,de:String,tu:String):String=when(profile?.language ?: resources.configuration.locales[0].language){"de"->de;"tr"->tu;else->en}
    override fun onCreate(savedInstanceState:Bundle?){super.onCreate(savedInstanceState); store=Store(this); modules=ModuleRepository(this); moduleList=modules.cached(); showProfiles(); refresh(false); refreshModules()}
    override fun onResume(){super.onResume(); if(profile!=null && (selected!=null || page in listOf("Home","My List"))) render()}
    override fun onDestroy(){generation++;io.shutdownNow();artIo.shutdownNow();moduleIo.shutdownNow();main.removeCallbacksAndMessages(null);super.onDestroy()}
    private fun rounded(color:Int,r:Int=8,stroke:Int=0)=GradientDrawable().apply{setColor(color);cornerRadius=dp(r).toFloat();if(stroke!=0)setStroke(dp(3),stroke)}
    private fun focusBg()=StateListDrawable().apply{addState(intArrayOf(android.R.attr.state_focused),rounded(0xff41434d.toInt(),8,Color.WHITE));addState(intArrayOf(),rounded(panel))}
    private fun text(s:String,size:Float=16f,bold:Boolean=false):TextView=TextView(this).apply{text=s;textSize=size;setTextColor(Color.WHITE);if(bold)setTypeface(null,Typeface.BOLD);gravity=Gravity.CENTER_VERTICAL}
    private fun col()=LinearLayout(this).apply{orientation=LinearLayout.VERTICAL}
    private fun row()=LinearLayout(this).apply{orientation=LinearLayout.HORIZONTAL;gravity=Gravity.CENTER_VERTICAL}
    private fun button(s:String,action:()->Unit):TextView=TextView(this).apply{text=s;textSize=15f;setTextColor(Color.WHITE);gravity=Gravity.CENTER;setPadding(dp(18),dp(10),dp(18),dp(10));minHeight=dp(45);isFocusable=true;isClickable=true;background=focusBg();setOnClickListener{action()};setOnFocusChangeListener{_,focused->scaleX=if(focused)1.03f else 1f;scaleY=scaleX}}
    private fun LinearLayout.add(v:View,w:Int=-1,h:Int=-2,margin:Int=5){addView(v,LinearLayout.LayoutParams(if(w<0)w else dp(w),if(h<0)h else dp(h)).apply{setMargins(dp(margin),dp(margin),dp(margin),dp(margin))})}
    private fun root():LinearLayout=col().apply{setBackgroundColor(ink);setPadding(dp(32),dp(20),dp(32),dp(20))}
    private fun immersive(){window.decorView.systemUiVisibility=View.SYSTEM_UI_FLAG_FULLSCREEN or View.SYSTEM_UI_FLAG_HIDE_NAVIGATION or View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY}
    private fun showProfiles(){profile=null;selected=null;val base=root();base.gravity=Gravity.CENTER;val heading=text("KINETIQ",31f,true).apply{setTextColor(red);gravity=Gravity.CENTER};base.add(heading);base.add(text(tr("Who's watching?","Wer schaut gerade?","Kim izliyor?"),27f,true).apply{gravity=Gravity.CENTER});val rr=row();rr.gravity=Gravity.CENTER
        store.profiles().forEach{p->val b=button(p.name){profile=p;page="Home";query="";railPage=0;render()};b.setTextColor(colors[p.color%colors.size]);b.textSize=21f;rr.add(b,118,100,8)}
        if(store.profiles().size<8)rr.add(button(tr("+ Profile","+ Profil","+ Profil")){editName(null)},118,100,8)
        val hs=HorizontalScrollView(this).apply{isHorizontalScrollBarEnabled=false;addView(rr)};base.add(hs,-1);base.add(text(tr("Separate watch history and lists for everyone.","Eigene Merkliste und Verlauf für jedes Profil.","Her profil için ayrı liste ve geçmiş."),14f).apply{gravity=Gravity.CENTER});setContentView(base);immersive();rr.getChildAt(0)?.requestFocus()}
    private fun editName(p:Profile?){
        val input=EditText(this).apply{setSingleLine(true);hint="Name";setText(p?.name ?: "");setTextColor(Color.WHITE)}
        SignatureDialog.show(this,if(p==null)"New profile" else "Edit profile",choices=listOf(SignatureDialog.Choice("Save"){
            val name=input.text.toString().trim();if(name.isBlank()){SignatureDialog.show(this,"Enter a name",choices=listOf(SignatureDialog.Choice("Try again"){editName(p)}));return@Choice}
            if(p==null){profile=store.addProfile(name);page="Home";render()}else{store.editProfile(p,name,p.language);profile=store.profiles().first{it.id==p.id};render()}
        }),cancel="Cancel",content=input)
    }
    private fun refresh(redraw:Boolean=true){val current=++generation;loading=true;status="";if(redraw&&profile!=null)render();val sources=store.sources();io.execute{val result=mutableListOf<Title>();val errors=mutableListOf<String>();sources.forEach{s->try{result+=Catalog.fetch(s)}catch(e:Exception){errors+="${s.name}: ${if(Network.gate.remaining(s.url)>0) "cooldown" else "unavailable"}"}};main.post{if(current!=generation||isFinishing||isDestroyed)return@post;loaded=result;loading=false;status=errors.joinToString(" • ");if(profile!=null&&selected==null)render()}}}
    private fun nav(base:LinearLayout){val bar=row();bar.add(text("KINETIQ",24f,true).apply{setTextColor(red)},125,46);val pages=listOf("Home" to tr("Home","Start","Ana sayfa"),"Search" to tr("Search","Suche","Ara"),"Movies" to tr("Movies","Filme","Filmler"),"Series" to tr("Series","Serien","Diziler"),"Anime" to "Anime","Live" to "Live","My List" to tr("My List","Meine Liste","Listem"),"Settings" to tr("Settings","Einstellungen","Ayarlar"));pages.forEach{(key,label)->bar.add(button(label){selected=null;page=key;railPage=0;render()}.apply{if(page==key)setTextColor(0xffff7581.toInt())},-2,44,2)};bar.add(button(profile!!.name){showProfiles()},-2,44,2);base.add(HorizontalScrollView(this).apply{isHorizontalScrollBarEnabled=false;addView(bar)},-1,58,0)}
    private fun render(){val p=profile?:return;val base=root();nav(base);val body=col();val scroll=ScrollView(this).apply{isFillViewport=true;isVerticalScrollBarEnabled=false;addView(body)};base.addView(scroll,LinearLayout.LayoutParams(-1,0,1f));setContentView(base);immersive()
        if(selected!=null){details(body,selected!!);return}
        if(page=="Settings"){settings(body,p);return}
        if(page=="Modules"){moduleScreen(body);return}
        if(page=="Search"){val r=row();val entry=EditText(this).apply{setSingleLine(true);setText(query);hint=tr("Search all sources","Alle Quellen durchsuchen","Tüm kaynaklarda ara")};r.addView(entry,LinearLayout.LayoutParams(0,dp(54),1f));r.add(button(tr("Search","Suchen","Ara")){query=entry.text.toString().trim();railPage=0;render()},105,48);body.add(r);if(query.isNotBlank())rail(body,tr("Search results","Suchergebnisse","Arama sonuçları"),loaded.filter{it.name.contains(query,true)||it.summary.contains(query,true)});return}
        if(loading)body.add(text(tr("Loading catalogues…","Kataloge werden geladen…","Kataloglar yükleniyor…"),16f));if(status.isNotBlank())body.add(text(status,13f).apply{setTextColor(0xffffba85.toInt())})
        when(page){"Home"->{if(loaded.isEmpty()&&!loading){body.add(text(tr("Your cinema starts here.","Dein Kino beginnt hier.","Sineman burada başlıyor."),36f,true));body.add(text(tr("Add an authorized video catalogue or try the playback demo.","Füge einen autorisierten Videokatalog hinzu oder teste die Demo.","Yetkili bir video kataloğu ekle veya demoyu dene."),18f));body.add(button("Kinetiq Modules"){page="Modules";render()},220,50);body.add(button("Add source"){addSource()},190,50);body.add(button("Playback demo"){open(demo())},190,50)}else if(loaded.isNotEmpty()){hero(body,loaded[0]);val cont=loaded.filter{t->t.episodes.any{e->store.progress(p.id,t.episodeKey(e))?.let{it.position>0&&!it.completed}==true}}.sortedByDescending{t->t.episodes.maxOfOrNull{e->store.progress(p.id,t.episodeKey(e))?.updated?:0}?:0};rail(body,tr("Continue watching","Weiterschauen","İzlemeye devam et"),cont);rail(body,tr("My List","Meine Liste","Listem"),loaded.filter{it.key in store.favorites(p.id)});rail(body,tr("Movies","Filme","Filmler"),loaded.filter{it.kind=="movie"});rail(body,tr("Series","Serien","Diziler"),loaded.filter{it.kind=="series"});rail(body,"Anime",loaded.filter{it.kind=="anime"});rail(body,"Live TV",loaded.filter{it.kind=="live"})}}
            "My List"->rail(body,tr("My List","Meine Liste","Listem"),loaded.filter{it.key in store.favorites(p.id)},true)
            else->rail(body,page,loaded.filter{it.kind==mapOf("Movies" to "movie","Series" to "series","Anime" to "anime","Live" to "live")[page]},true)}
    }
    private fun hero(body:LinearLayout,t:Title){val hero=row();val info=col();info.add(text("FEATURED  /  ${t.kind.uppercase()}",13f,true).apply{setTextColor(0xffff7581.toInt())});info.add(text(t.name,35f,true));info.add(text(t.summary.ifBlank{"Explore the catalogue"},15f).apply{maxLines=3});info.add(button(tr("View title","Ansehen","İncele")){open(t)},165,48);hero.addView(info,LinearLayout.LayoutParams(0,-2,1f));hero.add(art(t,300,175),300,175,8);body.add(hero,-1,210)}
    private fun art(t:Title,w:Int,h:Int):ImageView{val img=ImageView(this).apply{scaleType=ImageView.ScaleType.CENTER_CROP;setBackgroundColor(0xff292b35.toInt());setImageResource(com.kinetiq.player.fireos.R.drawable.kinetiq_icon);contentDescription=t.name};val url=t.art;if(url.isBlank())return img;val cached=cache.get(url);if(cached!=null){img.setImageBitmap(cached);return img};img.tag=url;artIo.execute{try{val bytes=Network.bytes(url,2*1024*1024);val opts=BitmapFactory.Options().apply{inJustDecodeBounds=true};BitmapFactory.decodeByteArray(bytes,0,bytes.size,opts);if(opts.outWidth<=0||opts.outHeight<=0||opts.outWidth>10000||opts.outHeight>10000)return@execute;var sample=1;while(opts.outWidth/sample>dp(w)*2||opts.outHeight/sample>dp(h)*2)sample*=2;opts.inJustDecodeBounds=false;opts.inSampleSize=sample;val b=BitmapFactory.decodeByteArray(bytes,0,bytes.size,opts)?:return@execute;cache.put(url,b);main.post{if(!isDestroyed&&img.tag==url)img.setImageBitmap(b)}}catch(_:Exception){}};return img}
    private fun rail(body:LinearLayout,label:String,items:List<Title>,empty:Boolean=false){if(items.isEmpty()&&!empty)return;body.add(text(label,22f,true),-1,39);if(items.isEmpty()){body.add(text(tr("Nothing here yet.","Noch keine Inhalte.","Henüz içerik yok.")));return};items.drop(if(page=="Home")0 else railPage*36).take(if(page=="Home")18 else 36).chunked(if(page=="Home")18 else 12).forEach{chunk->val r=row();chunk.forEach{t->val card=col().apply{background=focusBg();setPadding(dp(3),dp(3),dp(3),dp(3));isFocusable=true;isClickable=true;contentDescription=t.name;setOnClickListener{open(t)}};card.add(art(t,155,90),155,90,0);card.add(text(t.name,14f,true).apply{maxLines=2},155,40,2);r.add(card,165,144,5)};body.add(HorizontalScrollView(this).apply{isHorizontalScrollBarEnabled=false;addView(r)},-1,155,0)};if(page!="Home"&&items.size>36){val nav=row();if(railPage>0)nav.add(button("Previous page"){railPage--;render()},160,45);if((railPage+1)*36<items.size)nav.add(button("Next page"){railPage++;render()},160,45);body.add(nav)}}
    private fun demo()=Title("demo","bbb","Big Buck Bunny","movie","Open movie by Blender Foundation. Playback test only.","",listOf(Episode("main","Play",listOf(Stream("https://storage.googleapis.com/gtv-videos-bucket/sample/BigBuckBunny.mp4","Demo","video/mp4")))))
    private fun open(t:Title){selected=t;render()}
    private fun details(body:LinearLayout,t:Title){val p=profile!!;heroDetail(body,t);val actions=row();val next=t.episodes.indexOfFirst{store.progress(p.id,t.episodeKey(it))?.let{pr->!pr.completed&&pr.position>0}==true}.takeIf{it>=0}?:t.episodes.indexOfFirst{store.progress(p.id,t.episodeKey(it))?.completed!=true}.coerceAtLeast(0);actions.add(button(tr("Play / Resume","Abspielen / Fortsetzen","Oynat / Sürdür")){play(t,next)},220,48);actions.add(button(if(t.key in store.favorites(p.id))"− My List" else "+ My List"){store.toggleFavorite(p.id,t.key);render()},150,48);actions.add(button("Back"){selected=null;render()},90,48);body.add(actions);t.episodes.forEachIndexed{i,e->val pr=store.progress(p.id,t.episodeKey(e));body.add(button(e.label+if(pr?.completed==true)"  ✓" else if(pr!=null)"  • ${pr.position/60000} min" else ""){play(t,i)},-1,48)}}
    private fun heroDetail(body:LinearLayout,t:Title){val r=row();r.add(art(t,240,136),240,136);val c=col();c.add(text(t.name,32f,true));c.add(text(t.summary,16f).apply{maxLines=5});c.add(text("${t.kind.uppercase()}  •  ${store.sources().firstOrNull{it.id==t.source}?.name?:"Demo"}",13f));r.addView(c,LinearLayout.LayoutParams(0,-2,1f));body.add(r)}
    private fun play(t:Title,i:Int){PlaybackSession.data=PlaybackSession.Data(profile!!,t,i);startActivity(Intent(this,PlaybackActivity::class.java))}
    private fun addSource(){
        val c=col();val name=EditText(this).apply{hint="Source name"};val url=EditText(this).apply{hint="https://…/catalog.json";setSingleLine(true);inputType=android.text.InputType.TYPE_TEXT_VARIATION_URI};c.add(name);c.add(url)
        SignatureDialog.show(this,"Add video catalogue","Direct JSON video catalogues only. Browse Kinetiq Modules separately.",listOf(SignatureDialog.Choice("Add"){
            try{store.addSource(name.text.toString(),url.text.toString());refresh()}catch(e:Exception){SignatureDialog.show(this,"Catalogue not added","Valid HTTPS URL required; maximum 20 sources.",listOf(SignatureDialog.Choice("Try again"){addSource()}))}
        }),"Cancel",c)
    }
    private fun refreshModules(){
        if(moduleBusy)return;moduleBusy=true;moduleStatus="Refreshing Kinetiq Modules…";if(profile!=null&&page=="Modules")render()
        moduleIo.execute{val result=runCatching{modules.refresh()};main.post{if(isDestroyed||isFinishing)return@post;moduleBusy=false;result.onSuccess{moduleList=it;moduleStatus="${it.size} video candidates • Updated"}.onFailure{moduleStatus="Repository unavailable • Showing last saved index"};if(profile!=null&&page=="Modules")render()}}
    }
    private fun moduleScreen(body:LinearLayout){
        body.add(text("Kinetiq Modules",30f,true));body.add(text("Default repository • Haimiya612/Kinetiq-Modules",15f));body.add(text(moduleStatus,15f));body.add(text("Package review only. JavaScript playback runtime is not enabled yet.",15f))
        val actions=row();actions.add(button("Refresh"){refreshModules()},135,48);actions.add(button("Back"){page="Settings";render()},110,48);actions.add(button("Clear reviewed packages"){SignatureDialog.show(this,"Clear reviewed packages","Removes only cached module ZIP packages, not profiles or watch history.",listOf(SignatureDialog.Choice("Clear"){if(!moduleBusy){modules.clear();render()}}),"Cancel")},245,48);body.add(actions)
        val search=row();val input=EditText(this).apply{setSingleLine(true);hint="Filter modules";setText(moduleQuery)};search.addView(input,LinearLayout.LayoutParams(0,dp(48),1f));search.add(button("Filter"){moduleQuery=input.text.toString().trim();modulePage=0;render()},100,48);body.add(search)
        val matches=moduleList.filter{it.id.contains(moduleQuery,true)||it.category.contains(moduleQuery,true)||it.language.contains(moduleQuery,true)};modulePage=modulePage.coerceIn(0,((matches.size-1).coerceAtLeast(0))/12)
        matches.drop(modulePage*12).take(12).forEach{m->body.add(button("${m.id}  •  ${m.version}  •  ${m.category}  •  ${if(modules.reviewed(m))"Reviewed" else "Not reviewed"}"){showModule(m)},-1,50)}
        val paging=row();if(modulePage>0)paging.add(button("Previous"){modulePage--;render()},140,48);if((modulePage+1)*12<matches.size)paging.add(button("Next"){modulePage++;render()},140,48);body.add(paging)
    }
    private fun showModule(m:ModuleCandidate){
        val info="Version: ${m.version}\n${m.category} • ${m.language}\n${m.identity}\n${if(modules.reviewed(m))"Package reviewed locally" else "Not reviewed"}\nPlayback compatibility: pending"
        SignatureDialog.show(this,m.id,info,if(moduleBusy)emptyList() else listOf(SignatureDialog.Choice("Verify package checksum and manifest"){
            moduleBusy=true;moduleStatus="Reviewing ${m.id}…";render();moduleIo.execute{val result=runCatching{modules.review(m)};main.post{if(isDestroyed||isFinishing)return@post;moduleBusy=false;moduleStatus=if(result.isSuccess)"Package reviewed • Runtime not enabled" else "Package rejected or unavailable";if(profile!=null&&page=="Modules"){render();SignatureDialog.show(this,if(result.isSuccess)"Package verified" else "Package review failed",if(result.isSuccess)"Checksum and static manifest checks passed. This does not certify trust or playback." else "The package could not be verified against the repository contract.",emptyList())}}}
        }))
    }
    private fun settings(body:LinearLayout,p:Profile){body.add(text(tr("Profile settings","Profileinstellungen","Profil ayarları"),24f,true));body.add(button("Edit profile: ${p.name}"){editName(p)},-1,46);body.add(button("Language / Sprache / Dil: ${p.language}"){val langs=arrayOf("English","Deutsch","Türkçe");SignatureDialog.show(this,"Language",choices=langs.mapIndexed{i,label->SignatureDialog.Choice(label,p.language==listOf("en","de","tr")[i]){store.editProfile(p,p.name,listOf("en","de","tr")[i]);profile=store.profiles().first{it.id==p.id};render()}})},-1,46);body.add(button("Autoplay: ${if(store.autoplay(p.id))"On" else "Off"}"){store.toggleAutoplay(p.id);render()},-1,46);body.add(button("Max resolution: ${store.quality(p.id)}p"){SignatureDialog.show(this,"Quality preference",choices=listOf(1080,720,480).map{v->SignatureDialog.Choice("${v}p",store.quality(p.id)==v){store.setQuality(p.id,v);render()}})},-1,46);body.add(button("Clear watch history"){SignatureDialog.show(this,"Clear watch history","Clear only this profile’s progress?",listOf(SignatureDialog.Choice("Clear history"){store.clearHistory(p.id);render()}),"Cancel")},-1,46);body.add(button("Delete profile"){SignatureDialog.show(this,"Delete profile","Delete ${p.name} and its local history/list?",listOf(SignatureDialog.Choice("Delete profile"){store.deleteProfile(p);showProfiles()}),"Cancel")},-1,46);body.add(text("Shared sources",24f,true));body.add(button("Kinetiq Modules • ${moduleList.size} candidates"){page="Modules";selected=null;render()},-1,46);body.add(button("+ Add catalogue"){addSource()},-1,46);body.add(button("Refresh catalogues"){refresh()},-1,46);store.sources().forEach{s->body.add(button("${s.name}  •  ${Policy.host(s.url)}"){SignatureDialog.show(this,"Remove catalogue","Remove this catalogue for all profiles?",listOf(SignatureDialog.Choice("Remove"){store.removeSource(s);refresh()}),"Cancel")},-1,46)};body.add(button("Test playback"){open(demo())},-1,46);body.add(text("Kinetiq  •  0.2.0  •  Fire OS 7 / API 28\nModule execution, cloud sync and advanced themes are pending.",14f))}
    override fun onBackPressed(){if(profile==null){super.onBackPressed();return};if(selected!=null){selected=null;render()}else if(page=="Modules"){page="Settings";render()}else if(page!="Home"){page="Home";render()}else showProfiles()}
}
