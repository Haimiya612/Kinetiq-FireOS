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
    private lateinit var updates: UpdateCenter
    private lateinit var runtimeProbe:RuntimeProbe
    private var moduleList: List<ModuleCandidate> = emptyList()
    private var moduleStatus = "Loading default Kinetiq repository…"
    private var moduleBusy = false
    private var moduleQuery = ""
    private var modulePage = 0
    private val moduleIo=Executors.newSingleThreadExecutor()
    private var profile: Profile? = null
    private var page="Home"
    private var query=""
    private var searchKind="all"
    private var searchSource="all"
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
    private val ink get()=Themes.current.backdrop; private val panel get()=Themes.current.panel
    private val colors=listOf(0xffcc3d51,0xff427ca0,0xff537d60,0xff956bca,0xffaf7736,0xff447e82).map{it.toInt()}
    private fun dp(v:Int)=(v*resources.displayMetrics.density+0.5f).toInt()
    private fun tr(en:String,de:String,tu:String):String=when(profile?.language ?: resources.configuration.locales[0].language){"de"->de;"tr"->tu;else->en}
    override fun onCreate(savedInstanceState:Bundle?){super.onCreate(savedInstanceState); store=Store(this);runtimeProbe=RuntimeProbe(this); modules=ModuleRepository(this); updates=UpdateCenter(this){if(profile!=null && page in listOf("Updates","Settings"))render()}; moduleList=modules.cached(); showProfiles(); refresh(false); refreshModules(); updates.automaticCheck()}
    override fun onResume(){super.onResume(); if(::updates.isInitialized)updates.automaticCheck(); if(profile!=null && (selected!=null || page in listOf("Home","My List"))) render()}
    override fun onDestroy(){generation++;io.shutdownNow();artIo.shutdownNow();moduleIo.shutdownNow();runtimeProbe.close();updates.close();main.removeCallbacksAndMessages(null);super.onDestroy()}
    private fun rounded(color:Int,r:Int=8,stroke:Int=0)=GradientDrawable().apply{setColor(color);cornerRadius=dp(r).toFloat();if(stroke!=0)setStroke(dp(3),stroke)}
    private fun focusBg()=StateListDrawable().apply{addState(intArrayOf(android.R.attr.state_focused),rounded(Themes.current.focus,8,Color.WHITE));addState(intArrayOf(),rounded(panel))}
    private fun text(s:String,size:Float=16f,bold:Boolean=false):TextView=TextView(this).apply{text=s;textSize=size;setTextColor(Color.WHITE);if(bold)setTypeface(null,Typeface.BOLD);gravity=Gravity.CENTER_VERTICAL}
    private fun col()=LinearLayout(this).apply{orientation=LinearLayout.VERTICAL}
    private fun row()=LinearLayout(this).apply{orientation=LinearLayout.HORIZONTAL;gravity=Gravity.CENTER_VERTICAL}
    private fun button(s:String,action:()->Unit):TextView=TextView(this).apply{text=s;textSize=15f;setTextColor(Color.WHITE);gravity=Gravity.CENTER;setPadding(dp(18),dp(10),dp(18),dp(10));minHeight=dp(45);isFocusable=true;isClickable=true;background=focusBg();setOnClickListener{action()};setOnFocusChangeListener{_,focused->scaleX=if(focused && profile?.let{!store.reduceMotion(it.id)}==true)1.03f else 1f;scaleY=scaleX}}
    private fun LinearLayout.add(v:View,w:Int=-1,h:Int=-2,margin:Int=5){addView(v,LinearLayout.LayoutParams(if(w<0)w else dp(w),if(h<0)h else dp(h)).apply{setMargins(dp(margin),dp(margin),dp(margin),dp(margin))})}
    private fun root():LinearLayout=col().apply{setBackgroundColor(ink);setPadding(dp(32),dp(20),dp(32),dp(20))}
    private fun immersive(){window.decorView.systemUiVisibility=View.SYSTEM_UI_FLAG_FULLSCREEN or View.SYSTEM_UI_FLAG_HIDE_NAVIGATION or View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY}
    private fun showProfiles(){profile=null;selected=null;Themes.select("signature");val base=root();base.gravity=Gravity.CENTER;val heading=Themes.header(this,large=true);base.add(heading,-2);base.add(text(tr("Who's watching?","Wer schaut gerade?","Kim izliyor?"),27f,true).apply{gravity=Gravity.CENTER});val rr=row();rr.gravity=Gravity.CENTER
        store.profiles().forEach{p->val b=button(p.name){profile=p;page="Home";query="";searchKind="all";searchSource="all";railPage=0;render()};b.setTextColor(colors[p.color%colors.size]);b.textSize=21f;rr.add(b,118,100,8)}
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
    private fun nav(base:LinearLayout){val bar=row();bar.add(Themes.header(this,keepSignature=store.keepSignature(profile!!.id)),190,46);val pages=listOf("Home" to tr("Home","Start","Ana sayfa"),"Search" to tr("Search","Suche","Ara"),"Movies" to tr("Movies","Filme","Filmler"),"Series" to tr("Series","Serien","Diziler"),"Anime" to "Anime","Live" to "Live","My List" to tr("My List","Meine Liste","Listem"),"Settings" to (tr("Settings","Einstellungen","Ayarlar")+if(updates.offer!=null)" •" else ""));pages.forEach{(key,label)->bar.add(button(label){selected=null;page=key;railPage=0;render()}.apply{if(page==key)setTextColor(Themes.current.accent)},-2,44,2)};bar.add(button(profile!!.name){showProfiles()},-2,44,2);base.add(HorizontalScrollView(this).apply{isHorizontalScrollBarEnabled=false;addView(bar)},-1,58,0)}
    private fun render(){val p=profile?:return;Themes.select(store.theme(p.id),store.rgb(p.id));val base=root();nav(base);val body=col();val scroll=ScrollView(this).apply{isFillViewport=true;isVerticalScrollBarEnabled=false;addView(body)};base.addView(scroll,LinearLayout.LayoutParams(-1,0,1f));setContentView(base);immersive()
        if(selected!=null){details(body,selected!!);return}
        if(page=="Settings"){settings(body,p);return}
        if(page=="Modules"){moduleScreen(body);return}
        if(page=="Updates"){updateScreen(body);return}
        if(page=="Search"){val r=row();val entry=EditText(this).apply{setSingleLine(true);setText(query);hint=tr("Search all sources","Alle Quellen durchsuchen","Tüm kaynaklarda ara")};r.addView(entry,LinearLayout.LayoutParams(0,dp(54),1f));r.add(button(tr("Search","Suchen","Ara")){query=entry.text.toString().trim();railPage=0;render()},105,48);body.add(r);val filters=row();filters.add(button("Type: $searchKind"){SignatureDialog.show(this,"Content type",choices=listOf("all","movie","series","anime","live").map{v->SignatureDialog.Choice(v,searchKind==v){searchKind=v;railPage=0;render()}})},160,44);filters.add(button("Source: ${store.sources().firstOrNull{it.id==searchSource}?.name?:"All"}"){SignatureDialog.show(this,"Search source",choices=listOf(SignatureDialog.Choice("All sources",searchSource=="all"){searchSource="all";railPage=0;render()})+store.sources().map{v->SignatureDialog.Choice(v.name,searchSource==v.id){searchSource=v.id;railPage=0;render()}})},220,44);body.add(filters);if(query.isNotBlank())rail(body,tr("Search results","Suchergebnisse","Arama sonuçları"),loaded.filter{(it.name.contains(query,true)||it.summary.contains(query,true))&&(searchKind=="all"||it.kind==searchKind)&&(searchSource=="all"||it.source==searchSource)},true);return}
        if(loading)body.add(text(tr("Loading catalogues…","Kataloge werden geladen…","Kataloglar yükleniyor…"),16f));if(status.isNotBlank())body.add(text(status,13f).apply{setTextColor(0xffffba85.toInt())})
        when(page){"Home"->{if(loaded.isEmpty()&&!loading){body.add(text(tr("Your cinema starts here.","Dein Kino beginnt hier.","Sineman burada başlıyor."),36f,true));body.add(text(tr("Choose Kinetiq Modules or add an authorized video catalogue.","Wähle Kinetiq Modules oder füge einen autorisierten Videokatalog hinzu.","Kinetiq Modules seç veya yetkili bir video kataloğu ekle."),18f));body.add(button("Kinetiq Modules"){page="Modules";render()},220,50);body.add(button("Add source"){addSource()},190,50)}else if(loaded.isNotEmpty()){hero(body,loaded[0]);val cont=loaded.filter{t->t.episodes.any{e->store.progress(p.id,t.episodeKey(e))?.let{it.position>0&&!it.completed}==true}}.sortedByDescending{t->t.episodes.maxOfOrNull{e->store.progress(p.id,t.episodeKey(e))?.updated?:0}?:0};rail(body,tr("Continue watching","Weiterschauen","İzlemeye devam et"),cont);rail(body,tr("My List","Meine Liste","Listem"),loaded.filter{it.key in store.favorites(p.id)});rail(body,tr("Movies","Filme","Filmler"),loaded.filter{it.kind=="movie"});rail(body,tr("Series","Serien","Diziler"),loaded.filter{it.kind=="series"});rail(body,"Anime",loaded.filter{it.kind=="anime"});rail(body,"Live TV",loaded.filter{it.kind=="live"})}}
            "My List"->rail(body,tr("My List","Meine Liste","Listem"),loaded.filter{it.key in store.favorites(p.id)},true)
            else->rail(body,page,loaded.filter{it.kind==mapOf("Movies" to "movie","Series" to "series","Anime" to "anime","Live" to "live")[page]},true)}
    }
    private fun hero(body:LinearLayout,t:Title){val spec=Themes.layout();val hero=row();val info=col();info.add(text("FEATURED  /  ${t.kind.uppercase()}",13f,true).apply{setTextColor(Themes.current.accent)});info.add(text(t.name,35f,true));info.add(text(t.summary.ifBlank{"Explore the catalogue"},15f).apply{maxLines=3});info.add(button(tr("View title","Ansehen","İncele")){open(t)},165,48);hero.addView(info,LinearLayout.LayoutParams(0,-2,1f));hero.add(art(t,spec.heroWidth,spec.heroHeight),spec.heroWidth,spec.heroHeight,8);body.add(hero,-1,maxOf(210,spec.heroHeight+20))}
    private fun art(t:Title,w:Int,h:Int):ImageView{val img=ImageView(this).apply{scaleType=ImageView.ScaleType.CENTER_CROP;setBackgroundColor(0xff292b35.toInt());setImageResource(com.kinetiq.player.fireos.R.drawable.kinetiq_icon);contentDescription=t.name};val url=t.art;if(url.isBlank())return img;val cached=cache.get(url);if(cached!=null){img.setImageBitmap(cached);return img};img.tag=url;artIo.execute{try{val bytes=Network.bytes(url,2*1024*1024);val opts=BitmapFactory.Options().apply{inJustDecodeBounds=true};BitmapFactory.decodeByteArray(bytes,0,bytes.size,opts);if(opts.outWidth<=0||opts.outHeight<=0||opts.outWidth>10000||opts.outHeight>10000)return@execute;var sample=1;while(opts.outWidth/sample>dp(w)*2||opts.outHeight/sample>dp(h)*2)sample*=2;opts.inJustDecodeBounds=false;opts.inSampleSize=sample;val b=BitmapFactory.decodeByteArray(bytes,0,bytes.size,opts)?:return@execute;cache.put(url,b);main.post{if(!isDestroyed&&img.tag==url)img.setImageBitmap(b)}}catch(_:Exception){}};return img}
    private fun rail(body:LinearLayout,label:String,items:List<Title>,empty:Boolean=false){if(items.isEmpty()&&!empty)return;val spec=Themes.layout();body.add(text(label,spec.sectionSize,true),-1,39);if(items.isEmpty()){body.add(text(tr("Nothing here yet.","Noch keine Inhalte.","Henüz içerik yok.")));return};items.drop(if(page=="Home")0 else railPage*36).take(if(page=="Home")18 else 36).chunked(if(page=="Home")18 else 12).forEach{chunk->val r=row();chunk.forEach{t->val card=col().apply{background=focusBg();setPadding(dp(3),dp(3),dp(3),dp(3));isFocusable=true;isClickable=true;contentDescription=t.name;setOnClickListener{open(t)}};card.add(art(t,spec.cardWidth,spec.cardHeight),spec.cardWidth,spec.cardHeight,0);card.add(text(t.name,14f,true).apply{maxLines=2},spec.cardWidth,40,2);r.add(card,spec.cardWidth+10,spec.cardHeight+54,5)};body.add(HorizontalScrollView(this).apply{isHorizontalScrollBarEnabled=false;addView(r)},-1,spec.cardHeight+65,0)};if(page!="Home"&&items.size>36){val nav=row();if(railPage>0)nav.add(button("Previous page"){railPage--;render()},160,45);if((railPage+1)*36<items.size)nav.add(button("Next page"){railPage++;render()},160,45);body.add(nav)}}
    private fun open(t:Title){selected=t;render()}
    private fun details(body:LinearLayout,t:Title){val p=profile!!;heroDetail(body,t);val actions=row();val next=t.episodes.indexOfFirst{store.progress(p.id,t.episodeKey(it))?.let{pr->!pr.completed&&pr.position>0}==true}.takeIf{it>=0}?:t.episodes.indexOfFirst{store.progress(p.id,t.episodeKey(it))?.completed!=true}.coerceAtLeast(0);actions.add(button(tr("Play / Resume","Abspielen / Fortsetzen","Oynat / Sürdür")){play(t,next)},220,48);actions.add(button(if(t.key in store.favorites(p.id))"− My List" else "+ My List"){store.toggleFavorite(p.id,t.key);render()},150,48);actions.add(button("Back"){selected=null;render()},90,48);body.add(actions);t.episodes.forEachIndexed{i,e->val pr=store.progress(p.id,t.episodeKey(e));body.add(button(e.label+if(pr?.completed==true)"  ✓" else if(pr!=null)"  • ${pr.position/60000} min" else ""){play(t,i)},-1,48)}}
    private fun heroDetail(body:LinearLayout,t:Title){val r=row();r.add(art(t,240,136),240,136);val c=col();c.add(text(t.name,32f,true));c.add(text(t.summary,16f).apply{maxLines=5});c.add(text("${t.kind.uppercase()}  •  ${store.sources().firstOrNull{it.id==t.source}?.name?:"Kinetiq Modules"}",13f));r.addView(c,LinearLayout.LayoutParams(0,-2,1f));body.add(r)}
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
        val reviewed=modules.reviewed(m)
        val info="Version: ${m.version}\n${m.category} • ${m.language}\n${m.identity}\n${if(reviewed)"Package reviewed locally" else "Not reviewed"}\nPlayback compatibility: pending"
        val choices=mutableListOf<SignatureDialog.Choice>()
        if(!moduleBusy){choices+=SignatureDialog.Choice("Verify package checksum and manifest"){
            moduleBusy=true;moduleStatus="Reviewing ${m.id}…";render();moduleIo.execute{val result=runCatching{modules.review(m)};main.post{if(isDestroyed||isFinishing)return@post;moduleBusy=false;moduleStatus=if(result.isSuccess)"Package reviewed • Runtime not certified" else "Package rejected or unavailable";if(profile!=null&&page=="Modules"){render();SignatureDialog.show(this,if(result.isSuccess)"Package verified" else "Package review failed",if(result.isSuccess)"Checksum and static manifest checks passed. This does not certify trust or playback." else "The package could not be verified against the repository contract.",emptyList())}}}
        };if(reviewed)choices+=SignatureDialog.Choice("Isolated compatibility probe"){
            SignatureDialog.show(this,"Run offline diagnostic?","Runs the reviewed entry in an isolated process without network or storage access. Most network-dependent modules cannot complete this test. Only run code from publishers you trust.",listOf(SignatureDialog.Choice("Run diagnostic"){
                moduleBusy=true;moduleStatus="Testing ${m.id}…";render();moduleIo.execute{val script=runCatching{modules.reviewedScript(m)};main.post{if(isDestroyed||isFinishing)return@post;val code=script.getOrNull();if(code==null){moduleBusy=false;moduleStatus="Package changed or invalid";if(page=="Modules")render();return@post};runtimeProbe.run(code,"searchResults","Kinetiq compatibility probe"){ok,_->if(!isDestroyed&&!isFinishing){moduleBusy=false;moduleStatus=if(ok)"Offline handler completed • playback unverified" else "Offline probe incomplete • network/JS capability may be required";if(page=="Modules")render()}}}} 
            }),"Cancel")
        }}
        SignatureDialog.show(this,m.id,info,choices)
    }
    private fun settings(body:LinearLayout,p:Profile){body.add(text(tr("Profile settings","Profileinstellungen","Profil ayarları"),24f,true));body.add(button("Update Center${if(updates.offer!=null)" • Update available" else ""}"){page="Updates";selected=null;render();updates.automaticCheck()},-1,46);body.add(button("Appearance: ${Themes.current.name}"){SignatureDialog.show(this,"Appearance","Theme palette • shared iOS theme IDs",Themes.all.map{t->SignatureDialog.Choice(t.name,Themes.current.id==t.id){chooseTheme(p,t.id)}})},-1,46);body.add(button("RGB Studio: ${if(store.rgb(p.id)!=null)"On" else "Off"}"){rgbStudio(p)},-1,46);body.add(button("Reduce motion: ${if(store.reduceMotion(p.id))"On" else "Off"}"){store.toggleMotion(p.id);render()},-1,46);body.add(button("Automatic same-episode recovery: ${if(store.autoRecovery(p.id))"On" else "Off"}"){store.toggleRecovery(p.id);render()},-1,46);body.add(button("Subtitle size: ${store.subtitleSize(p.id)}%"){SignatureDialog.show(this,"Subtitle size",choices=listOf(80,100,125,150).map{v->SignatureDialog.Choice("$v%",store.subtitleSize(p.id)==v){store.setSubtitleSize(p.id,v);render()}})},-1,46);body.add(button("Keep Signature branding across themes: ${if(store.keepSignature(p.id))"On" else "Off"}"){store.toggleSignature(p.id);render()},-1,46);body.add(button("Edit profile: ${p.name}"){editName(p)},-1,46);body.add(button("Language / Sprache / Dil: ${p.language}"){val langs=arrayOf("English","Deutsch","Türkçe");SignatureDialog.show(this,"Language",choices=langs.mapIndexed{i,label->SignatureDialog.Choice(label,p.language==listOf("en","de","tr")[i]){store.editProfile(p,p.name,listOf("en","de","tr")[i]);profile=store.profiles().first{it.id==p.id};render()}})},-1,46);body.add(button("Autoplay: ${if(store.autoplay(p.id))"On" else "Off"}"){store.toggleAutoplay(p.id);render()},-1,46);body.add(button("Max resolution: ${store.quality(p.id)}p"){SignatureDialog.show(this,"Quality preference",choices=listOf(1080,720,480).map{v->SignatureDialog.Choice("${v}p",store.quality(p.id)==v){store.setQuality(p.id,v);render()}})},-1,46);body.add(button("Nexus • Local continuity status"){val (f,w)=store.syncInventory(p.id);SignatureDialog.show(this,"Kinetiq Nexus","${p.name}: $f favorites • $w progress records with portable identities. Cloud linking is not enabled. Existing local history is preserved.",emptyList())},-1,46);body.add(button("Clear watch history"){SignatureDialog.show(this,"Clear watch history","Clear only this profile’s progress?",listOf(SignatureDialog.Choice("Clear history"){store.clearHistory(p.id);render()}),"Cancel")},-1,46);body.add(button("Delete profile"){SignatureDialog.show(this,"Delete profile","Delete ${p.name} and its local history/list?",listOf(SignatureDialog.Choice("Delete profile"){store.deleteProfile(p);showProfiles()}),"Cancel")},-1,46);body.add(text("Shared sources",24f,true));body.add(button("Isolated runtime diagnostics"){runtimeDiagnostic()},-1,46);body.add(button("Kinetiq Modules • ${moduleList.size} candidates"){page="Modules";selected=null;render()},-1,46);body.add(button("+ Add catalogue"){addSource()},-1,46);body.add(button("Refresh catalogues"){refresh()},-1,46);store.sources().forEach{s->body.add(button("${s.name}  •  ${Policy.host(s.url)}"){SignatureDialog.show(this,"Remove catalogue","Remove this catalogue for all profiles?",listOf(SignatureDialog.Choice("Remove"){store.removeSource(s);refresh()}),"Cancel")},-1,46)};body.add(text("Kinetiq  •  ${updates.version} (${updates.build})  •  Fire OS 7 / API 28",14f))}
    private fun chooseTheme(p:Profile,id:String){if(store.rgb(p.id)==null){store.setTheme(p.id,id);render();return};SignatureDialog.show(this,"RGB Studio is active","Disable RGB Studio when changing the theme?",listOf(SignatureDialog.Choice("Yes"){store.setRgb(p.id,null);store.setTheme(p.id,id);render()},SignatureDialog.Choice("No"){store.setTheme(p.id,id);render()}),"Cancel")}
    private fun rgbStudio(p:Profile){val input=EditText(this).apply{setSingleLine(true);hint="#40C2E8";setText(String.format(java.util.Locale.ROOT,"#%06X",(store.rgb(p.id)?:Themes.current.accent) and 0xffffff));setTextColor(Color.WHITE)};SignatureDialog.show(this,"RGB Studio","Enter a six-digit hexadecimal accent color.",listOf(SignatureDialog.Choice("Apply color"){val v=input.text.toString().trim();if(v.matches(Regex("#[0-9A-Fa-f]{6}"))){store.setRgb(p.id,Color.parseColor(v));render()}else SignatureDialog.show(this,"Invalid color","Use #RRGGBB.",listOf(SignatureDialog.Choice("Try again"){rgbStudio(p)}))},SignatureDialog.Choice("Disable RGB Studio"){store.setRgb(p.id,null);render()}),"Cancel",input)}
    private fun runtimeDiagnostic(){runtimeProbe.run("function searchResults(q){return Promise.resolve([{id:'fixture',title:q,href:'fixture'}]);}","searchResults","Kinetiq"){ok,result->if(!isDestroyed&&!isFinishing)SignatureDialog.show(this,if(ok)"Runtime diagnostic passed" else "Runtime diagnostic failed",if(ok)"Isolated JavaScript handler returned a result. Networking and provider playback are not certified." else result,emptyList())}}
    private fun updateScreen(body:LinearLayout){
        body.add(Themes.header(this,large=true,keepSignature=store.keepSignature(profile!!.id)),-2,56)
        body.add(text("Update Center",32f,true));body.add(text("Installed: ${updates.version} • build ${updates.build}",17f));body.add(text(updates.status,18f))
        val offer=updates.offer
        if(offer!=null){body.add(text("Available: ${offer.version} • build ${offer.build}",20f,true));body.add(text("${if(offer.test) "Test APK" else "Stable APK"} • ${(offer.bytes+1048575)/1048576} MB • matching signer",15f));body.add(button("Release information"){SignatureDialog.show(this,"Release information",offer.notes.take(2500),emptyList())},-1,48);if(!updates.busy)body.add(button(if(updates.isReady())"Install update" else "Download update"){if(updates.isReady())updates.install() else updates.download()},-1,50)}
        if(!updates.busy){body.add(button("Check for updates"){updates.check()},-1,48);body.add(button("Clear temporary APK"){updates.clean()},-1,48)}
        body.add(text("Stable releases preferred. Test updates require the same signing certificate. Fire OS asks for installation permission and confirmation. No videos are downloaded.",15f));body.add(button("Back"){page="Settings";render()},160,48)
    }
    override fun onBackPressed(){if(profile==null){super.onBackPressed();return};if(selected!=null){selected=null;render()}else if(page in listOf("Modules","Updates")){page="Settings";render()}else if(page!="Home"){page="Home";render()}else showProfiles()}
}
