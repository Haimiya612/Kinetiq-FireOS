package com.kinetiq.player.fireos

import android.app.Activity
import android.content.Intent
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.graphics.drawable.StateListDrawable
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.widget.*
import java.util.concurrent.Executors

class MainActivity : Activity() {
    private lateinit var store: Store
    private lateinit var omega:OmegaStore
    private lateinit var infinity:InfinityStore
    private var collectionId:String?=null
    private var collectionOffset=0
    private var publicFilter=InfinityPolicy.DiscoveryFilter()
    private var settingsGroup=OmegaPolicy.Settings.EXPERIENCE
    private var plansUpcoming=true
    private var plansOffset=0
    private var queueOffset=0
    private var exportSnapshot:String?=null
    private var exportOwner:String?=null
    private val lowMemory by lazy { (getSystemService(ACTIVITY_SERVICE) as android.app.ActivityManager).let{manager->val info=android.app.ActivityManager.MemoryInfo();manager.getMemoryInfo(info);manager.isLowRamDevice||manager.memoryClass<=128||info.totalMem in 1L..(1536L*1024L*1024L)} }
    private lateinit var modules: ModuleRepository
    private lateinit var updates: UpdateCenter
    private lateinit var reports:DeveloperReports
    private val reportIo=Executors.newSingleThreadExecutor()
    private var reportPreview:String?=null
    private var reportPage=0
    private var reportBusy=false
    private var reportStatus=""
    private lateinit var metadataVault:MetadataVault
    private var tmdbSupplement:TmdbMetadata.Result?=null
    private var updateShortcut:TextView?=null
    private lateinit var runtimeProbe:RuntimeProbe
    private lateinit var secondProbe:RuntimeProbe
    private var episodeFilter=CinemaHomePolicy.EpisodeFilter.ALL
    private var episodeSeason:Int?=null
    private var episodePage=0
    private var episodeQuery=""
    private var titleSection="Episodes"
    private val revealedEpisodes=mutableSetOf<String>()
    private var extrasRevealed=false
    private var titleExtras:AniListMetadata.Extras?=null
    private var titleExtrasBusy=false
    private var titleExtrasGeneration=0
    private var titleExtrasStatus=""
    private var homeScope=CinemaHomePolicy.Scope.FOR_YOU
    private var homeGenreId:String?=null
    private var homeCategoryId:String?=null
    private var homeShelfId:String?=null
    private var homeShelfOffset=0
    private var homeShelves:List<ModuleDiscovery.Shelf> = emptyList()
    private var homeAttemptKey=""
    private var homeStatus=""
    private var homeLoading=false
    private var visionCollection:VisionPolicy.Collection?=null
    private var visionResult:AniListMetadata.PublicPage?=null
    private var visionPage=1
    private var visionOffset=0
    private var visionStatus=""
    private var visionEpoch=0L
    private var visionRequest:VisionPolicy.Request?=null
    private var visionInFlight=false
    private data class HeroChoice(val key:String,val source:String,val name:String,val facts:String,val synopsis:String,val artwork:Title?,val wide:Boolean,val primaryLabel:String,val primary:()->Unit,val favorite:(()->Unit)?=null,val browse:(()->Unit)?=null,val tint:Int?=null,val metadataOnly:Boolean=false)
    private var homePreview: ((HeroChoice)->Unit)?=null
    private var homeStageHost:LinearLayout?=null
    private var previewContext:ImmersionPolicy.Context?=null
    private var previewKey:String?=null
    private var directReturnFocus:String?=null
    private var directReturnScroll=0
    private var navLabelRefresh:(()->Unit)?=null
    private var navRailHost:ViewGroup?=null
    private var navReturnView:View?=null
    private var navContent:ViewGroup?=null
    private var homeShelfReturnFocus:String?=null
    private var homeShelfReturnScroll=0
    private var activityVisible=false
    private var homePreviewTask: Runnable?=null
    private var publicMode="airing"
    private var publicGenre:String?=null
    private var publicPageIndex=1
    private var publicOffset=0
    private var publicAfter=0L
    private var publicBefore=0L
    private var publicResult:AniListMetadata.PublicPage?=null
    private var publicStatus=""
    private var publicBusy=false
    private var publicGeneration=0
    private var publicFavoritesOnly=false
    private var searchReturnPage:String?=null
    private var homeSearchOwner:String?=null
    private var homeSearchReturnFocus:String?=null
    private var homeSearchReturnScroll=0
    private val publicIo=Executors.newSingleThreadExecutor()
    private var discoveryKind="All"
    private var detailsSupplement:ModuleResultDecoder.Media?=null
    private var moduleContinuation:Triple<Pair<String,ModuleResultDecoder.Media>,String,Int>?=null
    private var moduleSessionCompleted=0
    private var moduleList: List<ModuleCandidate> = emptyList()
    private var moduleStatus = "Loading default Kinetiq repository…"
    private var moduleBusy = false
    private var lastModuleCheck=0L
    private var moduleQuery = ""
    private var modulePage = 0
    private var moduleSearchQuery=""
    private var moduleSearchDraft=""
    private var searchResultsBody:LinearLayout?=null
    private val moduleOrigins=mutableMapOf<String,String>()
    private lateinit var artworkLoader:ArtworkLoader
    private var moduleSearchSource="all"
    private var moduleHits:List<Pair<String,ModuleResultDecoder.Media>> = emptyList()
    private var runtimeBusy=false
    private var runtimeMessage=""
    private var moduleSearchGeneration=0
    private var searchReport:List<String> = emptyList()
    private var animeSupplement:AniListMetadata.Supplement?=null
    private var moduleHit:Pair<String,ModuleResultDecoder.Media>?=null
    private var moduleReturnPage="ModuleSearch"
    private var moduleReturnFocus:String?=null
    private var moduleReturnScroll=0
    private var moduleChapters:List<ModuleResultDecoder.Chapter> = emptyList()
    private var moduleResultPage=0
    private var discoverySource:ModuleCandidate?=null
    private var discoveryShelves:List<ModuleDiscovery.Shelf> = emptyList()
    private var discoveryCards:List<ModuleResultDecoder.Media> = emptyList()
    private var discoveryFeedId:String?=null
    private var discoveryFeedPage=0
    private var discoveryMore=false
    private var discoveryTitle=""
    private var discoveryOffset=0
    private var liveSource:ModuleCandidate?=null
    private var liveChannels:List<ModuleDiscovery.Channel> = emptyList()
    private var liveFilter=""
    private var liveCategory="All"
    private var liveOffset=0
    private var livePlayingId:String?=null


    private val moduleIo=Executors.newSingleThreadExecutor()
    private var directEpisodePage=0
    private var catalogueRequest: UnityPolicy.Request?=null
    private var catalogueResult: TmdbMetadata.DiscoveryPage?=null
    private var catalogueStatus=""
    private var catalogueBusy=false
    private var catalogueWorkerBusy=false
    private var catalogueEpoch=0L
    private var catalogueGenre:String="popular"
    private var catalogueKind:String=""
    private var catalogueIndex=1
    private var catalogueOffset=0
    private val catalogueIo=Executors.newSingleThreadExecutor()
    private var profile: Profile? = null
    private var page="Home"
    private var renderedPage=""
    private var activeScroll:ScrollView?=null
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
    private val main=Handler(Looper.getMainLooper())
    private val updateTick=object:Runnable{override fun run(){updates.automaticCheck();if(!runtimeBusy&&!moduleBusy&&System.currentTimeMillis()-lastModuleCheck>=60*60*1000L)refreshModules();main.postDelayed(this,15*60*1000L)}}
    private val ink get()=Themes.current.backdrop; private val panel get()=Themes.current.panel
    private val colors=listOf(0xffcc3d51,0xff427ca0,0xff537d60,0xff956bca,0xffaf7736,0xff447e82).map{it.toInt()}
    private fun dp(v:Int)=(v*resources.displayMetrics.density+0.5f).toInt()
    private fun tr(en:String,de:String,tu:String):String=when(profile?.language ?: resources.configuration.locales[0].language){"de"->de;"tr"->tu;else->en}
    override fun onCreate(savedInstanceState:Bundle?){super.onCreate(savedInstanceState); store=Store(this);omega=OmegaStore(this);infinity=InfinityStore(this);metadataVault=MetadataVault(this);reports=DeveloperReports(this);artworkLoader=ArtworkLoader(this,metadataVault);runtimeProbe=RuntimeProbe(this);secondProbe=RuntimeProbe(this,true); modules=ModuleRepository(this); updates=UpdateCenter(this,{activityVisible&&page=="Updates"&&profile!=null&&!isFinishing&&!isDestroyed}){if(navLabelRefresh!=null)navLabelRefresh?.invoke() else updateShortcut?.apply{text=updateLabel()};if(profile!=null && (page=="Updates"||page=="Settings"&&settingsGroup==OmegaPolicy.Settings.SYSTEM))render()}; moduleList=modules.cached(); val prior=if(omega.resumeProfile())store.profiles().firstOrNull{it.id==omega.lastProfile()}else null; if(prior!=null)selectProfile(prior)else showProfiles(); refresh(false); refreshModules(); updates.automaticCheck()}
    override fun onResume(){super.onResume();activityVisible=true; if(::updates.isInitialized){updates.onResume();updates.automaticCheck();main.removeCallbacks(updateTick);main.postDelayed(updateTick,15*60*1000L)}; if(profile!=null && (selected!=null || page in listOf("Home","My List","ModuleTitle"))) render()}
    override fun onPause(){activityVisible=false;if(::updates.isInitialized)updates.onPause();homePreviewTask?.let{main.removeCallbacks(it)};homePreviewTask=null;main.removeCallbacks(updateTick);super.onPause()}
    override fun onTrimMemory(level:Int){super.onTrimMemory(level);if(::artworkLoader.isInitialized)artworkLoader.trimMemory(level>=android.content.ComponentCallbacks2.TRIM_MEMORY_RUNNING_LOW)}
    override fun onDestroy(){generation++;io.shutdownNow();catalogueIo.shutdownNow();artworkLoader.close();moduleIo.shutdownNow();reportIo.shutdownNow();publicIo.shutdownNow();runtimeProbe.destroy();secondProbe.destroy();updates.close();main.removeCallbacksAndMessages(null);super.onDestroy()}
    private fun experience()=OmegaPolicy.experience(Themes.current.id)
    private fun wall(p:Profile)=OmegaPolicy.poster(Themes.current.id,store.tvLayout(p.id).name)
    private fun cinematic(p:Profile)=OmegaPolicy.hero(Themes.current.id,store.tvLayout(p.id).name)
    private fun side(p:Profile)=store.sideNavigation(p.id)
    private fun rounded(color:Int,r:Int=experience().radius,stroke:Int=0)=GradientDrawable().apply{setColor(color);cornerRadius=dp(r).toFloat();if(stroke!=0)setStroke(dp(2),stroke)}
    private fun focusBg()=StateListDrawable().apply{
        val spec=experience();val t=Themes.current
        val focused=when(spec.focus){
            OmegaPolicy.Focus.GLOW->GradientDrawable(GradientDrawable.Orientation.TL_BR,intArrayOf(t.focus,t.panel)).apply{cornerRadius=dp(spec.radius).toFloat();setStroke(dp(2),Color.WHITE)}
            OmegaPolicy.Focus.BAR->android.graphics.drawable.LayerDrawable(arrayOf(rounded(t.focus,spec.radius,Color.WHITE),GradientDrawable().apply{setColor(t.accent)})).apply{setLayerGravity(1,Gravity.START or Gravity.FILL_VERTICAL);setLayerWidth(1,dp(4))}
            else->rounded(t.focus,spec.radius,Color.WHITE)
        }
        addState(intArrayOf(android.R.attr.state_focused),focused);addState(intArrayOf(),rounded(panel,spec.radius))
    }
    private fun premiumUi()=ExperiencePresentation.supported(Themes.current.id)
    private fun presentation()=ExperiencePresentation.spec(Themes.current.id)
    private fun themeLayout()=profile?.let{store.tvLayout(it.id)==TvDiscoveryPolicy.Layout.THEME}==true
    private fun railWidth(wide:Boolean=false):Int {
        val width=contentWidthDp();val sticky=homeStageHost!=null
        val baseline=if(wide){if(sticky)ImmersionPolicy.landscapeWidth(width,lowMemory) else if(lowMemory)180 else 220}else if(sticky)ImmersionPolicy.posterWidth(width,availableHeightDp(),lowMemory) else CinematicPresentation.posterWidth(width,lowMemory)
        return ExperiencePresentation.railWidth(Themes.current.id,baseline,width,lowMemory,sticky,themeLayout(),wide)
    }
    private fun themedGrid(wide:Boolean=false):TvDiscoveryPolicy.Grid {
        val width=contentWidthDp();val base=TvDiscoveryPolicy.grid(width,wide)
        if(!themeLayout())return base
        val columns=ExperiencePresentation.wallColumns(Themes.current.id,width,base.columns,wide)
        val card=(width.coerceAtLeast(200)/columns-12).coerceIn(80,if(wide)260 else 160)
        return TvDiscoveryPolicy.Grid(columns,card,if(wide)card*9/16 else card*3/2)
    }
    private fun heroTextSize(compact:Boolean)=if(compact)presentation().compactTitle.toFloat() else presentation().heroTitle.toFloat()
    private fun cinemaInk()=Themes.mix(ink,Color.BLACK,presentation().darken)
    private fun motionEnabled()=MotionPolicy.enabled(profile?.let{!store.reduceMotion(it.id)}==true,android.animation.ValueAnimator.areAnimatorsEnabled())
    private val motionEasing by lazy { android.view.animation.PathInterpolator(.2f,.75f,.25f,1f) }
    private fun motionCurve()=motionEasing
    private fun styleFocus(v:View,onFocused:(()->Unit)?=null,artCard:Boolean=false){v.setOnFocusChangeListener{view,focused->
        val spec=MotionPolicy.focus(focused,artCard,experience().focus==OmegaPolicy.Focus.LIFT,lowMemory,motionEnabled())
        view.animate().cancel()
        if(spec.millis>0)view.animate().scaleX(spec.scale).scaleY(spec.scale).setDuration(spec.millis).setInterpolator(motionCurve()).start()
        else{view.scaleX=1f;view.scaleY=1f}
        if(focused){view.requestRectangleOnScreen(android.graphics.Rect(0,0,view.width,view.height),false);onFocused?.invoke()}
    }}
    private fun artworkCardBg()=StateListDrawable().apply{
        addState(intArrayOf(android.R.attr.state_focused),rounded(Themes.mix(ink,Color.WHITE,.14f),presentation().radius,Color.WHITE))
        addState(intArrayOf(),rounded(Color.TRANSPARENT,presentation().radius))
    }
    private fun updateLabel()=if(updates.installationPending())"Update pending" else if(updates.isReady())"Install update" else if(updates.offer!=null)"Update available" else "Updates"
    private fun schedulePreview(card:View,choice:()->HeroChoice?){
        homePreviewTask?.let{main.removeCallbacks(it)};homePreviewTask=null
        if(page!="Home"||selected!=null||homePreview==null)return
        val task=Runnable{
            if(activityVisible&&card.isAttachedToWindow&&card.hasFocus()&&page=="Home"&&selected==null)choice()?.let{homePreview?.invoke(it)}
        }
        homePreviewTask=task;main.postDelayed(task,CinematicPresentation.focusDelay(lowMemory))
    }
    private fun bindHomeCard(card:View,m:ModuleCandidate?,item:ModuleResultDecoder.Media){
        if(!premiumUi())return
        card.background=artworkCardBg();card.setPadding(dp(3),dp(3),dp(3),dp(3))
        styleFocus(card,{
            schedulePreview(card){profile?.let{p->m?.takeIf{candidate->moduleList.any{it.id==candidate.id&&it.digest==candidate.digest&&modules.enabled(it)}}?.let{moduleChoice(p,it,item)}}}
        },true)
    }
    private fun horizontalRail(body:LinearLayout,cards:List<View>,w:Int,h:Int,railHeight:Int,margin:Int=4){
        val r=row();r.gravity=Gravity.TOP
        cards.forEach{r.add(it,w,h,margin)}
        cards.zipWithNext().forEach{(a,b)->a.nextFocusRightId=b.id;b.nextFocusLeftId=a.id}
        body.add(HorizontalScrollView(this).apply{isHorizontalScrollBarEnabled=false;isFocusable=false;descendantFocusability=ViewGroup.FOCUS_AFTER_DESCENDANTS;clipChildren=false;clipToPadding=false;addView(r)},-1,railHeight,0)
    }
    private fun text(s:String,size:Float=16f,bold:Boolean=false):TextView=TextView(this).apply{text=s;textSize=size;setTextColor(Color.WHITE);if(bold)setTypeface(Typeface.create(experience().font,Typeface.BOLD));gravity=Gravity.CENTER_VERTICAL}
    private fun col()=LinearLayout(this).apply{orientation=LinearLayout.VERTICAL}
    private fun row()=LinearLayout(this).apply{orientation=LinearLayout.HORIZONTAL;gravity=Gravity.CENTER_VERTICAL;clipChildren=false;clipToPadding=false}
    private fun button(s:String,action:()->Unit):TextView=TextView(this).apply{text=s;textSize=15f;setTextColor(Color.WHITE);gravity=Gravity.CENTER;setPadding(dp(18),dp(10),dp(18),dp(10));minHeight=dp(45);id=View.generateViewId();isFocusable=true;isClickable=true;background=focusBg();setOnClickListener{action()};styleFocus(this)}
    private fun LinearLayout.add(v:View,w:Int=-1,h:Int=-2,margin:Int=experience().spacing/2){addView(v,LinearLayout.LayoutParams(if(w<0)w else dp(w),if(h<0)h else dp(h)).apply{setMargins(dp(margin),dp(margin),dp(margin),dp(margin))})}
    private fun root():LinearLayout=col().apply{
        val dark=if(premiumUi())cinemaInk() else ink
        background=GradientDrawable(GradientDrawable.Orientation.TL_BR,intArrayOf(Themes.mix(dark,Themes.current.accent,if(premiumUi()) presentation().ambient else experience().tint*.38f),dark,dark))
        setPadding(dp(if(premiumUi())presentation().inset else 32),dp(if(premiumUi())14 else 20),dp(if(premiumUi())presentation().inset else 32),dp(if(premiumUi())14 else 20));clipChildren=false;clipToPadding=false
    }
    private fun immersive(){window.decorView.systemUiVisibility=View.SYSTEM_UI_FLAG_FULLSCREEN or View.SYSTEM_UI_FLAG_HIDE_NAVIGATION or View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY}
    private fun selectProfile(p:Profile){clearCatalogue();clearVision();homeScope=store.homeScope(p.id);homeGenreId=null;homeCategoryId=null;homeShelfId=null;homeShelfOffset=0;profile=p;omega.setLastProfile(p.id);page="Home";query="";searchKind="all";searchSource="all";railPage=0;settingsGroup=OmegaPolicy.Settings.EXPERIENCE;render()}
    private fun showProfiles(){clearCatalogue();clearVision();homePreviewTask?.let{main.removeCallbacks(it)};homePreview=null;homeStageHost=null;previewContext=null;previewKey=null;navLabelRefresh=null;navRailHost=null;navReturnView=null;navContent=null;updateShortcut=null;activeScroll=null;renderedPage="";LibrarySnapshot.clear();collectionId=null;collectionOffset=0;cancelModuleTask();publicGeneration++;publicBusy=false;publicResult=null;publicFavoritesOnly=false;searchReturnPage=null;homeShelves=emptyList();homeAttemptKey="";homeStatus="";moduleHit=null;moduleHits=emptyList();moduleChapters=emptyList();moduleSearchQuery="";moduleSearchDraft="";searchReport=emptyList();discoverySource=null;discoveryShelves=emptyList();discoveryCards=emptyList();discoveryFeedId=null;liveSource=null;liveChannels=emptyList();livePlayingId=null;plansOffset=0;queueOffset=0;profile=null;selected=null;Themes.select("signature");val base=root();base.gravity=Gravity.CENTER;val heading=Themes.header(this,large=true);base.add(heading,-2);base.add(text(tr("Who's watching?","Wer schaut gerade?","Kim izliyor?"),34f,true).apply{gravity=Gravity.CENTER});val rr=row();rr.gravity=Gravity.CENTER
        store.profiles().forEach{p->val card=col().apply{gravity=Gravity.CENTER;isFocusable=true;isClickable=true;id=View.generateViewId();background=artworkCardBg();contentDescription="Profile ${p.name}";setOnClickListener{selectProfile(p)};styleFocus(this)}
            val avatar=text(p.name.take(1).uppercase(java.util.Locale.ROOT),38f,true).apply{gravity=Gravity.CENTER;background=rounded(colors[Math.floorMod(p.color,colors.size)],20);setTextColor(Color.WHITE)};card.add(avatar,104,104,6);card.add(text(p.name,17f,true).apply{gravity=Gravity.CENTER;maxLines=1},124,34,2);rr.add(card,136,166,8)}
        if(store.profiles().size<8)rr.add(button(tr("+ Profile","+ Profil","+ Profil")){editName(null)},136,166,8)
        val hs=HorizontalScrollView(this).apply{isHorizontalScrollBarEnabled=false;addView(rr)};base.add(hs,-1);base.add(text(tr("Separate watch history and lists for everyone.","Eigene Merkliste und Verlauf für jedes Profil.","Her profil için ayrı liste ve geçmiş."),14f).apply{gravity=Gravity.CENTER});setContentView(base);immersive();rr.getChildAt(0)?.requestFocus()}
    private fun editName(p:Profile?){
        TvKeyboard.show(this,if(p==null)"New profile" else "Edit profile",p?.name.orEmpty(),30,"Save"){name->
            if(name.isBlank()){SignatureDialog.show(this,"Enter a name",choices=listOf(SignatureDialog.Choice("Try again"){editName(p)}))}
            else if(p==null&&store.profiles().size<8)selectProfile(store.addProfile(name))
            else if(p!=null&&store.profiles().any{it.id==p.id}){store.editProfile(p,name,p.language);profile=store.profiles().first{it.id==p.id};render()}
        }
    }
    private fun refresh(redraw:Boolean=true){val current=++generation;loading=true;status="";if(redraw&&profile!=null)render();val sources=store.sources();io.execute{val result=mutableListOf<Title>();val errors=mutableListOf<String>();sources.forEach{s->try{result+=Catalog.fetch(s)}catch(e:Exception){errors+="${s.name}: ${if(Network.gate.remaining(s.url)>0) "cooldown" else "unavailable"}"}};main.post{if(current!=generation||isFinishing||isDestroyed)return@post;loaded=result;loading=false;status=errors.joinToString(" • ");if(profile!=null&&selected==null&&page!="ModuleSearch")render()}}}
    private fun nav(base:LinearLayout,side:Boolean){
        val bar=if(side)col() else row()
        val premium=premiumUi()
        val compact=side&&premium
        val heading=if(compact)text("K",23f,true).apply{gravity=Gravity.CENTER;setTextColor(Themes.current.accent);contentDescription="Kinetiq"}else null
        if(side){
            if(heading!=null)bar.add(heading,-1,48,0)else bar.add(Themes.header(this,keepSignature=store.keepSignature(profile!!.id)), -1,48,0)
            bar.add(View(this).apply{setBackgroundColor(Themes.mix(ink,Color.WHITE,.13f))},-1,1,3)
        }else bar.add(Themes.header(this,keepSignature=store.keepSignature(profile!!.id)),190,46)
        val pages=listOf("Home" to tr("Home","Start","Ana sayfa"),"Search" to tr("Search","Suche","Ara"),"Movies" to tr("Movies","Filme","Filmler"),"Series" to tr("Series","Serien","Diziler"),"Anime" to "Anime","Live" to "Live","My List" to tr("My List","Meine Liste","Listem"),"Calendar" to tr("Calendar","Kalender","Takvim"),"Settings" to (tr("Settings","Einstellungen","Ayarlar")+if(updates.offer!=null)" •" else ""))
        val glyphs=mapOf("Home" to "⌂","Search" to "⌕","Movies" to "▣","Series" to "▤","Anime" to "◇","Live" to "◉","My List" to "+","Calendar" to "▦","Settings" to "⚙")
        val nodes=mutableListOf<View>();val labels=mutableListOf<Triple<TextView,String,()->String>>()
        fun addNav(v:TextView,active:Boolean=false,glyph:String="",label:()->String={v.text.toString()}){
            if(side){
                v.textSize=13f;v.gravity=Gravity.CENTER_VERTICAL;v.setPadding(dp(9),dp(2),dp(3),dp(2));v.minHeight=dp(31);v.maxLines=2
                if(premium){
                    v.background=StateListDrawable().apply{
                        addState(intArrayOf(android.R.attr.state_focused),rounded(Color.WHITE,presentation().radius))
                        addState(intArrayOf(),if(active)rounded(Themes.mix(cinemaInk(),Themes.current.accent,.20f),presentation().radius,Themes.current.accent) else rounded(Color.TRANSPARENT,presentation().radius))
                    }
                    v.setTextColor(android.content.res.ColorStateList(arrayOf(intArrayOf(android.R.attr.state_focused),intArrayOf()),intArrayOf(Color.BLACK,if(active)Color.WHITE else 0xffc4c6ce.toInt())))
                }
            }
            if(compact)labels.add(Triple(v,glyph,label))
            bar.add(v,if(side)-1 else -2,if(side)34 else 44,2);nodes.add(v)
        }
        pages.forEach{(key,label)->
            val active=page==key||(key=="Settings"&&page=="Appearance")||(key=="Home"&&page=="HomeShelf")||(key=="Search"&&page=="ModuleSearch")||(key=="Calendar"&&page=="PublicMetadata"&&publicMode!="discover")
            addNav(button(label){cancelModuleTask();moduleHit=null;selected=null;searchReturnPage=null;page=if(key=="Search")"ModuleSearch" else key;runtimeMessage="";if(key=="Search")moduleSearchSource="all";railPage=0;if(key=="Calendar")openPublic("airing")else render()}.apply{tag="focus:nav:$key";contentDescription=label;if(active)setTextColor(Themes.current.accent)},active,glyphs[key].orEmpty()){label}
        }
        updateShortcut=button(updateLabel()){cancelModuleTask();selected=null;moduleHit=null;page="Updates";render();if(updates.offer==null&&!updates.busy)updates.check()}.apply{tag="focus:nav:Updates"}
        addNav(updateShortcut!!,page=="Updates","↓"){updateLabel()}
        addNav(button(profile!!.name){showProfiles()}.apply{tag="focus:nav:Profile"},false,"◎"){profile?.name.orEmpty()}
        if(side){
            nodes.zipWithNext().forEach{(x,y)->x.nextFocusDownId=y.id;y.nextFocusUpId=x.id}
            val scroll=ScrollView(this).apply{isVerticalScrollBarEnabled=false;isFocusable=false;descendantFocusability=ViewGroup.FOCUS_AFTER_DESCENDANTS;addView(bar)}
            base.add(scroll,if(compact)-1 else 142,-1,0)
            if(compact){
                var expanded=false
                fun refresh(){
                    heading?.text=if(expanded)"KINETIQ" else "K";heading?.textSize=if(expanded)17f else 23f
                    labels.forEach{(v,glyph,label)->val name=label();v.contentDescription=name;v.text=if(expanded)"$glyph  $name" else glyph;v.textSize=if(expanded)13f else 20f;v.gravity=if(expanded)Gravity.CENTER_VERTICAL else Gravity.CENTER;v.setPadding(dp(if(expanded)9 else 0),0,dp(if(expanded)4 else 0),0)}
                }
                fun expand(value:Boolean){
                    if(expanded==value)return;expanded=value
                    base.layoutParams=base.layoutParams.apply{width=dp(ImmersionPolicy.navWidth(value))}
                    refresh()
                    val duration=MotionPolicy.navDuration(lowMemory,motionEnabled())
                    labels.forEach{(v,_,_)->v.animate().cancel();v.alpha=1f;if(duration>0&&value&&!v.hasFocus()){v.alpha=.65f;v.animate().alpha(1f).setDuration(duration).setInterpolator(motionCurve()).start()}}
                }
                navLabelRefresh={refresh()};refresh()
                base.addOnAttachStateChangeListener(object:View.OnAttachStateChangeListener{
                    private var observer:android.view.ViewTreeObserver?=null
                    private val listener=android.view.ViewTreeObserver.OnGlobalFocusChangeListener{old,new->
                        val enters=new!=null&&isDescendant(new,base)
                        if(enters&&old!=null&&!isDescendant(old,base)&&old.isAttachedToWindow)navReturnView=old
                        expand(enters)
                    }
                    override fun onViewAttachedToWindow(v:View){observer=v.viewTreeObserver;observer?.addOnGlobalFocusChangeListener(listener);expand(base.hasFocus())}
                    override fun onViewDetachedFromWindow(v:View){observer?.takeIf{it.isAlive}?.removeOnGlobalFocusChangeListener(listener);observer=null}
                })
            }
        }else base.add(HorizontalScrollView(this).apply{isHorizontalScrollBarEnabled=false;addView(bar)},-1,58,0)
    }
    private fun legacyNav(base:LinearLayout,side:Boolean){
        val bar=if(side)col() else row()
        if(side)bar.add(text("KINETIQ",17f,true).apply{setTextColor(Themes.current.accent);gravity=Gravity.CENTER},-1,40,2)
        else bar.add(Themes.header(this,keepSignature=store.keepSignature(profile!!.id)),190,46)
        val pages=listOf("Home" to tr("Home","Start","Ana sayfa"),"Search" to tr("Search","Suche","Ara"),"Movies" to tr("Movies","Filme","Filmler"),"Series" to tr("Series","Serien","Diziler"),"Anime" to "Anime","Live" to "Live","My List" to tr("My List","Meine Liste","Listem"),"Calendar" to tr("Calendar","Kalender","Takvim"),"Settings" to (tr("Settings","Einstellungen","Ayarlar")+if(updates.offer!=null)" •" else ""))
        val nodes=mutableListOf<View>()
        fun addNav(v:TextView){if(side){v.textSize=13f;v.setPadding(dp(6),dp(4),dp(6),dp(4));v.minHeight=dp(34);v.maxLines=2};bar.add(v,if(side)-1 else -2,if(side)38 else 44,2);nodes.add(v)}
        pages.forEach{(key,label)->addNav(button(label){cancelModuleTask();moduleHit=null;selected=null;searchReturnPage=null;page=if(key=="Search")"ModuleSearch" else key;runtimeMessage="";if(key=="Search")moduleSearchSource="all";railPage=0;if(key=="Calendar"){openPublic("airing")}else render()}.apply{tag="focus:nav:$key";if(page==key||(key=="Home"&&page=="HomeShelf")||(key=="Search"&&page=="ModuleSearch")||(key=="Calendar"&&page=="PublicMetadata"&&publicMode!="discover")){setTextColor(Themes.current.accent);if(side&&Themes.current.id=="cinema")background=StateListDrawable().apply{addState(intArrayOf(android.R.attr.state_focused),rounded(Themes.current.focus,4,Color.WHITE));addState(intArrayOf(),rounded(Themes.mix(ink,Themes.current.accent,.20f),4,Themes.current.accent))}}})}
        updateShortcut=button(updateLabel()){cancelModuleTask();selected=null;moduleHit=null;page="Updates";render();if(updates.offer==null&&!updates.busy)updates.check()};addNav(updateShortcut!!)
        addNav(button(profile!!.name){showProfiles()})
        if(side){nodes.zipWithNext().forEach{(x,y)->x.nextFocusDownId=y.id;y.nextFocusUpId=x.id};base.add(ScrollView(this).apply{isVerticalScrollBarEnabled=false;isFocusable=false;descendantFocusability=ViewGroup.FOCUS_AFTER_DESCENDANTS;addView(bar)},142,-1,0)}
        else base.add(HorizontalScrollView(this).apply{isHorizontalScrollBarEnabled=false;addView(bar)},-1,58,0)
    }
    private fun render(){
        val p=profile?:return
        homePreviewTask?.let{main.removeCallbacks(it)};homePreviewTask=null;homePreview=null;homeStageHost=null;navLabelRefresh=null;navRailHost=null;navReturnView=null;navContent=null
        val oldTag=currentFocus?.tag as? String;val oldPage=renderedPage;val oldScroll=activeScroll?.scrollY?:0
        val screenKey=selected?.let{"DirectTitle:${it.key}"}?:page
        renderedPage=screenKey;searchResultsBody=null;Themes.select(store.theme(p.id),store.rgb(p.id))
        val base=root();val side=side(p);val overlayNav=side&&premiumUi()
        val body=col().apply{descendantFocusability=ViewGroup.FOCUS_AFTER_DESCENDANTS}
        val scroll=ScrollView(this).apply{isFillViewport=true;isVerticalScrollBarEnabled=false;descendantFocusability=ViewGroup.FOCUS_AFTER_DESCENDANTS;isFocusable=false;addView(body)}
        val content=col().apply{clipChildren=false;clipToPadding=false}
        if(page=="Home"&&selected==null&&premiumUi()&&cinematic(p)&&ImmersionPolicy.stickyAllowed(contentWidthDp(),availableHeightDp())){
            homeStageHost=col().apply{visibility=View.GONE};content.addView(homeStageHost,LinearLayout.LayoutParams(-1,-2))
        }
        content.addView(scroll,LinearLayout.LayoutParams(-1,0,1f))
        if(overlayNav){
            val shell=FrameLayout(this);base.addView(shell,LinearLayout.LayoutParams(-1,-1))
            shell.addView(content,FrameLayout.LayoutParams(-1,-1).apply{leftMargin=dp(ImmersionPolicy.navWidth(false)+8)})
            val rail=col().apply{setBackgroundColor(cinemaInk());elevation=dp(8).toFloat()}
            shell.addView(rail,FrameLayout.LayoutParams(dp(ImmersionPolicy.navWidth(false)),-1,Gravity.START));navRailHost=rail;navContent=content;nav(rail,true)
        }else{
            if(side)base.orientation=LinearLayout.HORIZONTAL
            if(premiumUi())nav(base,side)else legacyNav(base,side)
            base.addView(content,if(side)LinearLayout.LayoutParams(0,-1,1f).apply{leftMargin=dp(12)} else LinearLayout.LayoutParams(-1,0,1f))
        }
        val pageMotion=MotionPolicy.pageDuration(lowMemory,motionEnabled())
        val animatePage=premiumUi()&&oldPage.isNotBlank()&&oldPage!=screenKey&&pageMotion>0
        if(animatePage){content.alpha=.86f;content.translationY=dp(4).toFloat()}
        setContentView(base);activeScroll=scroll;immersive()
        if(animatePage)content.animate().alpha(1f).translationY(0f).setDuration(pageMotion).setInterpolator(motionCurve()).start()
        scroll.post{
            if(activeScroll!==scroll)return@post
            if(oldPage==screenKey){
                scroll.scrollTo(0,oldScroll)
                if(oldTag?.startsWith("focus:")==true){
                    val restored=base.findViewWithTag<View>(oldTag)?.requestFocus()==true
                    if(!restored&&screenKey=="Appearance")base.findViewWithTag<View>("focus:appearance:${Themes.current.id}")?.requestFocus()
                    else if(!restored&&screenKey=="Home"&&oldTag.startsWith("focus:vision:"))base.findViewWithTag<View>("focus:vision:collection:${visionCollection?.id?:VisionPolicy.collections.first().id}")?.requestFocus()
                    else if(!restored&&screenKey in listOf("Movies","Series")&&oldTag.startsWith("focus:tmdb:"))base.findViewWithTag<View>("focus:tmdb:genre:$screenKey:$catalogueGenre")?.requestFocus()
                    else if(!restored&&screenKey.startsWith("DirectTitle:")&&oldTag.startsWith("focus:direct:"))body.getFocusables(View.FOCUS_FORWARD).firstOrNull{(it.tag as? String)?.startsWith("focus:direct:episode:")==true}?.requestFocus()
                }
            }
            else if(screenKey=="Home"){if(base.findViewWithTag<View>("focus:home:hero")?.requestFocus()!=true)base.findViewWithTag<View>("focus:home:provider")?.requestFocus()}
            else if(screenKey=="ModuleTitle")base.findViewWithTag<View>("focus:title:play")?.requestFocus()
            else if(screenKey=="Appearance")base.findViewWithTag<View>("focus:appearance:${Themes.current.id}")?.requestFocus()
            else if(screenKey=="Settings"&&oldPage=="Appearance")base.findViewWithTag<View>("focus:settings:appearance")?.requestFocus()
            else if(selected!=null)base.findViewWithTag<View>("focus:direct:play")?.requestFocus()
            else if(overlayNav&&screenKey!="ModuleSearch"&&screenKey!="Updates")content.getFocusables(View.FOCUS_FORWARD).firstOrNull{it.isClickable&&it.isShown}?.requestFocus()
        }
        if(selected!=null){details(body,selected!!);return}
        if(page=="Settings"){settings(body,p);return}
        if(page=="Appearance"){appearanceScreen(body,p);return}
        if(page=="Modules"){moduleScreen(body);return}
        if(page=="Updates"){updateScreen(body);if(oldPage!=page||oldTag==null||oldTag=="focus:update:primary")body.post{if(page=="Updates"&&activeScroll===scroll)(body.findViewWithTag<View>("focus:update:primary")?:body.findViewWithTag<View>("focus:update:diagnostics"))?.requestFocus()};return}
        if(page=="Reports"){reportScreen(body);return}
        if(page=="Credits"){creditsScreen(body);return}
        if(page=="ModuleSearch"){moduleSearchScreen(body,p);if(oldPage!=page)body.post{if(page=="ModuleSearch")body.findViewWithTag<View>("focus:search:input")?.requestFocus()};return}
        if(page=="ModuleTitle"){moduleTitleScreen(body,p);return}
        if(page=="Discovery"){discoveryScreen(body);return}
        if(page=="HomeShelf"){homeShelfScreen(body,p);return}
        if(page=="PublicMetadata"){publicScreen(body,p);return}
        if(page=="Insights"){insightsScreen(body,p);return}
        if(page=="WatchPlans"){watchPlansScreen(body,p);return}
        if(page=="UpNext"){queueScreen(body,p);return}
        if(page=="Collections"){collectionsScreen(body,p);return}
        if(page=="Live"){liveScreen(body,p);return}
        if(page=="Search"){body.add(button("Search Kinetiq Modules"){page="ModuleSearch";moduleHit=null;render()},-1,48);val r=row();val entry=button(query.ifBlank{"Search catalogues • OK to type"}){TvKeyboard.show(this,"Search direct catalogues",query,200,"Search"){query=it;railPage=0;render()}};r.addView(entry,LinearLayout.LayoutParams(0,dp(54),1f));r.add(button("Clear"){query="";railPage=0;render()},105,48);body.add(r);val filters=row();filters.add(button("Type: $searchKind"){SignatureDialog.show(this,"Content type",choices=listOf("all","movie","series","anime","live").map{v->SignatureDialog.Choice(v,searchKind==v){searchKind=v;railPage=0;render()}})},160,44);filters.add(button("Source: ${store.sources().firstOrNull{it.id==searchSource}?.name?:"All"}"){SignatureDialog.show(this,"Search source",choices=listOf(SignatureDialog.Choice("All sources",searchSource=="all"){searchSource="all";railPage=0;render()})+store.sources().map{v->SignatureDialog.Choice(v.name,searchSource==v.id){searchSource=v.id;railPage=0;render()}})},220,44);body.add(filters);if(query.isNotBlank())rail(body,tr("Search results","Suchergebnisse","Arama sonuçları"),loaded.filter{(it.name.contains(query,true)||it.summary.contains(query,true))&&(searchKind=="all"||it.kind==searchKind)&&(searchSource=="all"||it.source==searchSource)},true);return}
        if(loading)body.add(text(tr("Loading catalogues…","Kataloge werden geladen…","Kataloglar yükleniyor…"),16f));if(status.isNotBlank())body.add(text(status,13f).apply{setTextColor(0xffffba85.toInt())})
        when(page){"Home"->{cinemaHome(body,p)}
            "My List"->{if(premiumUi()){
                body.add(text("My List",34f,true));body.add(text("Your personal library • ${p.name}",14f));val actions=row();actions.add(button("Open TV library"){openOmegaLibrary(p)},-2,44);actions.add(button("Collections"){openCollections()},-2,44);actions.add(button("Up next (${omega.queue(p.id).size})"){page="UpNext";queueOffset=0;render()},-2,44);body.add(HorizontalScrollView(this).apply{isHorizontalScrollBarEnabled=false;addView(actions)},-1,54,0)
            }else{body.add(button("Open TV library"){openOmegaLibrary(p)},-1,48);body.add(button("Collections"){openCollections()},-1,46);body.add(button("Up next (${omega.queue(p.id).size})"){page="UpNext";queueOffset=0;render()},-1,46)};moduleLibrary(body,p,true);rail(body,tr("My List","Meine Liste","Listem"),loaded.filter{it.key in store.favorites(p.id)},true)}
            else->{if(page in listOf("Movies","Series","Anime"))categoryScreen(body,p,page) else rail(body,page,loaded.filter{it.kind==mapOf("Live" to "live")[page]},true)}}
    }
    private fun screenHeader(body:LinearLayout,kicker:String,title:String,subtitle:String){
        if(premiumUi())body.add(text(kicker.uppercase(java.util.Locale.ROOT),11f,true).apply{letterSpacing=.13f;setTextColor(Themes.current.accent)},-1,20,2)
        body.add(text(title,if(premiumUi())presentation().heroTitle.toFloat()-2f else 30f,true).apply{maxLines=2},-1,-2,2)
        if(subtitle.isNotBlank())body.add(text(subtitle,14f).apply{setTextColor(0xffc7c9d0.toInt())},-1,-2,2)
    }
    private fun primaryAction(v:TextView){
        if(!premiumUi())return
        v.setTextColor(Color.BLACK)
        v.background=StateListDrawable().apply{addState(intArrayOf(android.R.attr.state_focused),rounded(0xffeeeeee.toInt(),8,Themes.current.accent));addState(intArrayOf(),rounded(Color.WHITE,8))}
    }
    private fun clearCatalogue(){catalogueEpoch++;catalogueRequest=null;catalogueResult=null;catalogueStatus="";catalogueBusy=false;catalogueGenre="popular";catalogueKind="";catalogueIndex=1;catalogueOffset=0}
    private fun loadCatalogue(p:Profile,kind:String,genre:String,index:Int){
        if(catalogueWorkerBusy||catalogueBusy||profile?.id!=p.id||page!=kind||!metadataVault.hasToken())return
        val request=UnityPolicy.Request(p.id,kind,genre,index,++catalogueEpoch)
        if(!UnityPolicy.valid(request))return
        if(catalogueKind!=kind||catalogueGenre!=genre){catalogueResult=null;catalogueOffset=0;catalogueIndex=1}
        catalogueRequest=request;catalogueKind=kind;catalogueGenre=genre;catalogueBusy=true;catalogueWorkerBusy=true;catalogueStatus="Loading TMDB metadata…";render()
        catalogueIo.execute{
            val result=runCatching{TmdbMetadata.discover(request,requireNotNull(metadataVault.read()))}
            main.post{
                catalogueWorkerBusy=false
                if(isDestroyed||isFinishing)return@post
                if(!UnityPolicy.accepts(catalogueRequest,request,profile?.id)||!metadataVault.hasToken()){if(page in listOf("Movies","Series")&&selected==null)render();return@post}
                catalogueBusy=false
                result.onSuccess{catalogueResult=it;catalogueIndex=index;catalogueOffset=0;catalogueStatus=""}.onFailure{catalogueStatus="TMDB unavailable. Check your token or retry later."}
                if(page in listOf("Movies","Series")&&selected==null)render()
            }
        }
    }
    private fun categorySearch(kind:String,title:String){
        homeSearchOwner=profile?.id;homeSearchReturnFocus=currentFocus?.tag as? String;homeSearchReturnScroll=activeScroll?.scrollY?:0
        cancelModuleTask();moduleHit=null;selected=null;searchReturnPage=kind;moduleSearchSource="all";moduleSearchQuery=title.take(200);moduleSearchDraft=moduleSearchQuery;moduleHits=emptyList();searchReport=emptyList();moduleResultPage=0;page="ModuleSearch";runtimeMessage="";render();if(title.isNotBlank())searchModules()
    }
    private fun categoryScreen(body:LinearLayout,p:Profile,kind:String){
        val providers=moduleList.filter{modules.enabled(it)&&TelevisionContinuity.matchesCategory(it.category,kind)}
        val directKind=mapOf("Movies" to "movie","Series" to "series","Anime" to "anime")[kind]
        screenHeader(body,"DISCOVER",kind,"Explore stories, browse your sources and find your next watch.")
        val actions=row()
        actions.add(button("Browse providers"){discoveryKind=kind;discoverySource=null;discoveryShelves=emptyList();discoveryFeedId=null;page="Discovery";render();chooseDiscoveryProvider()}.apply{tag="focus:category:providers:$kind";primaryAction(this)},-2,46,3)
        actions.add(button("Search all sources"){categorySearch(kind,"")}.apply{tag="focus:category:search:$kind"},-2,46,3)
        if(kind=="Anime")actions.add(button("AniList discovery"){openPublic("discover")},-2,46,3)
        body.add(HorizontalScrollView(this).apply{isHorizontalScrollBarEnabled=false;isFocusable=false;addView(actions)},-1,56,0)
        if(kind!="Anime")tmdbCategory(body,p,kind)
        val direct=loaded.filter{it.kind==directKind}
        if(direct.isNotEmpty())rail(body,"From your catalogues",direct)
        body.add(text("Your providers",23f,true),-1,37,2)
        if(providers.isEmpty())body.add(text("No enabled providers in this category. Manage modules in Settings.",14f))
        else{
            val chips=row();providers.take(12).forEach{m->chips.add(button(m.id){discoveryKind=kind;page="Discovery";loadDiscovery(m)}.apply{tag="focus:category:provider:${m.id}";styleChip(this,false)},-2,44,3)}
            body.add(HorizontalScrollView(this).apply{isHorizontalScrollBarEnabled=false;isFocusable=false;addView(chips)},-1,54,0)
        }
    }
    private fun tmdbCategory(body:LinearLayout,p:Profile,kind:String){
        val genres=UnityPolicy.genres(kind)
        val chosen=genres.firstOrNull{it.key==catalogueGenre&&catalogueKind==kind}?:genres.first()
        body.add(text("Explore collections",23f,true),-1,38,2)
        if(!metadataVault.hasToken()){
            body.add(text("Movie and series discovery uses optional TMDB metadata, separate from your streaming sources.",14f))
            body.add(button("Configure TMDB"){tmdbSettings()}.apply{tag="focus:tmdb:configure"},-2,46,3);return
        }
        val tabs=row();genres.forEach{g->tabs.add(button(g.label){loadCatalogue(p,kind,g.key,1)}.apply{tag="focus:tmdb:genre:$kind:${g.key}";styleChip(this,g.key==chosen.key&&catalogueKind==kind)},-2,42,3)}
        body.add(HorizontalScrollView(this).apply{isHorizontalScrollBarEnabled=false;isFocusable=false;addView(tabs)},-1,50,0)
        if(catalogueKind!=kind){body.add(text(if(catalogueWorkerBusy)"Another collection is loading…" else "Choose a collection to load artwork and titles.",14f));return}
        if(catalogueStatus.isNotBlank())body.add(text(catalogueStatus,14f))
        val result=catalogueResult
        if(result==null){if(!catalogueWorkerBusy)body.add(button("Load ${chosen.label}"){loadCatalogue(p,kind,chosen.key,1)},-2,44);return}
        val hidden=SpoilerShield.protectExtras(store.spoilerDepth(p.id),false)
        val size=UnityPolicy.window(lowMemory);val items=result.titles.drop(catalogueOffset).take(size)
        val featured=items.firstOrNull()
        if(featured!=null&&premiumUi()){
            val width=contentWidthDp().coerceIn(240,1920);val height=stageHeight(width);val layer=FrameLayout(this);val stage=cinematicStage(layer)
            applyStagePalette(stage,chosen.tint)
            val info=col().apply{setPadding(dp(16),dp(8),dp(8),dp(8))}
            val name=text("",heroTextSize(height<245),true).apply{maxLines=2;ellipsize=android.text.TextUtils.TruncateAt.END;setTypeface(Typeface.create(presentation().heroFont,Typeface.BOLD))}
            val facts=text("",13f).apply{setTextColor(0xffc7c9d0.toInt())}
            val summary=text("",14f).apply{maxLines=if(height<245)1 else 2;ellipsize=android.text.TextUtils.TruncateAt.END}
            var current:TmdbMetadata.DiscoveryTitle=featured
            info.add(text("TMDB  /  ${chosen.label.uppercase(java.util.Locale.ROOT)}",11f,true).apply{letterSpacing=.1f;setTextColor(Themes.current.accent)},-1,22,0)
            info.add(name,-1,-2,0);info.add(facts,-1,-2,0);info.add(summary,-1,-2,2)
            info.add(button("Find in your sources"){categorySearch(kind,current.title)}.apply{tag="focus:tmdb:hero:$kind";primaryAction(this)},-2,45,2)
            stage.addView(info,FrameLayout.LayoutParams(dp(ExperiencePresentation.infoWidth(Themes.current.id,width)),-2,Gravity.START or Gravity.CENTER_VERTICAL));body.add(stage,-1,height,0)
            fun display(t:TmdbMetadata.DiscoveryTitle){current=t;name.text=t.title;facts.text=listOf(t.year,kind).filter{it.isNotBlank()}.joinToString("  •  ");summary.text=if(hidden)"Title information hidden by Spoiler Shield." else t.overview;val wide=!hidden&&t.backdrop.isNotBlank();heroArt(layer,Title("tmdb",kind+":"+t.id.toString()+if(wide)":backdrop" else ":poster",t.title,directKindFor(kind),"",if(wide)t.backdrop else t.poster,emptyList()),wide,width,height)}
            display(featured)
            tmdbCards(body,kind,items){t->if(current.id!=t.id&&stage.isAttachedToWindow&&page==kind)display(t)}
        }else tmdbCards(body,kind,items,null)
        if(items.isEmpty())body.add(text("No matching metadata titles returned.",14f))
        val pager=row()
        if(!catalogueWorkerBusy){
            if(catalogueOffset>0)pager.add(button("Previous titles"){catalogueOffset=(catalogueOffset-size).coerceAtLeast(0);render()}.apply{tag="focus:tmdb:previous"},-2,44)
            else if(catalogueIndex>1)pager.add(button("Previous page"){loadCatalogue(p,kind,chosen.key,catalogueIndex-1)}.apply{tag="focus:tmdb:previous"},-2,44)
            if(catalogueOffset+size<result.titles.size)pager.add(button("More titles"){catalogueOffset+=size;render()}.apply{tag="focus:tmdb:next"},-2,44)
            else if(UnityPolicy.nextPage(catalogueIndex,result.pages)!=null)pager.add(button("Next page"){loadCatalogue(p,kind,chosen.key,catalogueIndex+1)}.apply{tag="focus:tmdb:next"},-2,44)
        }
        body.add(pager);body.add(text("This product uses the TMDB API but is not endorsed or certified by TMDB. Titles are metadata only; availability depends on your sources.",12f))
    }
    private fun directKindFor(kind:String)=if(kind=="Movies")"movie" else "series"
    private fun tmdbCards(body:LinearLayout,kind:String,items:List<TmdbMetadata.DiscoveryTitle>,preview:((TmdbMetadata.DiscoveryTitle)->Unit)?){
        val w=railWidth();val h=w*3/2
        var pending:Runnable?=null
        val cards=items.map{t->val card=col().apply{id=View.generateViewId();isFocusable=true;isClickable=true;clipToOutline=true;background=artworkCardBg();tag="focus:tmdb:$kind:${t.id}";contentDescription=t.title;setPadding(dp(3),dp(3),dp(3),dp(3));setOnClickListener{categorySearch(kind,t.title)}}
            styleFocus(card,{
                pending?.let{main.removeCallbacks(it)}
                if(preview!=null){val task=Runnable{if(activityVisible&&card.isAttachedToWindow&&card.hasFocus()&&page==kind)preview(t)};pending=task;main.postDelayed(task,CinematicPresentation.focusDelay(lowMemory))}
            },true)
            card.add(art(Title("tmdb",kind+":"+t.id.toString(),t.title,directKindFor(kind),"",t.poster,emptyList()),w,h).apply{scaleType=ImageView.ScaleType.FIT_CENTER},w,h,0)
            card.add(text(t.title,14f,true).apply{maxLines=2;ellipsize=android.text.TextUtils.TruncateAt.END},w,39,1);card.add(text(t.year,12f),w,18,0);card
        }
        if(cards.isNotEmpty())horizontalRail(body,cards,w+8,h+66,h+76)
    }
    private fun selectedHomeProvider(p:Profile)=moduleList.firstOrNull{it.id==store.homeProvider(p.id)&&modules.enabled(it)&&!it.category.contains("live",true)}
    private fun homeKey(p:Profile,m:ModuleCandidate)="${p.id}:${m.id}:${m.digest}"
    private fun validHomeShelves(p:Profile,m:ModuleCandidate)=if(homeAttemptKey==homeKey(p,m))homeShelves else emptyList()
    private fun homeVisible(p:Profile,m:ModuleCandidate)=validHomeShelves(p,m).filter{(homeCategoryId==null||it.id==homeCategoryId)&&CinemaHomePolicy.genreMatches(it.id,it.title,it.feedId,CinemaHomePolicy.genre(homeGenreId))}.mapNotNull{sh->
        val cards=CinemaHomePolicy.visibleCards(homeScope,sh.title,sh.cards){it.badge};if(cards.isEmpty())null else sh.copy(cards=cards)
    }
    private fun pickHomeProvider(p:Profile){
        val id=store.homeProvider(p.id);val choices=moduleList.filter{modules.enabled(it)&&!it.category.contains("live",true)}
        SignatureDialog.show(this,"Choose your source","Home follows one approved provider, just like Kinetiq on iOS.",listOf(SignatureDialog.Choice("Personal library / direct catalogues",id.isBlank()){setHomeProvider(p,"")})+choices.map{m->SignatureDialog.Choice(m.id,m.id==id){setHomeProvider(p,m.id)}}+SignatureDialog.Choice("Manage modules"){cancelModuleTask();page="Modules";render()})
    }
    private fun setHomeProvider(p:Profile,id:String){
        if(profile?.id!=p.id)return;cancelModuleTask();store.setHomeProvider(p.id,id);homeShelves=emptyList();homeAttemptKey="";homeStatus="";homeCategoryId=null;homeGenreId=null;homeShelfId=null;homeShelfOffset=0;homeScope=CinemaHomePolicy.Scope.FOR_YOU;store.setHomeScope(p.id,homeScope);page="Home";render()
    }
    private fun homeSearch(source:String="all",initialQuery:String=""){homeSearchOwner=profile?.id;homeSearchReturnFocus=currentFocus?.tag as? String;homeSearchReturnScroll=activeScroll?.scrollY?:0;cancelModuleTask();moduleResultPage=0;selected=null;moduleHit=null;moduleSearchSource=source;moduleSearchDraft=initialQuery;moduleSearchQuery=initialQuery;moduleHits=emptyList();searchReport=emptyList();runtimeMessage="";searchReturnPage="Home";page="ModuleSearch";render();if(initialQuery.isNotBlank())searchModules()}
    private fun cinemaHome(body:LinearLayout,p:Profile){
        val m=selectedHomeProvider(p);val id=store.homeProvider(p.id)
        val toolbar=row();toolbar.addView(button("${m?.id?:if(id.isBlank())"Your library" else "Source unavailable"}  ▾"){pickHomeProvider(p)}.apply{tag="focus:home:provider";gravity=Gravity.CENTER_VERTICAL;maxLines=1;ellipsize=android.text.TextUtils.TruncateAt.END},LinearLayout.LayoutParams(0,dp(48),1f));toolbar.add(button("Search"){homeSearch()},-2,46,3);if(premiumUi()&&contentWidthDp()>=600)toolbar.add(button("Discover"){homeScope=CinemaHomePolicy.Scope.EXPLORE;store.setHomeScope(p.id,homeScope);homeCategoryId=null;homeGenreId=null;render()},-2,46,3);toolbar.add(button("Video / Live"){SignatureDialog.show(this,"Media mode",choices=listOf(SignatureDialog.Choice("Video",true){},SignatureDialog.Choice("Live TV"){cancelModuleTask();page="Live";render()}))},-2,46,3);body.add(toolbar,-1,54,0)
        val scopes=row();CinemaHomePolicy.Scope.entries.forEach{scope->scopes.add(button(scope.label){homeScope=scope;store.setHomeScope(p.id,scope);homeCategoryId=null;homeGenreId=null;render()}.apply{tag="focus:home:scope:${scope.name}";styleChip(this,homeScope==scope);if(!premiumUi()&&homeScope==scope)setTextColor(Themes.current.accent)},-2,38,3)};body.add(HorizontalScrollView(this).apply{isHorizontalScrollBarEnabled=false;addView(scopes)},-1,50,0)
        val allSaved=store.moduleTitles(p.id);val fav=store.favorites(p.id);val progress=store.titleProgress(p.id)
        fun key(hit:Pair<String,ModuleResultDecoder.Media>)=Policy.key(hit.first,hit.second.id,"")
        fun latest(hit:Pair<String,ModuleResultDecoder.Media>)=progress[key(hit)]?:store.lastModuleEpisode(p.id,hit.first,hit.second.id)?.let{store.progress(p.id,Policy.key(hit.first,hit.second.id,it))}
        val continues=allSaved.filter{latest(it)?.let{pr->pr.position>0&&!pr.completed}==true}.sortedByDescending{latest(it)?.updated?:0}
        val favorites=allSaved.filter{key(it) in fav}.sortedByDescending{store.favoriteRevision(p.id,key(it))}
        val recent=allSaved.filter{latest(it)!=null}.sortedByDescending{latest(it)?.updated?:0}
        val shelves=if(m!=null)homeVisible(p,m) else emptyList()
        if(premiumUi()&&cinematic(p)){
            val collection=visionCollection?.takeIf{homeScope==CinemaHomePolicy.Scope.EXPLORE}
            val metadataChoices=collection?.let{c->visionVisible(c).drop(visionOffset).take(VisionPolicy.pageSize(lowMemory)).map{visionChoice(p,c,it)}}.orEmpty()
            val context=ImmersionPolicy.Context(p.id,id,m?.digest.orEmpty(),homeScope.name,homeGenreId.orEmpty(),homeCategoryId.orEmpty()+"|"+collection?.id.orEmpty())
            val personal=if(homeScope==CinemaHomePolicy.Scope.FOR_YOU)(continues.take(CinemaHomePolicy.pageSize(lowMemory))+favorites.take(CinemaHomePolicy.pageSize(lowMemory))+CinemaHomePolicy.recent(recent,continues,favorites,::key).take(CinemaHomePolicy.pageSize(lowMemory))).distinctBy{key(it)} else emptyList()
            val savedChoices=personal.mapNotNull{hit->moduleList.firstOrNull{it.id==hit.first&&modules.enabled(it)}?.let{moduleChoice(p,it,hit.second)}}
            val choices=if(m!=null)shelves.take(if(lowMemory)4 else 8).flatMap{sh->sh.cards.take(CinemaHomePolicy.pageSize(lowMemory))}.distinctBy{it.id}.map{moduleChoice(p,m,it)} else {
                val direct=loaded.filter{ImmersionPolicy.directVisible(homeScope.name,it.kind)}
                val personalDirect=if(homeScope==CinemaHomePolicy.Scope.FOR_YOU){
                    val playing=direct.filter{t->t.episodes.any{e->store.progress(p.id,t.episodeKey(e))?.let{it.position>0&&!it.completed}==true}}.sortedByDescending{t->t.episodes.maxOfOrNull{e->store.progress(p.id,t.episodeKey(e))?.updated?:0}?:0}.take(18)
                    playing+direct.filter{it.key in fav}.take(18)
                }else emptyList()
                (personalDirect+direct.groupBy{it.kind}.values.flatMap{it.take(18)}).distinctBy{it.key}.map{directChoice(p,it)}
            }
            val initial=metadataChoices.firstOrNull()?:collection?.let{visionEmptyChoice(p,it)}?:if(m!=null)choices.firstOrNull()?:savedChoices.firstOrNull{it.source==m.id}?:moduleChoice(p,m,null) else savedChoices.firstOrNull()?:choices.firstOrNull()?:emptyChoice(p)
            val candidates=(choices+savedChoices+metadataChoices+initial).distinctBy{it.key}
            val restore=ImmersionPolicy.restoreKey(previewContext,context,previewKey,candidates.map{it.key})
            previewContext=context
            premiumHomeHero(body,p,candidates.firstOrNull{it.key==restore}?:initial)
        }
        if(homeScope==CinemaHomePolicy.Scope.EXPLORE&&premiumUi())visionRail(body,p)
        if(m!=null){
            val sourceShelves=validHomeShelves(p,m)
            if(homeScope==CinemaHomePolicy.Scope.EXPLORE){val filters=row();filters.add(button("Genre: ${CinemaHomePolicy.genre(homeGenreId)?.title?:"All"}"){SignatureDialog.show(this,"Explore genres","Matches real provider shelf labels. Other genres can be explored via AniList.",listOf(SignatureDialog.Choice("All genres",homeGenreId==null){homeGenreId=null;render()})+CinemaHomePolicy.genres.map{g->SignatureDialog.Choice(g.title,homeGenreId==g.id){homeGenreId=g.id;homeCategoryId=null;render()}})},-2,42,3);filters.add(button("Category: ${sourceShelves.firstOrNull{it.id==homeCategoryId}?.title?:"All"}"){SignatureDialog.show(this,"Provider categories",choices=listOf(SignatureDialog.Choice("All categories",homeCategoryId==null){homeCategoryId=null;render()})+sourceShelves.map{sh->SignatureDialog.Choice(sh.title,homeCategoryId==sh.id){homeCategoryId=sh.id;homeGenreId=null;render()}})},-2,42,3);filters.add(button("Anime discovery"){openPublic("discover")},-2,42,3);body.add(HorizontalScrollView(this).apply{isHorizontalScrollBarEnabled=false;addView(filters)},-1,50,0)}
            val featured=CinemaHomePolicy.featured(shelves.mapNotNull{it.cards.firstOrNull()},homeScope,homeGenreId!=null||homeCategoryId!=null,continues.filter{it.first==m.id}.map{it.second},favorites.filter{it.first==m.id}.map{it.second},recent.filter{it.first==m.id}.map{it.second})
            if(cinematic(p)&&!premiumUi())legacyCinemaHero(body,p,m,featured)
            if(homeAttemptKey!=homeKey(p,m)&&!runtimeBusy&&!moduleBusy)body.post{if(page=="Home"&&profile?.id==p.id&&selectedHomeProvider(p)?.let{homeKey(p,it)}==homeKey(p,m)&&homeAttemptKey!=homeKey(p,m)&&!runtimeBusy&&!moduleBusy&&!isDestroyed)loadHomeCatalogue(p,m)}
        }else if(cinematic(p)&&!premiumUi()&&homeScope==CinemaHomePolicy.Scope.FOR_YOU){
            if(loaded.isNotEmpty())hero(body,loaded.first()) else {val intro=col();intro.setPadding(dp(18),dp(15),dp(18),dp(15));intro.background=GradientDrawable(GradientDrawable.Orientation.TL_BR,intArrayOf(Themes.mix(ink,Themes.current.accent,.24f),ink));intro.add(text("YOUR MEDIA UNIVERSE",13f,true).apply{setTextColor(Themes.current.accent)});intro.add(text("Find your next story.",32f,true));intro.add(text("Choose a provider to bring its catalogue to Home.",16f));intro.add(button("Choose a source"){pickHomeProvider(p)},220,48);body.add(intro,-1,-2,2)}
        }
        if(homeScope==CinemaHomePolicy.Scope.FOR_YOU){
            fun saved(label:String,items:List<Pair<String,ModuleResultDecoder.Media>>){if(items.isEmpty())return;body.add(text(label,presentation().sectionTitle.toFloat(),true),-1,36);homeSavedRail(body,items.take(CinemaHomePolicy.pageSize(lowMemory)),progress,label)}
            saved("Continue watching",continues);saved("My List",favorites);saved("Recently watched",CinemaHomePolicy.recent(recent,continues,favorites,::key))
        }
        if(m!=null){
            if(shelves.isEmpty()){
                body.add(text(if(homeLoading)"Loading ${m.id}…" else if(validHomeShelves(p,m).isEmpty())homeStatus.ifBlank{"Waiting for ${m.id} catalogue…"} else "No provider shelves match this filter.",15f))
                if(!homeLoading&&homeAttemptKey==homeKey(p,m)){val discovery=row();discovery.add(button("Search this source"){homeSearch(m.id)},-2,44);discovery.add(button("Discover anime by genre"){openPublic("discover")},-2,44);body.add(discovery)}
            }
            if(shelves.isEmpty()&&!homeLoading&&homeAttemptKey==homeKey(p,m)&&homeScope==CinemaHomePolicy.Scope.EXPLORE){CinemaHomePolicy.genre(homeGenreId)?.let{genre->body.add(button("Find ${genre.title} example titles"){SignatureDialog.show(this,"Search ${genre.title}","Curated example searches from iOS, not a genre index. Results come from ${m.id}.",genre.examples.map{example->SignatureDialog.Choice(example){homeSearch(m.id,example)}})},-1,46)}}
            shelves.take(if(lowMemory)4 else 8).forEach{sh->
                val heading=row();heading.addView(text(sh.title,presentation().sectionTitle.toFloat(),true).apply{maxLines=1;ellipsize=android.text.TextUtils.TruncateAt.END},LinearLayout.LayoutParams(0,dp(39),1f));heading.add(button("View all  ›"){homeShelfReturnFocus=currentFocus?.tag as? String;homeShelfReturnScroll=activeScroll?.scrollY?:0;homeShelfId=sh.id;homeShelfOffset=0;page="HomeShelf";render()}.apply{tag="focus:home:shelf:${sh.id}"},-2,40,2);body.add(heading,-1,44,0)
                posterRow(body,m,sh.cards.take(CinemaHomePolicy.pageSize(lowMemory)),sh.style,sh.id)
            }
            val actions=row();actions.add(button("Search ${m.id}"){homeSearch(m.id)},-2,44);actions.add(button("Refresh catalogue"){if(!runtimeBusy&&!moduleBusy){homeAttemptKey="";loadHomeCatalogue(p,m)}},-2,44);body.add(HorizontalScrollView(this).apply{isHorizontalScrollBarEnabled=false;addView(actions)},-1,54,0)
        }else if(loaded.isNotEmpty()){
            if(homeScope==CinemaHomePolicy.Scope.FOR_YOU){val cont=loaded.filter{t->t.episodes.any{e->store.progress(p.id,t.episodeKey(e))?.let{it.position>0&&!it.completed}==true}}.sortedByDescending{t->t.episodes.maxOfOrNull{e->store.progress(p.id,t.episodeKey(e))?.updated?:0}?:0};rail(body,"Continue watching · Direct",cont);rail(body,"My List · Direct",loaded.filter{it.key in fav})}
            if(homeScope in listOf(CinemaHomePolicy.Scope.FOR_YOU,CinemaHomePolicy.Scope.EXPLORE,CinemaHomePolicy.Scope.MOVIES))rail(body,"Movies",loaded.filter{it.kind=="movie"})
            if(homeScope in listOf(CinemaHomePolicy.Scope.FOR_YOU,CinemaHomePolicy.Scope.EXPLORE,CinemaHomePolicy.Scope.SHOWS)){rail(body,"Series",loaded.filter{it.kind=="series"});rail(body,"Anime",loaded.filter{it.kind=="anime"})}
            if(homeScope==CinemaHomePolicy.Scope.FOR_YOU||homeScope==CinemaHomePolicy.Scope.EXPLORE)rail(body,"Live TV · Direct",loaded.filter{it.kind=="live"})
            if(homeScope==CinemaHomePolicy.Scope.NEW_HOT)body.add(text("No source-supplied New & Hot rankings available.",15f))
        }
        val shortcuts=row();shortcuts.add(button("My Library"){openOmegaLibrary(p)},-2,44);shortcuts.add(button("Collections"){openCollections()},-2,44);shortcuts.add(button("Up next (${omega.queue(p.id).size})"){page="UpNext";queueOffset=0;render()},-2,44);shortcuts.add(button("Watch plans"){page="WatchPlans";plansOffset=0;render()},-2,44);shortcuts.add(button("Calendar"){openPublic("airing")},-2,44);shortcuts.add(button("Discover anime"){openPublic("discover")},-2,44);shortcuts.add(button("All provider catalogues"){cancelModuleTask();page="Discovery";discoveryKind="All";moduleHit=null;runtimeMessage="";render()},-2,44);shortcuts.add(button("Layout"){chooseLayout(p)},-2,44);body.add(HorizontalScrollView(this).apply{isHorizontalScrollBarEnabled=false;addView(shortcuts)},-1,54,0)
        if(m==null&&loaded.isEmpty())body.add(button("Add direct catalogue"){addSource()},-1,46)
    }
    private fun stageHeight(width:Int)=CinematicPresentation.heroHeight(width,(resources.displayMetrics.heightPixels/resources.displayMetrics.density).toInt(),lowMemory)
    private fun heroArt(layer:FrameLayout,t:Title?,backdrop:Boolean,width:Int,height:Int){
        // Every replacement owns its callback; rapid focus changes cannot revive earlier art.
        val ticket=Any();layer.tag=ticket
        val duration=MotionPolicy.heroDuration(lowMemory,motionEnabled())
        val allowMetadata=!backdrop&&t?.moduleOrigin=="module"
        val previous=(if(layer.childCount>0)layer.getChildAt(layer.childCount-1) as? ImageView else null)?.takeIf{duration>0&&it.drawable!=null&&it.alpha>.05f}
        for(i in layer.childCount-1 downTo 0){val child=layer.getChildAt(i);child.animate().cancel();if(child!==previous)layer.removeViewAt(i)}
        if(t==null||t.art.isBlank()&&!allowMetadata){layer.removeAllViews();return}
        val artWidth=if(backdrop)width else (height*.68f).toInt().coerceAtLeast(90)
        val image=art(t,artWidth,height,allowMetadata,false,false,true){ready->
            if(layer.tag===ticket&&ready&&layer.childCount>0){
                val incoming=layer.getChildAt(layer.childCount-1)
                if(duration>0){incoming.animate().cancel();incoming.animate().alpha(1f).setDuration(duration).setInterpolator(motionCurve()).start()}
                else incoming.alpha=1f
            }
        }
        image.scaleType=if(backdrop)ImageView.ScaleType.CENTER_CROP else ImageView.ScaleType.FIT_CENTER
        image.alpha=if(duration>0)0f else 1f
        layer.addView(image,FrameLayout.LayoutParams(if(backdrop)-1 else dp(artWidth),-1,Gravity.END or Gravity.CENTER_VERTICAL))
        if(previous!=null){
            previous.animate().alpha(0f).setDuration(duration).setInterpolator(motionCurve()).withEndAction{if(previous.parent===layer&&layer.tag===ticket)layer.removeView(previous)}.start()
            // Bound retained art even if an animator is cancelled by the system.
            layer.postDelayed({if(layer.tag===ticket&&previous.parent===layer)layer.removeView(previous)},duration+40L)
        }
    }
    private fun cinematicStage(layer:FrameLayout):FrameLayout=FrameLayout(this).apply{
        addView(layer,FrameLayout.LayoutParams(-1,-1))
        addView(View(this@MainActivity),FrameLayout.LayoutParams(-1,-1))
        addView(View(this@MainActivity),FrameLayout.LayoutParams(-1,-1))
        applyStagePalette(this,null)
    }
    private fun applyStagePalette(stage:FrameLayout,tint:Int?){
        val dark=cinemaInk();val base=if(tint==null)dark else Themes.mix(dark,tint,.14f)
        stage.background=GradientDrawable(GradientDrawable.Orientation.TL_BR,intArrayOf(Themes.mix(base,tint?:Themes.current.accent,.24f),dark))
        stage.getChildAt(1).background=GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT,intArrayOf(base,base,Color.argb(205,Color.red(base),Color.green(base),Color.blue(base)),Color.TRANSPARENT))
        stage.getChildAt(2).background=GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM,intArrayOf(Color.TRANSPARENT,Color.TRANSPARENT,dark))
    }
    private fun availableHeightDp()=(resources.displayMetrics.heightPixels/resources.displayMetrics.density).toInt()-(if(premiumUi())28 else 40)-(if(profile?.let{side(it)}==true)0 else 58)
    private fun moduleChoice(p:Profile,m:ModuleCandidate,item:ModuleResultDecoder.Media?):HeroChoice{
        val key=Policy.key(m.id,item?.id.orEmpty(),"")
        val hidden=SpoilerShield.protectExtras(store.spoilerDepth(p.id),false)
        val wide=!hidden&&item?.backdrop?.isNotBlank()==true
        val artTitle=item?.let{Title(m.id,it.id+(if(wide)":backdrop" else ""),it.title,if(m.category.contains("anime",true))"anime" else "series","",if(wide)it.backdrop else it.artwork,emptyList(),"module")}
        val description=if(item==null)"Explore the catalogue or search for a title." else if(hidden)"Title information hidden by Spoiler Shield." else item.synopsis
        return HeroChoice(key,m.id,item?.title?:m.id,listOf(item?.year.orEmpty(),item?.badge.orEmpty()).filter{it.isNotBlank()}.joinToString("  •  "),description,artTitle,wide,if(item==null)"Search source" else "▶  View title",{if(item==null)homeSearch(m.id)else openModule(m.id to item)},favorite=item?.let{entry->{if(profile?.id==p.id&&moduleList.any{it.id==m.id&&it.digest==m.digest&&modules.enabled(it)}){store.rememberModule(p.id,m.id,entry);store.toggleFavorite(p.id,key);render()}}},browse=if(item==null){{page="Discovery";discoveryKind="All";loadDiscovery(m)}}else null)
    }
    private fun directChoice(p:Profile,t:Title):HeroChoice=HeroChoice(t.key,t.source,t.name,t.kind.uppercase(),if(SpoilerShield.protectExtras(store.spoilerDepth(p.id),false))"Title information hidden by Spoiler Shield." else t.summary,t,false,"▶  View title",{open(t)},{if(profile?.id==p.id){store.toggleFavorite(p.id,t.key);render()}})
    private fun emptyChoice(p:Profile)=HeroChoice("empty:${p.id}","KINETIQ","Find your next story.","YOUR MEDIA UNIVERSE","Choose a provider to bring its catalogue to Home.",null,false,"Choose a source",{pickHomeProvider(p)})
    private fun premiumHomeHero(body:LinearLayout,p:Profile,initial:HeroChoice){
        val width=contentWidthDp().coerceIn(240,1920)
        val host=homeStageHost;val height=if(host!=null)ImmersionPolicy.stickyHeight(availableHeightDp(),lowMemory) else stageHeight(width)
        val artwork=FrameLayout(this);val stage=cinematicStage(artwork)
        val info=col();info.setPadding(dp(14),dp(4),dp(8),dp(4))
        var current=initial;var activeKey:String?=null
        val compact=height<230
        val eyebrow=text("",11f,true).apply{setTextColor(Themes.current.accent);letterSpacing=.10f;maxLines=1;ellipsize=android.text.TextUtils.TruncateAt.END}
        val name=text("",heroTextSize(compact),true).apply{maxLines=if(height<190)1 else 2;ellipsize=android.text.TextUtils.TruncateAt.END;setTypeface(Typeface.create(presentation().heroFont,Typeface.BOLD))}
        val facts=text("",12f,true).apply{maxLines=1;setTextColor(0xffc7c9d0.toInt())}
        val description=text("",13f).apply{maxLines=if(compact)1 else 2;ellipsize=android.text.TextUtils.TruncateAt.END;setTextColor(0xffe1e2e7.toInt())}
        info.add(eyebrow,-1,18,0);info.add(name,-1,-2,0);info.add(facts,-1,-2,0);info.add(description,-1,-2,1)
        val actions=row()
        val primary=button(initial.primaryLabel){current.primary()}.apply{tag="focus:home:hero";setTextColor(Color.BLACK);textSize=13f;setPadding(dp(6),0,dp(6),0);background=StateListDrawable().apply{addState(intArrayOf(android.R.attr.state_focused),rounded(0xffdddddd.toInt(),presentation().radius,Themes.current.accent));addState(intArrayOf(),rounded(Color.WHITE,presentation().radius))}}
        val favorite=button("+ My List"){(current.favorite?:current.browse)?.invoke()}.apply{tag="focus:home:favorite";textSize=13f;setPadding(dp(4),0,dp(4),0)}
        actions.addView(primary,LinearLayout.LayoutParams(0,dp(42),1.6f));actions.addView(favorite,LinearLayout.LayoutParams(0,dp(42),1f).apply{leftMargin=dp(8)})
        info.add(actions,-1,46,0)
        stage.addView(info,FrameLayout.LayoutParams(dp(ExperiencePresentation.infoWidth(Themes.current.id,width)),-2,Gravity.START or Gravity.CENTER_VERTICAL))
        fun display(choice:HeroChoice){
            if(activeKey==choice.key)return
            activeKey=choice.key;current=choice;previewKey=choice.key
            applyStagePalette(stage,choice.tint);eyebrow.setTextColor(choice.tint?.let{Themes.mix(it,Color.WHITE,.45f)}?:Themes.current.accent)
            eyebrow.text=if(choice.metadataOnly)"ANILIST  /  DISCOVERY" else if(choice.source=="KINETIQ")"KINETIQ" else if(choice.artwork?.moduleOrigin=="module"||choice.browse!=null)"ON ${choice.source.uppercase(java.util.Locale.ROOT)}" else "FEATURED"
            name.text=choice.name;facts.text=choice.facts;facts.visibility=if(choice.facts.isBlank()||height<175)View.GONE else View.VISIBLE
            description.text=choice.synopsis;description.visibility=if(choice.synopsis.isBlank()||height<175)View.GONE else View.VISIBLE
            primary.text=choice.primaryLabel;favorite.visibility=if(choice.favorite==null&&choice.browse==null)View.GONE else View.VISIBLE;favorite.text=if(choice.browse!=null)"Browse source" else if(choice.key in store.favorites(p.id))"✓ My List" else "+ My List"
            heroArt(artwork,choice.artwork,choice.wide,width,height)
        }
        display(initial)
        homePreview={choice->if(stage.isAttachedToWindow&&profile?.id==p.id)display(choice)}
        if(host!=null){host.visibility=View.VISIBLE;host.add(stage,-1,height,0)}else body.add(stage,-1,height,0)
    }
    private fun clearVision(){
        visionEpoch++;visionRequest=null;visionCollection=null;visionResult=null;visionPage=1;visionOffset=0;visionStatus=""
    }
    private fun visionVisible(c:VisionPolicy.Collection)=VisionPolicy.visible(c,visionResult?.titles.orEmpty(),{it.id},{it.genres})
    private fun requestVision(p:Profile,c:VisionPolicy.Collection,index:Int){
        if(visionInFlight||profile?.id!=p.id||page!="Home"||homeScope!=CinemaHomePolicy.Scope.EXPLORE)return
        val request=VisionPolicy.Request(p.id,c.id,index,++visionEpoch)
        if(!VisionPolicy.valid(request))return
        visionRequest=request;visionInFlight=true;visionCollection=c;visionResult=null;visionPage=index;visionOffset=0;visionStatus="Loading ${c.title}…";render()
        publicIo.execute{
            val result=runCatching{AniListMetadata.publicPage("discover",index,0,0,c.genre)}
            main.post{
                visionInFlight=false
                if(isDestroyed||isFinishing)return@post
                if(VisionPolicy.accepts(visionRequest,request,profile?.id)){
                    visionRequest=null
                    result.onSuccess{visionResult=it;visionStatus=""}.onFailure{visionStatus="AniList unavailable. Select Retry to try again."}
                }
                if(page=="Home"&&homeScope==CinemaHomePolicy.Scope.EXPLORE&&selected==null)render()
            }
        }
    }
    private fun visionEmptyChoice(p:Profile,c:VisionPolicy.Collection)=HeroChoice(
        VisionPolicy.key(c,0),"ANILIST",c.title,"DISCOVERY  •  NOT A SOURCE CATALOGUE",c.subtitle,null,false,
        if(visionInFlight)"Loading…" else "Load collection",{requestVision(p,c,visionPage)},tint=c.tint,metadataOnly=true)
    private fun visionChoice(p:Profile,c:VisionPolicy.Collection,t:AniListMetadata.PublicTitle):HeroChoice{
        val hidden=SpoilerShield.protectExtras(store.spoilerDepth(p.id),false)
        val wide=!hidden&&t.banner.isNotBlank()
        val artTitle=Title("anilist",t.id.toString()+if(wide)":banner" else "",t.title,"anime","",if(wide)t.banner else t.cover,emptyList())
        val facts=listOfNotNull(t.year?.toString(),t.episodeCount?.let{"$it episodes"},t.genres.take(2).joinToString(" • ").takeIf{it.isNotBlank()}).joinToString("  •  ")
        return HeroChoice(VisionPolicy.key(c,t.id),"ANILIST",t.title,facts,if(hidden)"Title information hidden by Spoiler Shield." else t.description.ifBlank{"AniList metadata • Search sources to check availability."},artTitle,wide,"Explore title",{showVisionTitle(p,t)},tint=c.tint,metadataOnly=true)
    }
    private fun showVisionTitle(p:Profile,t:AniListMetadata.PublicTitle){
        if(profile?.id!=p.id)return
        val chosen=selectedHomeProvider(p)
        val choices=mutableListOf(SignatureDialog.Choice("Search all approved sources"){homeSearch("all",t.title.take(200))})
        val aliases=(listOf(t.title)+t.aliases).distinct()
        if(chosen!=null){
            choices.add(SignatureDialog.Choice("Search ${chosen.id}"){homeSearch(chosen.id,t.title.take(200))})
            if(chosen.category.contains("anime",true)){
                val match=VisionPolicy.uniqueTitleMatch(aliases,t.year,validHomeShelves(p,chosen).flatMap{it.cards},{it.id},{it.title},{it.year.toIntOrNull()?.takeIf{y->y in 1900..2200}})
                if(match!=null)choices.add(0,SignatureDialog.Choice("Possible match · ${chosen.id}"){if(profile?.id==p.id&&moduleList.any{it.id==chosen.id&&it.digest==chosen.digest&&modules.enabled(it)})openModule(chosen.id to match)})
            }
        }else{
            val direct=VisionPolicy.uniqueTitleMatch(aliases,t.year,loaded.filter{it.kind=="anime"},{it.key},{it.name},{null})
            if(direct!=null)choices.add(0,SignatureDialog.Choice("Possible match · Direct catalogue"){if(profile?.id==p.id)loaded.firstOrNull{it.key==direct.key}?.let{open(it)}})
        }
        val alternatives=aliases.filter{!MetadataPolicy.exact(it,t.title)&&it.length<=200}.take(3)
        if(alternatives.isNotEmpty())choices.add(SignatureDialog.Choice("Search an alternate title"){SignatureDialog.show(this,"Alternate titles","Choose a name to search across approved sources.",alternatives.map{name->SignatureDialog.Choice(name){homeSearch("all",name)}})})
        SignatureDialog.show(this,t.title,"AniList metadata only. A possible catalogue match does not confirm availability, season or language.\n${t.genres.joinToString(" • ")}",choices)
    }
    private fun visionRail(body:LinearLayout,p:Profile){
        body.add(text("Explore anime",25f,true),-1,36,0)
        body.add(text("Powered by AniList metadata • separate from provider catalogues",12f),-1,23,0)
        val tiles=VisionPolicy.collections.mapIndexed{index,c->
            col().apply{
                id=View.generateViewId();tag="focus:vision:collection:${c.id}";isFocusable=true;isClickable=true;contentDescription="${c.title}, ${c.subtitle}"
                setPadding(dp(12),dp(8),dp(10),dp(8))
                val dark=Themes.mix(cinemaInk(),c.tint,.24f)
                fun tile(focused:Boolean)=GradientDrawable(GradientDrawable.Orientation.TL_BR,intArrayOf(Themes.mix(dark,c.tint,if(focused).48f else .22f),dark,cinemaInk())).apply{
                    cornerRadius=dp(presentation().radius.coerceAtLeast(2)).toFloat()
                    if(focused||visionCollection==c)setStroke(dp(2),if(focused)Color.WHITE else c.tint)
                }
                background=StateListDrawable().apply{addState(intArrayOf(android.R.attr.state_focused),tile(true));addState(intArrayOf(),tile(false))}
                add(text("${(index+1).toString().padStart(2,'0')}  /  ${if(visionCollection==c)"SELECTED" else "COLLECTION"}",10f,true).apply{letterSpacing=.07f;setTextColor(Themes.mix(c.tint,Color.WHITE,.65f));maxLines=1},-1,18,0)
                add(text(c.title,19f,true).apply{maxLines=1;ellipsize=android.text.TextUtils.TruncateAt.END},-1,30,0)
                add(text(c.subtitle,12f).apply{maxLines=2;setTextColor(0xffe0e1e8.toInt());ellipsize=android.text.TextUtils.TruncateAt.END},-1,35,0)
                setOnClickListener{if(visionCollection!=c||visionResult==null)requestVision(p,c,1)};styleFocus(this,artCard=true)
            }
        }
        horizontalRail(body,tiles,if(lowMemory)176 else 196,102,114,4)
        val c=visionCollection?:run{if(visionInFlight)body.add(text("Finishing the previous metadata request…",13f));return}
        val heading=row();heading.addView(text(c.title,23f,true).apply{setTextColor(Themes.mix(c.tint,Color.WHITE,.45f))},LinearLayout.LayoutParams(0,dp(36),1f))
        heading.add(button("Close"){clearVision();render()}.apply{tag="focus:vision:close"},-2,40,2);body.add(heading,-1,44,0)
        if(visionStatus.isNotBlank())body.add(text(visionStatus,14f),-1,-2,2)
        if(visionInFlight)return
        val result=visionResult
        if(result==null){body.add(button("Retry"){requestVision(p,c,visionPage)}.apply{tag="focus:vision:retry"},-2,42);return}
        val titles=visionVisible(c);val size=VisionPolicy.pageSize(lowMemory)
        visionOffset=visionOffset.coerceIn(0,((titles.size-1).coerceAtLeast(0)/size)*size)
        if(titles.isEmpty())body.add(text("No matching metadata returned for this page.",14f))
        val w=railWidth();val h=w*3/2
        val cards=titles.drop(visionOffset).take(size).map{t->
            col().apply{
                id=View.generateViewId();tag="focus:vision:title:${c.id}:${t.id}";isFocusable=true;isClickable=true;contentDescription="${t.title}, AniList metadata"
                background=artworkCardBg();setPadding(dp(3),dp(3),dp(3),dp(3));setOnClickListener{showVisionTitle(p,t)}
                val card=this;styleFocus(this,{schedulePreview(card){if(visionCollection==c&&profile?.id==p.id)visionChoice(p,c,t)else null}},true)
                add(art(Title("anilist",t.id.toString(),t.title,"anime","",t.cover,emptyList()),w,h).apply{scaleType=ImageView.ScaleType.FIT_CENTER},w,h,0)
                add(text(t.title,14f,true).apply{maxLines=2;ellipsize=android.text.TextUtils.TruncateAt.END},w,40,2)
                add(text("ANILIST",10f,true).apply{setTextColor(Themes.mix(c.tint,Color.WHITE,.45f))},w,16,0)
            }
        }
        if(cards.isNotEmpty())horizontalRail(body,cards,w+8,h+70,h+81,4)
        val controls=row();controls.add(text("Page $visionPage",13f),-2,42)
        if(visionOffset>0)controls.add(button("Previous titles"){visionOffset=(visionOffset-size).coerceAtLeast(0);render()}.apply{tag="focus:vision:previous-titles"},-2,42)
        if(visionOffset+size<titles.size)controls.add(button("More titles"){visionOffset+=size;render()}.apply{tag="focus:vision:more-titles"},-2,42)
        if(visionPage>1)controls.add(button("Previous page"){requestVision(p,c,visionPage-1)}.apply{tag="focus:vision:previous-page"},-2,42)
        VisionPolicy.nextPage(visionPage,result.more)?.let{next->controls.add(button("Next page"){requestVision(p,c,next)}.apply{tag="focus:vision:next-page"},-2,42)}
        body.add(HorizontalScrollView(this).apply{isHorizontalScrollBarEnabled=false;isFocusable=false;addView(controls)},-1,54,0)
    }
    private fun legacyCinemaHero(body:LinearLayout,p:Profile,m:ModuleCandidate,item:ModuleResultDecoder.Media?){
        val width=contentWidthDp().coerceIn(240,1920);val height=CinemaHomePolicy.heroHeight(width,lowMemory);val stage=FrameLayout(this);stage.background=GradientDrawable(GradientDrawable.Orientation.TL_BR,intArrayOf(Themes.mix(ink,Themes.current.accent,.30f),ink));stage.clipToOutline=true
        val info=col();info.setPadding(dp(18),dp(12),dp(12),dp(12));val kind=if(m.category.contains("anime",true))"anime" else "series"
        if(item!=null&&item.backdrop.isNotBlank()){stage.addView(art(Title(m.id,item.id+":backdrop",item.title,kind,"",item.backdrop,emptyList(),"module"),width,height),FrameLayout.LayoutParams(-1,-1));stage.addView(View(this).apply{background=GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT,intArrayOf(0xfa090e15.toInt(),0xe8090e15.toInt(),0x23090e15))},FrameLayout.LayoutParams(-1,-1))}
        else if(item!=null&&item.artwork.isNotBlank()){val posterWidth=(height*0.69f).toInt();stage.addView(art(Title(m.id,item.id,item.title,kind,"",item.artwork,emptyList(),"module"),posterWidth,height,true).apply{scaleType=ImageView.ScaleType.FIT_CENTER},FrameLayout.LayoutParams(dp(posterWidth),-1,Gravity.END or Gravity.CENTER_VERTICAL))}
        info.add(text("ON ${m.id.uppercase(java.util.Locale.ROOT)}",12f,true).apply{setTextColor(Themes.current.accent);maxLines=1},-1,22,0);info.add(text(item?.title?:m.id,if(height<230)27f else 36f,true).apply{maxLines=2;ellipsize=android.text.TextUtils.TruncateAt.END},-1,-2,0)
        if(item!=null)info.add(text(listOf(item.year,item.badge).filter{it.isNotBlank()}.joinToString("  •  "),14f).apply{maxLines=1},-1,-2,0)
        info.add(text(item?.synopsis?.takeIf{it.isNotBlank()}?:"Browse your source catalogue and explore available titles.",14f).apply{maxLines=if(height<230)1 else 2;ellipsize=android.text.TextUtils.TruncateAt.END},-1,-2,2)
        val actions=row();val primary=button(if(item==null)"Browse source" else "▶  Episodes & details"){if(item==null){page="Discovery";discoveryKind="All";loadDiscovery(m)}else openModule(m.id to item)}.apply{tag="focus:home:hero";setTextColor(Color.BLACK);background=StateListDrawable().apply{addState(intArrayOf(android.R.attr.state_focused),rounded(0xffdddddd.toInt(),10,Themes.current.accent));addState(intArrayOf(),rounded(Color.WHITE,10))}};primary.setPadding(dp(6),dp(4),dp(6),dp(4));primary.textSize=13f;actions.addView(primary,LinearLayout.LayoutParams(0,dp(46),if(item==null)1f else 1.65f))
        if(item!=null){val k=Policy.key(m.id,item.id,"");actions.addView(button(if(k in store.favorites(p.id))"✓ My List" else "+ My List"){if(modulesAvailable(m.id)){store.rememberModule(p.id,m.id,item);store.toggleFavorite(p.id,k);render()}}.apply{tag="focus:home:favorite";textSize=13f;setPadding(dp(4),dp(4),dp(4),dp(4))},LinearLayout.LayoutParams(0,dp(46),1f).apply{leftMargin=dp(6)})};info.add(actions,-1,52,0)
        stage.addView(info,FrameLayout.LayoutParams(dp((width*.68f).toInt().coerceAtLeast(190).coerceAtMost(width)),-2,Gravity.START or Gravity.CENTER_VERTICAL));body.add(stage,-1,height,2)
    }
    private fun homeSavedRail(body:LinearLayout,items:List<Pair<String,ModuleResultDecoder.Media>>,progress:Map<String,Progress>,shelf:String){
        val cards=mutableListOf<View>();val w=if(homeStageHost!=null)ImmersionPolicy.landscapeWidth(contentWidthDp(),lowMemory) else if(lowMemory)170 else 210;val h=w*9/16
        items.forEach{hit->val m=moduleList.firstOrNull{it.id==hit.first&&modules.enabled(it)};val item=hit.second;val k=Policy.key(hit.first,item.id,"");val card=col().apply{background=focusBg();clipToOutline=true;styleFocus(this);id=View.generateViewId();isFocusable=true;isClickable=true;contentDescription="${item.title}, ${hit.first}";tag="focus:home:saved:${Policy.key(shelf,k,"")}";setOnClickListener{openModule(hit)}};bindHomeCard(card,m,item);val wide=m!=null&&item.backdrop.isNotBlank();card.add(art(Title(hit.first,item.id,item.title,if(m?.category?.contains("anime",true)==true)"anime" else "series","",if(m==null)"" else item.backdrop.ifBlank{item.artwork},emptyList(),"module"),w,h,m!=null).apply{if(!wide)scaleType=ImageView.ScaleType.FIT_CENTER},w,h,0);val pr=progress[k]?:profile?.let{p->store.lastModuleEpisode(p.id,hit.first,item.id)?.let{store.progress(p.id,Policy.key(hit.first,item.id,it))}};if(pr!=null){val pct=InfinityPolicy.percent(pr.position,pr.duration);if(pct!=null)card.add(ProgressBar(this,null,android.R.attr.progressBarStyleHorizontal).apply{max=100;this.progress=pct;progressTintList=android.content.res.ColorStateList.valueOf(Themes.current.accent)},w,5,0)};card.add(text(item.title,15f,true).apply{maxLines=2},w,39,2);card.add(text(hit.first,11f).apply{maxLines=1},w,17,0);cards.add(card)};horizontalRail(body,cards,w+8,h+70,h+80)
    }
    private fun backFromHomeShelf(){val focus=homeShelfReturnFocus;val y=homeShelfReturnScroll;page="Home";render();val scroll=activeScroll;scroll?.post{if(activeScroll===scroll){scroll.scrollTo(0,y);focus?.let{window.decorView.findViewWithTag<View>(it)?.requestFocus()}}}}
    private fun homeShelfScreen(body:LinearLayout,p:Profile){
        val m=selectedHomeProvider(p);val sh=m?.let{homeVisible(p,it).firstOrNull{v->v.id==homeShelfId}};body.add(button("‹ Back to Home"){backFromHomeShelf()},-2,44)
        if(m==null||sh==null){body.add(text("This source shelf is no longer available.",20f));return};body.add(text(sh.title,32f,true));val size=CinemaHomePolicy.pageSize(lowMemory);val offset=homeShelfOffset.coerceIn(0,(sh.cards.lastIndex/size)*size);posterRow(body,m,sh.cards.drop(offset).take(size),sh.style);val nav=row();if(offset>0)nav.add(button("Previous"){homeShelfOffset=offset-size;render()},-2,44);if(offset+size<sh.cards.size)nav.add(button("Next"){homeShelfOffset=offset+size;render()},-2,44);if(sh.feedId!=null&&CinemaHomePolicy.allowProviderFeed(homeScope))nav.add(button("Full provider catalogue"){cancelModuleTask();discoverySource=m;discoveryShelves=validHomeShelves(p,m);discoveryKind="All";page="Discovery";loadDiscoveryFeed(sh.feedId,sh.title,1)},-2,44);body.add(nav)
    }
    private fun loadHomeCatalogue(p:Profile,m:ModuleCandidate){
        cancelModuleTask();homeAttemptKey="${p.id}:${m.id}:${m.digest}";homeLoading=true;homeShelves=emptyList();homeStatus="Loading ${m.id} shelves…";runtimeBusy=true;val token=++moduleSearchGeneration;render()
        runModule(m,"discoveryHome",emptyList(),token){ok,raw,reviewed->
            homeLoading=false;runtimeBusy=false;homeShelves=if(ok&&reviewed!=null)runCatching{ModuleDiscovery.home(raw,reviewed.base)}.getOrDefault(emptyList())else emptyList();homeStatus=if(homeShelves.isNotEmpty())"${homeShelves.size} provider shelves" else "No compatible shelves. Try provider search."
            if(ok&&reviewed!=null)SourceLab.record(m.id,"Discovery shape",ModuleDiscovery.homeDiagnostic(raw,reviewed.base));SourceLab.record(m.id,"discoveryHome",if(ok)"${homeShelves.size} decoded shelves" else SourceLab.failure(raw,runtimeProbe.lastNetworkDiagnostic));if(page=="Home"&&profile?.id==p.id)render()
        }
    }
    private fun modulesAvailable(id:String)=moduleList.any{it.id==id&&modules.enabled(it)}
    private fun hero(body:LinearLayout,t:Title){
        if(premiumUi()){
            val width=contentWidthDp().coerceIn(240,1920);val height=stageHeight(width);val layer=FrameLayout(this);val stage=cinematicStage(layer)
            heroArt(layer,t,false,width,height)
            val info=col().apply{setPadding(dp(18),dp(10),dp(8),dp(10))}
            info.add(text("FEATURED  /  ${t.kind.uppercase()}",12f,true).apply{setTextColor(Themes.current.accent);letterSpacing=.10f},-1,22,0)
            info.add(text(t.name,36f,true).apply{maxLines=2},-1,-2,0)
            info.add(text(t.summary.ifBlank{"Explore the catalogue"},15f).apply{maxLines=2},-1,-2,2)
            info.add(button("▶  View title"){open(t)}.apply{tag="focus:home:directhero";setTextColor(Color.BLACK);background=StateListDrawable().apply{addState(intArrayOf(android.R.attr.state_focused),rounded(0xffdddddd.toInt(),presentation().radius,Themes.current.accent));addState(intArrayOf(),rounded(Color.WHITE,presentation().radius))}},180,45,2)
            stage.addView(info,FrameLayout.LayoutParams(dp((width*.62f).toInt().coerceAtLeast(190).coerceAtMost(width)),-2,Gravity.START or Gravity.CENTER_VERTICAL));body.add(stage,-1,height,0)
        }else{val spec=Themes.layout();val hero=row();val info=col();info.add(text("FEATURED  /  ${t.kind.uppercase()}",13f,true).apply{setTextColor(Themes.current.accent)});info.add(text(t.name,experience().titleSize+9f,true));info.add(text(t.summary.ifBlank{"Explore the catalogue"},15f).apply{maxLines=3});info.add(button(tr("View title","Ansehen","İncele")){open(t)},165,48);hero.addView(info,LinearLayout.LayoutParams(0,-2,1f));hero.add(art(t,spec.heroWidth,spec.heroHeight),spec.heroWidth,spec.heroHeight,8);body.add(hero,-1,maxOf(210,spec.heroHeight+20))}
    }
    private fun art(t:Title,w:Int,h:Int,allowMetadata:Boolean=false,placeholder:Boolean=true,fade:Boolean=false,priority:Boolean=false,onReady:((Boolean)->Unit)?=null):ImageView=artworkLoader.view(t,dp(w),dp(h),moduleOrigins[t.source],allowMetadata,placeholder,fade,priority,onReady)
    private fun rail(body:LinearLayout,label:String,items:List<Title>,empty:Boolean=false){
        if(items.isEmpty()&&!empty)return;val spec=Themes.layout();body.add(text(label,spec.sectionSize,true),-1,39)
        if(items.isEmpty()){body.add(text(tr("Nothing here yet.","Noch keine Inhalte.","Henüz içerik yok.")));return}
        val wall=profile?.let{wall(it)}==true;val grid=themedGrid();val w=if(wall)grid.width else if(premiumUi())railWidth() else spec.cardWidth;val h=if(wall)grid.height else if(premiumUi())w*3/2 else spec.cardHeight
        val visible=items.drop(if(page=="Home")0 else railPage*36).take(if(page=="Home")18 else 36)
        val cards=visible.map{t->val card=col().apply{background=focusBg();clipToOutline=true;styleFocus(this);setPadding(dp(3),dp(3),dp(3),dp(3));id=View.generateViewId();isFocusable=true;isClickable=true;contentDescription=t.name;tag="focus:direct:${Policy.key(label,t.key,"")}";setOnClickListener{open(t)}};if(premiumUi()){card.background=artworkCardBg();styleFocus(card,{schedulePreview(card){profile?.let{directChoice(it,t)}}},true)};val image=art(t,w,h);if(wall||premiumUi())image.scaleType=ImageView.ScaleType.FIT_CENTER;card.add(image,w,h,0);card.add(text(t.name,if(wall)12f else 14f,true).apply{maxLines=2},w,40,2);card}
        if(wall)cardGrid(body,cards,grid.columns,w, h+54)else cards.chunked(if(page=="Home")18 else 12).forEach{chunk->horizontalRail(body,chunk,w+10,h+54,h+65,5)}
        if(page!="Home"&&items.size>36){val nav=row();if(railPage>0)nav.add(button("Previous page"){railPage--;render()},160,45);if((railPage+1)*36<items.size)nav.add(button("Next page"){railPage++;render()},160,45);body.add(nav)}
    }
    private fun open(t:Title){if(selected==null||selected?.key!=t.key)directEpisodePage=0;if(selected==null){directReturnFocus=currentFocus?.tag as? String;directReturnScroll=activeScroll?.scrollY?:0};selected=t;render()}
    private fun closeDirectTitle(){val focus=directReturnFocus;val y=directReturnScroll;selected=null;render();val scroll=activeScroll;scroll?.post{if(activeScroll===scroll){scroll.scrollTo(0,y);focus?.let{window.decorView.findViewWithTag<View>(it)?.requestFocus()}}}}
    private fun details(body:LinearLayout,t:Title){
        val p=profile!!;heroDetail(body,t)
        val next=t.episodes.indexOfFirst{store.progress(p.id,t.episodeKey(it))?.let{pr->!pr.completed&&pr.position>0}==true}.takeIf{it>=0}?:t.episodes.indexOfFirst{store.progress(p.id,t.episodeKey(it))?.completed!=true}.coerceAtLeast(0)
        val actions=row();actions.add(button(tr("Play / Resume","Abspielen / Fortsetzen","Oynat / Sürdür")){play(t,next)}.apply{tag="focus:direct:play";primaryAction(this)},-2,48)
        actions.add(button(if(t.key in store.favorites(p.id))"− My List" else "+ My List"){store.toggleFavorite(p.id,t.key);render()}.apply{tag="focus:direct:favorite"},-2,48)
        if(t.kind!="live")actions.add(button("More  ⋯"){SignatureDialog.show(this,"Title actions",choices=listOf(SignatureDialog.Choice(if(omega.queued(p.id,t.source,t.id))"Remove from Up next" else "Add to Up next"){omega.toggle(p.id,t.source,t.id,t.name);render()},SignatureDialog.Choice("Add to / manage collections"){chooseCollection(p,OmegaPolicy.Entry(t.source,t.id,t.name))}))},-2,48)
        actions.add(button("Back"){closeDirectTitle()},-2,48)
        body.add(HorizontalScrollView(this).apply{isHorizontalScrollBarEnabled=false;isFocusable=false;addView(actions)},-1,58,0)
        val pageSize=UnityPolicy.episodeWindow(lowMemory);directEpisodePage=UnityPolicy.clampPage(directEpisodePage,t.episodes.size,pageSize)
        body.add(text("Episodes  •  ${t.episodes.size}",23f,true),-1,38,2)
        t.episodes.drop(directEpisodePage*pageSize).take(pageSize).forEachIndexed{i,e->
            val episodeIndex=directEpisodePage*pageSize+i;val pr=store.progress(p.id,t.episodeKey(e));val hidden=t.kind in listOf("series","anime")&&SpoilerShield.hide(pr?.completed==true,store.spoilerDepth(p.id),false)
            val label=if(hidden)"Episode ${directEpisodePage*pageSize+i+1}" else e.label
            val card=row();val info=col();info.add(text(label,16f,true).apply{maxLines=2},-1,-2,1)
            if(pr!=null){val pct=TelevisionContinuity.progressPercent(pr.position,pr.duration);info.add(text(if(pr.completed)"Watched" else "$pct% watched",12f),-1,20,1);if(pr.duration>0)info.add(ProgressBar(this,null,android.R.attr.progressBarStyleHorizontal).apply{max=100;progress=pct;progressTintList=android.content.res.ColorStateList.valueOf(Themes.current.accent)},-1,4,0)}
            if(hidden)info.add(button("Reveal title"){SignatureDialog.show(this,e.label,choices=emptyList())},-2,44,1)
            card.addView(info,LinearLayout.LayoutParams(0,-2,1f));card.add(button("▶  Play"){play(t,episodeIndex)}.apply{tag="focus:direct:episode:${t.episodeKey(e)}"},112,46,3)
            if(premiumUi()){card.background=rounded(Themes.mix(cinemaInk(),Color.WHITE,.05f),8);card.setPadding(dp(10),dp(4),dp(4),dp(4))};body.add(card,-1,-2,3)
        }
        val pager=row();if(directEpisodePage>0)pager.add(button("Previous episodes"){directEpisodePage--;render()}.apply{tag="focus:direct:previous"},-2,44);if((directEpisodePage+1)*pageSize<t.episodes.size)pager.add(button("Next episodes"){directEpisodePage++;render()}.apply{tag="focus:direct:next"},-2,44);body.add(pager)
    }
    private fun heroDetail(body:LinearLayout,t:Title){
        val p=profile!!;val source=store.sources().firstOrNull{it.id==t.source}?.name?:"Kinetiq Modules"
        val summary=if(SpoilerShield.protectExtras(store.spoilerDepth(p.id),false))"Title information hidden by Spoiler Shield." else t.summary
        if(premiumUi()){
            val width=contentWidthDp().coerceIn(240,1920);val height=stageHeight(width);val layer=FrameLayout(this);val stage=cinematicStage(layer);heroArt(layer,t,false,width,height)
            val info=col().apply{setPadding(dp(16),dp(8),dp(8),dp(8))}
            info.add(text(source.uppercase(java.util.Locale.ROOT),12f,true).apply{letterSpacing=.1f;setTextColor(Themes.current.accent)},-1,22,0)
            info.add(text(t.name,heroTextSize(height<245),true).apply{maxLines=2},-1,-2,1)
            info.add(text("${t.kind.uppercase()}  •  ${t.episodes.size} entries",14f),-1,24,1);info.add(text(summary,15f).apply{maxLines=if(height<245)2 else 4;ellipsize=android.text.TextUtils.TruncateAt.END},-1,-2,2)
            stage.addView(info,FrameLayout.LayoutParams(dp(ExperiencePresentation.infoWidth(Themes.current.id,width)),-2,Gravity.START or Gravity.CENTER_VERTICAL));body.add(stage,-1,height,0)
        }else{val r=row();r.add(art(t,240,136),240,136);val c=col();c.add(text(t.name,32f,true));c.add(text(summary,16f).apply{maxLines=5});c.add(text("${t.kind.uppercase()}  •  $source",13f));r.addView(c,LinearLayout.LayoutParams(0,-2,1f));body.add(r)}
    }
    private fun play(t:Title,i:Int){PlaybackSession.data=PlaybackSession.Data(profile!!,t,i);startActivity(Intent(this,PlaybackActivity::class.java))}
    private fun addSource(){
        var name="";var url=""
        fun editor(){SignatureDialog.show(this,"Add video catalogue","Direct JSON video catalogues only. Browse Kinetiq Modules separately.",listOf(
            SignatureDialog.Choice("Name: ${name.ifBlank{"Enter name"}} "){TvKeyboard.show(this,"Catalogue name",name,60,"Apply"){name=it;editor()}},
            SignatureDialog.Choice(if(url.isBlank())"Enter HTTPS catalogue URL" else "Change catalogue URL"){TvKeyboard.show(this,"HTTPS catalogue URL",url,4096,"Apply",privateInput=true){url=it;editor()}},
            SignatureDialog.Choice("Add catalogue"){try{store.addSource(name,url);refresh()}catch(e:Exception){SignatureDialog.show(this,"Catalogue not added","Valid HTTPS URL required; maximum 20 sources.",listOf(SignatureDialog.Choice("Try again"){editor()}))}}
        ),"Cancel")};editor()
    }
    private fun refreshModules(){
        if(moduleBusy)return;moduleBusy=true;moduleStatus="Refreshing Kinetiq Modules…";if(profile!=null&&page=="Modules")render()
        moduleIo.execute{val result=runCatching{modules.refresh()};main.post{if(isDestroyed||isFinishing)return@post;moduleBusy=false;result.onSuccess{val changes=it.count{fresh->moduleList.any{old->old.id==fresh.id&&old.digest!=fresh.digest&&modules.enabled(old)}};lastModuleCheck=System.currentTimeMillis();moduleList=it;moduleStatus="${it.size} video candidates • Updated"+(if(changes>0)" • $changes updated packages need approval" else "")}.onFailure{moduleStatus="Repository unavailable • Showing last saved index"};if(profile!=null&&(page=="Modules"||page=="Home"&&!runtimeBusy))render()}}
    }
    private fun moduleScreen(body:LinearLayout){
        body.add(text("Kinetiq Modules",30f,true));body.add(text("Default repository • Haimiya612/Kinetiq-Modules",15f));body.add(text(moduleStatus,15f));body.add(text("Approve exact package versions to enable QuickJS search and direct media. Runtime V2 needs new approval.",15f))
        val actions=row();actions.add(button("Refresh"){refreshModules()},135,48);actions.add(button("Back"){page="Settings";render()},110,48);actions.add(button("Clear reviewed packages"){SignatureDialog.show(this,"Clear reviewed packages","Removes only cached module ZIP packages, not profiles or watch history.",listOf(SignatureDialog.Choice("Clear"){if(!moduleBusy){modules.clear();render()}}),"Cancel")},245,48);body.add(actions)
        val search=row();val input=button(moduleQuery.ifBlank{"Filter modules • OK to type"}){TvKeyboard.show(this,"Filter modules",moduleQuery,100,"Apply"){moduleQuery=it;modulePage=0;render()}};search.addView(input,LinearLayout.LayoutParams(0,dp(48),1f));search.add(button("Clear"){moduleQuery="";modulePage=0;render()},100,48);body.add(search)
        val matches=moduleList.filter{it.id.contains(moduleQuery,true)||it.category.contains(moduleQuery,true)||it.language.contains(moduleQuery,true)};modulePage=modulePage.coerceIn(0,((matches.size-1).coerceAtLeast(0))/12)
        matches.drop(modulePage*12).take(12).forEach{m->body.add(button("${m.id}  •  ${m.version}  •  ${m.category}  •  ${if(modules.enabled(m))"Enabled" else if(modules.reviewed(m))"Reviewed" else "Not reviewed"}"){showModule(m)},-1,50)}
        val paging=row();if(modulePage>0)paging.add(button("Previous"){modulePage--;render()},140,48);if((modulePage+1)*12<matches.size)paging.add(button("Next"){modulePage++;render()},140,48);body.add(paging)
    }
    private fun showModule(m:ModuleCandidate){
        val reviewed=modules.reviewed(m)
        val info="Version: ${m.version}\n${m.category} • ${m.language}\n${m.identity}\n${if(reviewed)"Package reviewed locally" else "Not reviewed"}\nQuickJS V2 • device playback not certified"
        val choices=mutableListOf<SignatureDialog.Choice>()
        if(!moduleBusy&&!reviewed)choices+=SignatureDialog.Choice("Install and enable…"){
            SignatureDialog.show(this,"Approve module?","${m.id} ${m.version}. Verify the checksum, then enable isolated JavaScript and bounded public HTTPS requests. Only use sources you trust and are authorized to access.",listOf(SignatureDialog.Choice("Verify and enable"){
                moduleBusy=true;moduleStatus="Installing ${m.id}…";render();moduleIo.execute{val result=runCatching{modules.review(m);modules.setEnabled(m,true)};main.post{if(isDestroyed||isFinishing)return@post;moduleBusy=false;moduleStatus=if(result.isSuccess)"${m.id} enabled" else "Package verification failed";if(page=="Modules")render()}}
            }),"Cancel")
        }
        if(!moduleBusy){choices+=SignatureDialog.Choice("Verify package checksum and manifest"){
            moduleBusy=true;moduleStatus="Reviewing ${m.id}…";render();moduleIo.execute{val result=runCatching{modules.review(m)};main.post{if(isDestroyed||isFinishing)return@post;moduleBusy=false;moduleStatus=if(result.isSuccess)"Package reviewed • Runtime not certified" else "Package rejected or unavailable";if(profile!=null&&page=="Modules"){render();SignatureDialog.show(this,if(result.isSuccess)"Package verified" else "Package review failed",if(result.isSuccess)"Checksum and static manifest checks passed. This does not certify trust or playback." else "The package could not be verified against the repository contract.",emptyList())}}}
        };if(reviewed)choices+=SignatureDialog.Choice(if(modules.enabled(m))"Disable module" else "Approve and enable module"){
            if(modules.enabled(m)){modules.setEnabled(m,false);render()}else SignatureDialog.show(this,"Approve exact module version?","${m.id} ${m.version}. Runs JavaScript in isolation with bounded GET, HEAD and POST requests to public HTTPS providers/CDNs. No private network access or device credentials. Only use sources you trust and are authorized to access. Updated packages require new approval.",listOf(SignatureDialog.Choice("Approve this version"){modules.setEnabled(m,true);render()}),"Cancel")
        };if(modules.enabled(m))choices+=SignatureDialog.Choice("Search this module"){moduleSearchSource=m.id;moduleSearchQuery="";moduleSearchDraft="";moduleHits=emptyList();page="ModuleSearch";render()};if(modules.enabled(m))choices+=SignatureDialog.Choice("Browse provider discovery"){cancelModuleTask();page="Discovery";loadDiscovery(m)};if(reviewed)choices+=SignatureDialog.Choice("Isolated compatibility probe"){
            SignatureDialog.show(this,"Run offline diagnostic?","Runs the reviewed entry in an isolated process without network or storage access. Most network-dependent modules cannot complete this test. Only run code from publishers you trust.",listOf(SignatureDialog.Choice("Run diagnostic"){
                moduleBusy=true;moduleStatus="Testing ${m.id}…";render();moduleIo.execute{val script=runCatching{modules.reviewedScript(m)};main.post{if(isDestroyed||isFinishing)return@post;val code=script.getOrNull();if(code==null){moduleBusy=false;moduleStatus="Package changed or invalid";if(page=="Modules")render();return@post};runtimeProbe.run(code,"searchResults","Kinetiq compatibility probe"){ok,_->if(!isDestroyed&&!isFinishing){moduleBusy=false;moduleStatus=if(ok)"Offline handler completed • playback unverified" else "Offline probe incomplete • network/JS capability may be required";if(page=="Modules")render()}}}} 
            }),"Cancel")
        }}
        SignatureDialog.show(this,m.id,info,choices)
    }
    private fun cancelModuleTask(){if(homeLoading){homeLoading=false;homeAttemptKey="";homeStatus="Cancelled"};moduleSearchGeneration++;runtimeBusy=false;if(!moduleBusy)runtimeProbe.close();secondProbe.close()}
    private fun runModule(m:ModuleCandidate,handler:String,args:List<Any>,token:Int,probe:RuntimeProbe=runtimeProbe,done:(Boolean,String,ReviewedModule?)->Unit){
        moduleIo.execute{val result=runCatching{require(modules.enabled(m));modules.load(m)};main.post{
            if(token!=moduleSearchGeneration||isDestroyed||isFinishing)return@post
            val reviewed=result.getOrNull();if(reviewed==null){SourceLab.record(m.id,handler,"Package not approved or changed");done(false,"Package not approved or changed",null);return@post}
            moduleOrigins[m.id]=reviewed.base;probe.network(reviewed,handler,org.json.JSONArray(args).toString()){ok,raw->if(token==moduleSearchGeneration&&!isDestroyed&&!isFinishing){SourceLab.record(m.id,handler,if(ok)"Handler returned" else SourceLab.failure(raw,probe.lastNetworkDiagnostic));done(ok,raw,reviewed)}}
        }}
    }
    private fun moduleSearchScreen(body:LinearLayout,p:Profile){
        screenHeader(body,"SEARCH",if(premiumUi())"Find your next story" else "Universal module search",if(premiumUi())"Search movies, series and anime across your enabled sources." else "Press OK on the search field to open the Kinetiq keyboard. No system keyboard required.");val approved=moduleList.filter{modules.enabled(it)}
        body.add(text(if(premiumUi())"${approved.size} enabled sources" else "${approved.size} enabled / ${moduleList.size} available modules • QuickJS • public HTTPS compatibility",15f))
        if(approved.isEmpty())body.add(text("Verify a package, then select Approve and enable module. Verification alone does not enable search.",16f))
        lateinit var input:TextView
        fun submitQuery(value:String=moduleSearchDraft){
            if(runtimeBusy)cancelModuleTask()
            moduleSearchQuery=TvInputPolicy.limit(value.trim(),200);moduleSearchDraft=moduleSearchQuery
            (window.decorView.findViewWithTag<TextView>("focus:search:input")?:input).text=moduleSearchDraft.ifBlank{"Enter a title • OK to type"}
            searchModules()
        }
        fun keyboard(){TvKeyboard.show(this,"Search movies, series or anime",moduleSearchDraft,200,"Search"){if(page=="ModuleSearch"&&!isDestroyed&&!isFinishing)submitQuery(it)}}
        input=button(moduleSearchDraft.ifBlank{"Enter a title • OK to type"}){keyboard()}.apply{tag="focus:search:input";gravity=Gravity.CENTER_VERTICAL;setSingleLine(true);ellipsize=android.text.TextUtils.TruncateAt.END}
        val submit=button("Search"){if(moduleSearchDraft.isBlank())keyboard() else submitQuery()}.apply{tag="focus:search:submit";primaryAction(this)}
        val filter=button("Source: ${if(moduleSearchSource=="all")"All approved" else moduleSearchSource}"){if(!runtimeBusy)SignatureDialog.show(this,"Search source",choices=listOf(SignatureDialog.Choice("All approved",moduleSearchSource=="all"){moduleSearchSource="all";render()})+approved.map{m->SignatureDialog.Choice(m.id,moduleSearchSource==m.id){moduleSearchSource=m.id;render()}})}.apply{tag="focus:search:filter"}
        val manage=button("Manage modules"){cancelModuleTask();page="Modules";render()}.apply{tag="focus:search:manage"}
        val recent=button("Recent searches"){SignatureDialog.show(this,"Recent searches",if(store.incognito(p.id))"Incognito is active: search history is hidden." else "Local to this profile.",if(store.incognito(p.id))emptyList() else infinity.recent(p.id).map{q->SignatureDialog.Choice(q){submitQuery(q)}}+SignatureDialog.Choice("Clear recent searches"){infinity.clear(p.id);render()})}.apply{tag="focus:search:recent"}
        val direct=button("Search direct catalogues instead"){cancelModuleTask();page="Search";render()}.apply{tag="focus:search:direct"}
        val queryRow=row().apply{descendantFocusability=ViewGroup.FOCUS_AFTER_DESCENDANTS;isFocusable=false}
        queryRow.addView(input,LinearLayout.LayoutParams(0,dp(52),1f));queryRow.add(submit,120,48);body.add(queryRow)
        if(premiumUi()){
            val options=row();options.add(filter,-2,42,2);options.add(recent,-2,42,2);options.add(manage,-2,42,2);options.add(direct,-2,42,2)
            body.add(HorizontalScrollView(this).apply{isHorizontalScrollBarEnabled=false;isFocusable=false;addView(options)},-1,50,0)
            input.nextFocusRightId=submit.id;submit.nextFocusLeftId=input.id;input.nextFocusDownId=filter.id;submit.nextFocusDownId=filter.id
            listOf(filter,recent,manage,direct).zipWithNext().forEach{(a,b)->a.nextFocusRightId=b.id;b.nextFocusLeftId=a.id}
            listOf(filter,recent,manage,direct).forEach{it.nextFocusUpId=input.id}
        }else{body.add(filter,-1,46);body.add(recent,-1,46);body.add(manage,-1,46);body.add(direct,-1,46)}
        val navSearch=window.decorView.findViewWithTag<View>("focus:nav:Search")
        if(!premiumUi()){input.nextFocusRightId=submit.id;submit.nextFocusLeftId=input.id;input.nextFocusDownId=filter.id;submit.nextFocusDownId=filter.id;filter.nextFocusUpId=input.id;filter.nextFocusDownId=recent.id;recent.nextFocusUpId=filter.id;recent.nextFocusDownId=manage.id;manage.nextFocusUpId=recent.id;manage.nextFocusDownId=direct.id;direct.nextFocusUpId=manage.id}
        navSearch?.let{if(store.sideNavigation(p.id)){it.nextFocusRightId=input.id;input.nextFocusLeftId=it.id}else{it.nextFocusDownId=input.id;input.nextFocusUpId=it.id;submit.nextFocusUpId=it.id}}
        searchResultsBody=col().also{body.add(it,-1)};renderSearchResults()
        // Focus the query on entry, but never pull focus away from an active result or the keyboard.
        input.post{if(page=="ModuleSearch"&&input.isAttachedToWindow&&(currentFocus==null||currentFocus?.tag=="focus:nav:Search"))input.requestFocus()}
    }
    private fun renderSearchResults(){
        val body=searchResultsBody?:return
        val oldFocus=currentFocus?.takeIf{isDescendant(it,body)}?.tag as? String
        val scrollY=activeScroll?.scrollY?:0
        body.removeAllViews()
        if(runtimeMessage.isNotBlank())body.add(text(runtimeMessage,15f));if(searchReport.isNotEmpty())body.add(button("Source diagnostics (${searchReport.size})"){SignatureDialog.show(this,"Source diagnostics","Select a source to see its diagnostic.",searchReport.map{line->SignatureDialog.Choice(line.take(110)){SignatureDialog.show(this,"Source diagnostic",line,emptyList())}})}.apply{tag="focus:search:diagnostics"},-1,46);if(runtimeBusy)body.add(button("Cancel search"){cancelModuleTask();runtimeMessage="Search canceled";renderSearchResults()}.apply{tag="focus:search:cancel"},-1,46)
        moduleHits.drop(moduleResultPage*24).take(24).groupBy{it.first}.forEach{(source,hits)->
            val m=moduleList.firstOrNull{it.id==source};if(m!=null){body.add(text(source,21f,true));hits.map{it.second}.chunked(18).forEach{posterRow(body,m,it)}}
        }
        val nav=row();if(moduleResultPage>0)nav.add(button("Previous"){moduleResultPage--;renderSearchResults()}.apply{tag="focus:search:previous"},140,46);if((moduleResultPage+1)*24<moduleHits.size)nav.add(button("Next"){moduleResultPage++;renderSearchResults()}.apply{tag="focus:search:next"},140,46);body.add(nav)
        if(oldFocus!=null)body.post{if(searchResultsBody===body){activeScroll?.scrollTo(0,scrollY);(body.findViewWithTag<View>(oldFocus)?:window.decorView.findViewWithTag<View>("focus:search:submit"))?.requestFocus()}}
    }
    private fun isDescendant(view:View,parent:ViewGroup):Boolean{var node:android.view.ViewParent?=view.parent;while(node!=null){if(node===parent)return true;node=node.parent};return false}
    private fun searchModules(){
        if(moduleSearchQuery.isBlank()){runtimeMessage="Enter a title to search.";renderSearchResults();return}
        val candidates=moduleList.filter{modules.enabled(it)&&(moduleSearchSource=="all"||moduleSearchSource==it.id)}
        if(candidates.isEmpty()){searchReport=emptyList();runtimeMessage="No enabled modules match this filter. Verify and enable a package, or select All approved.";renderSearchResults();return}
        profile?.let{infinity.remember(it.id,moduleSearchQuery)};cancelModuleTask();val token=moduleSearchGeneration;val query=moduleSearchQuery;runtimeBusy=true;moduleHits=emptyList();searchReport=emptyList();moduleResultPage=0
        var nextIndex=0;var completed=0;var failed=0;var empty=0
        runtimeMessage="Searching ${candidates.size} providers (two lanes maximum)…";renderSearchResults()
        fun next(probe:RuntimeProbe){
            if(token!=moduleSearchGeneration||page!="ModuleSearch"||nextIndex>=candidates.size)return
            val m=candidates[nextIndex++]
            runModule(m,"searchResults",listOf(query),token,probe){ok,raw,reviewed->
                val result=if(ok&&reviewed!=null)runCatching{ModuleResultDecoder.search(org.json.JSONTokener(raw).nextValue(),reviewed.base,40)}.getOrNull() else null
                val diagnostic=if(result==null){failed++;if(ok)"Result JSON could not be decoded" else raw.take(220)}else{if(result.isEmpty())empty++;moduleHits=(moduleHits+result.map{m.id to it}).distinctBy{Policy.key(it.first,it.second.id,"")};"${result.size} compatible results • ${probe.lastNetworkDiagnostic}"}
                SourceLab.record(m.id,"searchResults",if(result==null)SourceLab.failure(raw,probe.lastNetworkDiagnostic) else "${result.size} decoded titles");searchReport=searchReport+"${m.id}: $diagnostic";completed++;runtimeBusy=completed<candidates.size
                if(!runtimeBusy){moduleHits=InfinityPolicy.ranked(query,moduleHits){it.second.title};moduleResultPage=moduleResultPage.coerceAtMost(((moduleHits.size-1).coerceAtLeast(0))/24)}
                runtimeMessage="${moduleHits.size} results • $completed/${candidates.size} sources • $failed failed • $empty empty"+(if(!runtimeBusy)" • ranked by title" else "");renderSearchResults();next(probe)
            }
        }
        next(runtimeProbe);next(secondProbe)
    }
    private fun chooseApproved(title:String,live:Boolean,action:(ModuleCandidate)->Unit){
        val list=moduleList.filter{modules.enabled(it)&&(!live||it.category.equals("live tv",true)||it.id.lowercase().contains("live"))}
        if(list.isEmpty()){SignatureDialog.show(this,"No enabled sources","Approve a compatible module in Settings → Kinetiq Modules.",listOf(SignatureDialog.Choice("Manage modules"){cancelModuleTask();page="Modules";render()}));return}
        SignatureDialog.show(this,title,choices=list.map{m->SignatureDialog.Choice(m.id){action(m)}})
    }
    private fun loadDiscovery(m:ModuleCandidate){
        cancelModuleTask();discoverySource=m;discoveryShelves=emptyList();discoveryCards=emptyList();discoveryFeedId=null;discoveryOffset=0
        runtimeBusy=true;runtimeMessage="Loading ${m.id} discovery…";val token=++moduleSearchGeneration;render()
        runModule(m,"discoveryHome",emptyList(),token){ok,raw,reviewed->
            discoveryShelves=if(ok&&reviewed!=null)runCatching{ModuleDiscovery.home(raw,reviewed.base)}.getOrDefault(emptyList())else emptyList()
            if(ok&&reviewed!=null)SourceLab.record(m.id,"Discovery shape",ModuleDiscovery.homeDiagnostic(raw,reviewed.base));SourceLab.record(m.id,"discoveryHome",if(ok)"${discoveryShelves.size} decoded shelves" else SourceLab.failure(raw,runtimeProbe.lastNetworkDiagnostic));runtimeBusy=false;runtimeMessage=if(discoveryShelves.isNotEmpty())"${discoveryShelves.size} provider shelves" else if(ok)"Provider returned no compatible discovery shelves." else raw;render()
        }
    }
    private fun loadDiscoveryFeed(id:String,title:String,next:Int){
        val m=discoverySource?:return;if(runtimeBusy)return
        if(next==1){discoveryFeedId=id;discoveryCards=emptyList();discoveryTitle=title;discoveryOffset=0;discoveryFeedPage=0;discoveryMore=false}
        runtimeBusy=true;runtimeMessage="Loading $title…";val token=++moduleSearchGeneration;render()
        // iOS passes a feed identifier and a numeric page index.
        moduleIo.execute{val reviewed=runCatching{require(modules.enabled(m));modules.load(m)}.getOrNull();main.post{
            if(token!=moduleSearchGeneration||isDestroyed)return@post
            if(reviewed==null){runtimeBusy=false;runtimeMessage="Module unavailable";render();return@post}
            runtimeProbe.network(reviewed,"discoveryFeed",org.json.JSONArray(listOf(id,next)).toString()){ok,raw->
                if(token==moduleSearchGeneration&&!isDestroyed){
                    val result=if(ok)runCatching{ModuleDiscovery.feed(raw,reviewed.base,next)}.getOrNull()else null
                    if(result!=null){val old=discoveryCards.size;discoveryCards=(discoveryCards+result.cards).distinctBy{it.id}.take(600);discoveryFeedPage=next;discoveryMore=result.more&&discoveryCards.size>old&&discoveryCards.size<600;runtimeMessage="${discoveryCards.size} titles"}else{discoveryMore=false;runtimeMessage=if(ok)"Invalid feed response" else raw}
                    runtimeBusy=false;render()
                }
            }
        }}
    }
    private fun openPublic(mode:String){
        if(publicBusy){cancelModuleTask();moduleHit=null;selected=null;page="PublicMetadata";render();return}
        cancelModuleTask();moduleHit=null;selected=null;page="PublicMetadata";publicMode=mode;publicGenre=null;publicFilter=InfinityPolicy.DiscoveryFilter();publicFavoritesOnly=false;publicAfter=System.currentTimeMillis()/1000;publicBefore=publicAfter+14*86400L;publicResult=null;publicPageIndex=1;publicOffset=0;loadPublic(1)
    }
    private fun loadPublic(index:Int){
        if(publicBusy)return
        val token=++publicGeneration;val owner=profile?.id;val mode=publicMode;val genre=publicGenre;val filter=publicFilter;val from=publicAfter;val to=publicBefore
        publicBusy=true;publicStatus="Loading AniList metadata…";render()
        publicIo.execute{val result=runCatching{AniListMetadata.publicPage(mode,index,from,to,genre,filter)};main.post{
            if(token!=publicGeneration||isDestroyed||isFinishing||profile?.id!=owner)return@post
            publicBusy=false;result.onSuccess{publicResult=it;publicPageIndex=index;publicOffset=0;publicStatus=""}.onFailure{publicStatus="AniList is temporarily unavailable. Try again later."};if(page=="PublicMetadata")render()
        }}
    }
    private fun publicSearch(title:String,returnToMetadata:Boolean){
        cancelModuleTask();moduleHit=null;selected=null;searchReturnPage=if(returnToMetadata)"PublicMetadata" else null;moduleSearchSource="all";moduleSearchQuery=title.take(200);moduleSearchDraft=moduleSearchQuery;moduleHits=emptyList();searchReport=emptyList();moduleResultPage=0;page="ModuleSearch";render();searchModules()
    }
    private fun showPublicTitle(t:AniListMetadata.PublicTitle,returnToMetadata:Boolean){
        SignatureDialog.show(this,t.title,listOfNotNull(t.year?.toString(),t.genres.joinToString(" • ").takeIf{it.isNotBlank()},t.episodeCount?.let{"$it episodes"},t.averageScore?.let{"AniList score $it/100"},t.status.takeIf{it.isNotBlank()},"AniList metadata only. Search your approved sources to check availability.").joinToString("\n"),listOf(SignatureDialog.Choice("Search installed sources"){publicSearch(t.title,returnToMetadata)}))
    }
    private fun publicScreen(body:LinearLayout,p:Profile){
        val mode=publicMode;body.add(text(if(mode=="discover")"Anime discovery" else "Anime calendar",30f,true));body.add(text("AniList metadata • availability varies by source • local device time",14f))
        val tabs=row();listOf("airing" to "Next 14 days","premieres" to "Premieres","discover" to "Trending / genres").forEach{(key,label)->tabs.add(button(label){if(!publicBusy&&mode!=key)openPublic(key)}.apply{tag="focus:public:tab:$key";if(key==mode)setTextColor(Themes.current.accent);styleChip(this,key==mode)},-2,46)};body.add(HorizontalScrollView(this).apply{isHorizontalScrollBarEnabled=false;isFocusable=false;addView(tabs)},-1,54,0)
        if(mode=="discover")body.add(button("Genre: ${publicGenre?:"All"}"){if(!publicBusy)SignatureDialog.show(this,"Anime genre",choices=(listOf<String?>(null)+TvDiscoveryPolicy.genres).map{g->SignatureDialog.Choice(g?:"All",g==publicGenre){publicGenre=g;publicResult=null;publicPageIndex=1;publicOffset=0;loadPublic(1)}})},-1,46)
        if(mode=="discover"){
            val controls=row();controls.add(button(if(publicFilter.finished)"Completed only" else "Any status"){if(!publicBusy){publicFilter=publicFilter.copy(finished=!publicFilter.finished);publicResult=null;loadPublic(1)}},-2,46);controls.add(button("Episodes: ${publicFilter.maximum?:"Any"}"){if(!publicBusy)SignatureDialog.show(this,"Maximum episode count",choices=listOf<Int?>(null,12,24,36,50,100).map{n->SignatureDialog.Choice(n?.toString()?:"Any",n==publicFilter.maximum){publicFilter=publicFilter.copy(maximum=n);publicResult=null;loadPublic(1)}})},-2,46);controls.add(button("Sort: ${publicFilter.sort.label}"){if(!publicBusy)SignatureDialog.show(this,"Sort discovery",choices=InfinityPolicy.DiscoverySort.entries.map{v->SignatureDialog.Choice(v.label,v==publicFilter.sort){publicFilter=publicFilter.copy(sort=v);publicResult=null;loadPublic(1)}})},-2,46);body.add(HorizontalScrollView(this).apply{isHorizontalScrollBarEnabled=false;addView(controls)},-1,54,0)
        }else body.add(button(if(publicFavoritesOnly)"Show all titles" else "Only my favorite titles"){publicFavoritesOnly=!publicFavoritesOnly;publicOffset=0;render()},-1,46)
        if(publicStatus.isNotBlank())body.add(text(publicStatus,15f));if(publicBusy)return
        body.add(button("Refresh"){publicAfter=System.currentTimeMillis()/1000;publicBefore=publicAfter+14*86400L;publicResult=null;publicPageIndex=1;loadPublic(1)}.apply{tag="focus:public:refresh"},-1,44)
        val result=publicResult?:return
        val favoriteKeys=store.moduleTitles(p.id).filter{(source,item)->Policy.key(source,item.id,"") in store.favorites(p.id)}.map{TvDiscoveryPolicy.titleKey(it.second.title)}.toSet()+loaded.filter{it.key in store.favorites(p.id)}.map{TvDiscoveryPolicy.titleKey(it.name)}
        fun relevant(t:AniListMetadata.PublicTitle)=!publicFavoritesOnly||TvDiscoveryPolicy.favoriteMatch(t.aliases+t.title,favoriteKeys)
        val airings=result.airings.filter{it.at>System.currentTimeMillis()/1000&&relevant(it.media)};val titles=result.titles.filter{relevant(it)};val count=if(mode=="airing")airings.size else titles.size
        publicOffset=publicOffset.coerceIn(0,((count-1).coerceAtLeast(0)/18)*18)
        if(count==0)body.add(text(if(publicFavoritesOnly)"No matching favorites on this metadata page." else "No titles returned on this page.",15f))
        if(mode=="airing"){
            val zone=java.time.ZoneId.systemDefault();val dayFormat=java.time.format.DateTimeFormatter.ofPattern("EEE, d MMM",java.util.Locale.getDefault());val clock=java.time.format.DateTimeFormatter.ofPattern("HH:mm",java.util.Locale.getDefault())
            airings.drop(publicOffset).take(18).groupBy{java.time.Instant.ofEpochSecond(it.at).atZone(zone).toLocalDate()}.forEach{(date,events)->
                body.add(text(date.format(dayFormat),22f,true).apply{if(premiumUi())setTextColor(Themes.current.accent)},-1,36)
                events.forEach{e->
                    val time=java.time.Instant.ofEpochSecond(e.at).atZone(zone).format(clock)
                    val r=row();val cover=art(Title("anilist",e.media.id.toString(),e.media.title,"anime","",e.media.cover,emptyList()),if(premiumUi())62 else 68,if(premiumUi())88 else 96)
                    if(premiumUi()){
                        r.id=View.generateViewId();r.tag="focus:public:airing:${e.id}";r.isFocusable=true;r.isClickable=true;r.background=artworkCardBg();r.setPadding(dp(5),dp(2),dp(8),dp(2));r.contentDescription="$time, ${e.media.title}, Episode ${e.episode}";r.setOnClickListener{showPublicTitle(e.media,true)};styleFocus(r,artCard=true)
                        r.add(cover,62,88,3);r.add(text(time,20f,true),76,60,5)
                        val info=col();info.add(text(e.media.title,19f,true).apply{maxLines=2;ellipsize=android.text.TextUtils.TruncateAt.END},-1,-2,0);info.add(text("Episode ${e.episode}  •  AniList schedule",13f).apply{setTextColor(0xffc7c9d0.toInt())},-1,-2,0)
                        r.addView(info,LinearLayout.LayoutParams(0,-2,1f));r.add(text("›",24f,true),24,40,2);body.add(r,-1,98,2)
                    }else{r.add(cover,68,96,3);r.addView(button("$time  •  ${e.media.title}  •  Episode ${e.episode}"){showPublicTitle(e.media,true)}.apply{tag="focus:public:airing:${e.id}"},LinearLayout.LayoutParams(0,dp(72),1f));body.add(r)}
                }
            }
        }else{
            val grid=TvDiscoveryPolicy.grid(contentWidthDp());val cards=titles.drop(publicOffset).take(18).map{t->val card=col().apply{id=View.generateViewId();tag="focus:public:title:${t.id}";background=if(premiumUi())artworkCardBg() else focusBg();isFocusable=true;isClickable=true;contentDescription=t.title;setOnClickListener{showPublicTitle(t,true)};if(premiumUi())styleFocus(this,artCard=true)};card.add(art(Title("anilist",t.id.toString(),t.title,"anime","",t.cover,emptyList()),grid.width,grid.height).apply{scaleType=ImageView.ScaleType.FIT_CENTER},grid.width,grid.height,0);card.add(text(t.title,12f,true).apply{maxLines=2},grid.width,36,1);if(mode=="premieres")card.add(text(t.premiere,11f),grid.width,20,1);card};cardGrid(body,cards,grid.columns,grid.width,grid.height+64)
        }
        body.add(text("Metadata page $publicPageIndex • $count matching entries",14f));val nav=row();if(publicOffset>0)nav.add(button("Previous titles"){publicOffset-=18;render()},-2,46);if(publicOffset+18<count)nav.add(button("More titles"){publicOffset+=18;render()},-2,46);if(publicPageIndex>1)nav.add(button("Previous API page"){loadPublic(publicPageIndex-1)},-2,46);TvDiscoveryPolicy.nextPage(publicPageIndex,result.more)?.let{next->nav.add(button("Next API page"){loadPublic(next)},-2,46)};body.add(nav)
    }
    private fun chooseLayout(p:Profile){SignatureDialog.show(this,"TV layout","Cinematic shelves or a denser poster wall. Theme-native follows the selected experience. All modes retain RGB Studio.",TvDiscoveryPolicy.Layout.entries.map{v->SignatureDialog.Choice(v.label,store.tvLayout(p.id)==v){store.setTvLayout(p.id,v);render()}})}
    private fun contentWidthDp():Int=(resources.displayMetrics.widthPixels/resources.displayMetrics.density).toInt()-(if(premiumUi())presentation().inset*2 else 64)-(if(profile?.let{store.sideNavigation(it.id)}==true)if(premiumUi())ImmersionPolicy.navWidth(false)+8 else 154 else 0)
    private fun cardGrid(body:LinearLayout,cards:List<View>,columns:Int,w:Int,h:Int){
        var prior:List<View> = emptyList()
        cards.chunked(columns.coerceAtLeast(1)).forEach{group->val r=row();r.gravity=Gravity.TOP;group.forEach{card->r.add(card,w+6,h,3)};group.zipWithNext().forEach{(a,b)->a.nextFocusRightId=b.id;b.nextFocusLeftId=a.id};group.forEachIndexed{i,v->if(prior.isNotEmpty()){val upper=prior[ExperiencePresentation.nearestColumn(i,prior.size)];v.nextFocusUpId=upper.id}};prior.forEachIndexed{i,v->v.nextFocusDownId=group[ExperiencePresentation.nearestColumn(i,group.size)].id};body.add(r,-1,-2,0);prior=group}
    }
    private fun posterRow(body:LinearLayout,m:ModuleCandidate,items:List<ModuleResultDecoder.Media>,style:String="poster",shelfKey:String=""){
        if(items.isEmpty())return
        val spec=Themes.layout();val wall=profile?.let{wall(it)}==true;val wide=style.lowercase(java.util.Locale.ROOT) in listOf("landscape","wide","banner")
        val grid=themedGrid(wide);val cardWidth=if(wall)grid.width else if(premiumUi())railWidth(wide) else if(wide)220 else spec.cardWidth;val cardHeight=if(wall)grid.height else if(wide)cardWidth*9/16 else if(premiumUi())cardWidth*3/2 else spec.cardHeight
        val cards=items.take(18).map{item->val card=col().apply{background=focusBg();clipToOutline=true;styleFocus(this);id=View.generateViewId();isFocusable=true;isClickable=true;contentDescription=item.title;tag="focus:module:${Policy.key(m.id,item.id,shelfKey)}";setOnClickListener{openModule(m.id to item)}}
            bindHomeCard(card,m,item)
            val image=art(Title(m.id,item.id,item.title,if(m.category.contains("anime",true))"anime" else "series",item.synopsis,if(wide)item.backdrop.ifBlank{item.artwork} else item.artwork,emptyList(),"module"),cardWidth,cardHeight,true)
            if(wall&&!wide||wide&&item.backdrop.isBlank()||!wide&&(cardWidth>cardHeight||premiumUi()))image.scaleType=ImageView.ScaleType.FIT_CENTER
            card.add(image,cardWidth,cardHeight,0);card.add(text(item.title,if(wall)12f else 14f,true).apply{maxLines=2},cardWidth,if(wall)34 else 42,2)
            if(!wall)card.add(text(listOf(item.year,item.badge).filter{it.isNotBlank()}.joinToString(" • "),11f).apply{setTextColor(Themes.current.accent)},cardWidth,17,0)
            card
        }
        if(wall)cardGrid(body,cards,grid.columns,cardWidth,cardHeight+43)else{horizontalRail(body,cards,cardWidth+8,cardHeight+73,cardHeight+81)}
    }
    private fun chooseDiscoveryProvider(){
        val choices=moduleList.filter{modules.enabled(it)&&TelevisionContinuity.matchesCategory(it.category,discoveryKind)}
        SignatureDialog.show(this,"Discovery provider",if(choices.isEmpty())"No enabled providers in this category." else "Choose an approved provider.",choices.map{m->SignatureDialog.Choice(m.id){loadDiscovery(m)}}+SignatureDialog.Choice("Manage modules"){page="Modules";render()})
    }
    private fun discoveryScreen(body:LinearLayout){
        body.add(text("Explore • $discoveryKind",32f,true));body.add(button("Discover anime by genre (AniList)"){openPublic("discover")},-1,46);body.add(button("Provider: ${discoverySource?.id?:"Select source"}"){if(!runtimeBusy)chooseDiscoveryProvider()},-1,48)
        if(runtimeMessage.isNotBlank())body.add(text(runtimeMessage,15f));if(runtimeBusy)body.add(button("Cancel"){cancelModuleTask();runtimeMessage="Cancelled";render()},-1,46)
        val m=discoverySource?:return
        if(!runtimeBusy&&discoveryShelves.isEmpty()&&discoveryFeedId==null)body.add(button("Search ${m.id} instead"){cancelModuleTask();moduleSearchSource=m.id;moduleSearchQuery="";moduleSearchDraft="";moduleHits=emptyList();searchReport=emptyList();page="ModuleSearch";render()},-1,48)
        if(discoveryFeedId!=null){body.add(text(discoveryTitle,24f,true));body.add(button("Back to shelves"){cancelModuleTask();discoveryFeedId=null;runtimeMessage="";render()},-1,46);posterRow(body,m,discoveryCards.drop(discoveryOffset).take(18));val nav=row();if(discoveryOffset>0)nav.add(button("Previous"){discoveryOffset=(discoveryOffset-18).coerceAtLeast(0);render()},120,46);if(discoveryOffset+18<discoveryCards.size)nav.add(button("Next"){discoveryOffset+=18;render()},120,46)else if(discoveryMore&&!runtimeBusy)nav.add(button("More titles"){loadDiscoveryFeed(discoveryFeedId!!,discoveryTitle,discoveryFeedPage+1)},160,46);body.add(nav)}
        else discoveryShelves.forEach{shelf->body.add(text(shelf.title,24f,true));posterRow(body,m,shelf.cards,shelf.style);if(shelf.feedId!=null)body.add(button("View all ${shelf.title}"){loadDiscoveryFeed(shelf.feedId,shelf.title,1)},-1,46)}
    }
    private fun loadLive(m:ModuleCandidate){
        cancelModuleTask();liveSource=m;liveChannels=emptyList();liveFilter="";liveCategory="All";liveOffset=0;runtimeBusy=true;runtimeMessage="Loading live channels…";val token=++moduleSearchGeneration;render()
        fun load(handler:String,legacy:Boolean){runModule(m,handler,if(legacy)listOf("")else emptyList(),token){ok,raw,reviewed->
            liveChannels=if(ok&&reviewed!=null)runCatching{ModuleDiscovery.channels(raw,reviewed.base,legacy)}.getOrDefault(emptyList())else emptyList()
            if(!legacy&&!ok&&raw.contains("handler missing",true)){load("searchResults",true);return@runModule}
            runtimeBusy=false;runtimeMessage=if(liveChannels.isNotEmpty())"${liveChannels.size} channels" else if(ok)"No compatible live channels returned." else raw;render()
        }};load("liveHome",false)
    }
    private fun liveScreen(body:LinearLayout,p:Profile){
        body.add(text("Live TV",32f,true));body.add(button("Provider: ${liveSource?.id?:"Select source"}"){if(!runtimeBusy)chooseApproved("Live TV provider",true){loadLive(it)}},-1,48)
        if(runtimeMessage.isNotBlank())body.add(text(runtimeMessage,15f));if(runtimeBusy)body.add(button("Cancel"){cancelModuleTask();runtimeMessage="Cancelled";render()},-1,46)
        val m=liveSource
        if(m!=null&&liveChannels.isNotEmpty()){
            val entry=button(liveFilter.ifBlank{"Search channels • OK to type"}){TvKeyboard.show(this,"Search channels",liveFilter,100,"Search"){liveFilter=it;liveOffset=0;render()}};val r=row();r.addView(entry,LinearLayout.LayoutParams(0,dp(48),1f));r.add(button("Clear"){liveFilter="";liveOffset=0;render()},120,46);body.add(r)
            body.add(button("Category: $liveCategory"){SignatureDialog.show(this,"Channel category",choices=(listOf("All","Favorites","Recently watched")+liveChannels.map{it.category}.distinct().sorted()).map{v->SignatureDialog.Choice(v,v==liveCategory){liveCategory=v;liveOffset=0;render()}})},-1,46)
            val recents=omega.recents(p.id).filter{it.source==m.id}.map{it.id}
            val matches=liveChannels.filter{it.title.contains(liveFilter,true)&&when(liveCategory){"All"->true;"Favorites"->Policy.key(m.id,"live:${it.id}","") in store.favorites(p.id);"Recently watched"->it.id in recents;else->it.category==liveCategory}}.let{list->if(liveCategory=="Recently watched")list.sortedBy{recents.indexOf(it.id)}else list}
            matches.drop(liveOffset).take(24).forEach{channel->val r=row();val key=Policy.key(m.id,"live:${channel.id}","");if(channel.artwork.isNotBlank())r.add(art(Title(m.id,channel.id,channel.title,"live","",channel.artwork,emptyList(),"module"),100,56),100,56,2);r.addView(button("LIVE  •  ${channel.title}  •  ${channel.language}"){if(!runtimeBusy)resolveLive(m,channel)},LinearLayout.LayoutParams(0,dp(54),1f));r.add(button(if(key in store.favorites(p.id))"★" else "☆"){store.toggleFavorite(p.id,key);render()}.apply{contentDescription="Favorite ${channel.title}"},60,46);body.add(r)}
            val nav=row();if(liveOffset>0)nav.add(button("Previous"){liveOffset=(liveOffset-24).coerceAtLeast(0);render()},120,46);if(liveOffset+24<matches.size)nav.add(button("Next"){liveOffset+=24;render()},120,46);body.add(nav)
        }
        rail(body,"Direct live catalogues",loaded.filter{it.kind=="live"},false)
    }
    private fun resolveLive(m:ModuleCandidate,c:ModuleDiscovery.Channel){
        runtimeBusy=true;runtimeMessage="Resolving ${c.title}…";val token=++moduleSearchGeneration;render()
        fun resolve(handler:String){runModule(m,handler,if(handler=="extractLiveEvent")listOf(c.reference)else listOf(c.reference,"sub"),token){ok,raw,reviewed->
            val streams=if(ok&&reviewed!=null)runCatching{ModuleMedia.streams(org.json.JSONTokener(raw).nextValue(),reviewed.base,reviewed.streamHeaders)}.getOrDefault(emptyList())else emptyList()
            if(handler=="extractStreamUrl"&&!ok&&raw.contains("handler missing",true)){resolve("extractLiveEvent");return@runModule}
            runtimeBusy=false;runtimeMessage=if(streams.isNotEmpty())"${liveChannels.size} channels" else if(ok)"No compatible live stream • ${runtimeProbe.lastNetworkDiagnostic}" else raw;render()
            if(streams.isNotEmpty()&&reviewed!=null){val index=liveChannels.indexOfFirst{it.id==c.id};val t=Title(m.id,c.id,c.title,"live","",c.artwork,listOf(Episode("live","Live",streams)),reviewed.base);PlaybackSession.data=PlaybackSession.Data(profile!!,t,0,livePrevious=index>0,liveNext=index>=0&&index+1<liveChannels.size);livePlayingId=c.id;startActivityForResult(Intent(this,PlaybackActivity::class.java),703)}
        }};resolve("extractStreamUrl")
    }
    private fun moduleLibrary(body:LinearLayout,p:Profile,onlyFavorites:Boolean){
        val entries=store.moduleTitles(p.id);val favorites=store.favorites(p.id);val progress=store.titleProgress(p.id)
        fun key(hit:Pair<String,ModuleResultDecoder.Media>)=Policy.key(hit.first,hit.second.id,"")
        fun latest(hit:Pair<String,ModuleResultDecoder.Media>)=progress[key(hit)]?:store.lastModuleEpisode(p.id,hit.first,hit.second.id)?.let{store.progress(p.id,Policy.key(hit.first,hit.second.id,it))}
        fun shelf(label:String,items:List<Pair<String,ModuleResultDecoder.Media>>){if(items.isEmpty())return;body.add(text(label,24f,true));items.take(if(lowMemory)12 else 24).groupBy{it.first}.forEach{(source,group)->val m=moduleList.firstOrNull{it.id==source};if(m!=null&&modules.enabled(m)){body.add(text(source,15f));posterRow(body,m,group.map{it.second},shelfKey=label)}else group.forEach{hit->body.add(button("${hit.second.title} • ${hit.first}"){openModule(hit)},-1,46)}}}
        if(!onlyFavorites)shelf("Continue watching · Modules",entries.filter{latest(it)?.let{pr->pr.position>0&&!pr.completed}==true}.sortedByDescending{latest(it)?.updated?:0})
        shelf("Module favorites",entries.filter{key(it) in favorites}.sortedByDescending{store.favoriteRevision(p.id,key(it))})
    }
    private fun openModule(hit:Pair<String,ModuleResultDecoder.Media>){
        cancelModuleTask();val m=moduleList.firstOrNull{it.id==hit.first&&modules.enabled(it)}
        if(m==null){SignatureDialog.show(this,"Module unavailable","Approve the currently listed package version to open this title.",emptyList());return}
        moduleReturnPage=page.takeIf{it in listOf("ModuleSearch","Discovery","Home","HomeShelf","My List","UpNext","Collections")}?:"ModuleSearch";moduleReturnFocus=currentFocus?.tag as? String;moduleReturnScroll=activeScroll?.scrollY?:0;animeSupplement=null;tmdbSupplement=null;detailsSupplement=null;titleExtrasGeneration++;titleExtras=null;titleExtrasBusy=false;titleExtrasStatus="";episodeQuery="";episodeFilter=CinemaHomePolicy.EpisodeFilter.ALL;episodeSeason=null;titleSection="Episodes";revealedEpisodes.clear();extrasRevealed=false;episodePage=0;moduleHit=hit;moduleChapters=emptyList();page="ModuleTitle";runtimeBusy=true;runtimeMessage="Loading episodes…";val token=++moduleSearchGeneration;render()
        fun loadEpisodes(){
            val refs=listOf(hit.second.href,hit.second.id).filter{it.isNotBlank()}.distinct()
            fun attempt(index:Int){runModule(m,"extractEpisodes",listOf(refs[index]),token){ok,raw,reviewed->
                moduleChapters=if(ok&&reviewed!=null)runCatching{ModuleResultDecoder.episodes(org.json.JSONTokener(raw).nextValue(),reviewed.base)}.getOrDefault(emptyList())else emptyList()
                if(moduleChapters.isEmpty()&&index+1<refs.size&&ok){attempt(index+1);return@runModule}
                SourceLab.record(m.id,"extractEpisodes",if(ok)"${moduleChapters.size} decoded episodes" else SourceLab.failure(raw,runtimeProbe.lastNetworkDiagnostic));runtimeBusy=false;runtimeMessage=if(moduleChapters.isNotEmpty())"${moduleChapters.size} episodes" else if(ok)"Episode response contained no compatible entries • ${runtimeProbe.lastNetworkDiagnostic}" else "Episode extraction failed • ${raw.take(220)}";render();if(moduleChapters.isNotEmpty()&&metadataVault.autoAniList()&&m.category.contains("anime",true))lookupAniList(hit,token,false)
            }}
            attempt(0)
        }
        runModule(m,"extractDetails",listOf(hit.second.href),token){ok,raw,reviewed->
            val details=if(ok)runCatching{org.json.JSONTokener(raw).nextValue() as? org.json.JSONObject}.getOrNull()else null
            val name=details?.first("title","name","animeTitle","displayTitle").orEmpty()
            if(name.isNotBlank()&&!MetadataPolicy.exact(name,hit.second.title)){
                runtimeBusy=false;runtimeMessage="Source returned a different title; review before loading episodes.";render()
                SignatureDialog.show(this,"Title identity mismatch","Selected: ${hit.second.title}\nReturned: ${name.take(240)}",listOf(SignatureDialog.Choice("I recognize this title; continue"){if(token==moduleSearchGeneration){runtimeBusy=true;runtimeMessage="Loading episodes…";render();loadEpisodes()}}),"Cancel")
            }else {if(details!=null&&reviewed!=null)detailsSupplement=ModuleResultDecoder.details(details,reviewed.base,hit.second);loadEpisodes()}
        }
    }
    private fun moduleTitleScreen(body:LinearLayout,p:Profile){
        val hit=moduleHit?:return;val item=detailsSupplement?:hit.second;val key=Policy.key(hit.first,hit.second.id,"")
        val depth=store.spoilerDepth(p.id);val extraHidden=SpoilerShield.protectExtras(depth,extrasRevealed)
        val isAnime=moduleList.firstOrNull{it.id==hit.first}?.category?.contains("anime",true)==true
        val hero=row();val cover=item.artwork.ifBlank{animeSupplement?.cover.orEmpty()}
        if(!premiumUi())hero.add(art(Title(hit.first,item.id,item.title,if(isAnime)"anime" else "series","",cover,emptyList(),"module"),158,220,true),158,220,8)
        val info=col();info.add(text("KINETIQ  /  ${hit.first.uppercase(java.util.Locale.ROOT)}",13f,true).apply{setTextColor(Themes.current.accent)})
        info.add(text(item.title,presentation().heroTitle.toFloat(),true).apply{maxLines=3;ellipsize=android.text.TextUtils.TruncateAt.END;setTypeface(Typeface.create(presentation().heroFont,Typeface.BOLD))});info.add(text(listOfNotNull(item.year.takeIf{it.isNotBlank()}?:animeSupplement?.year?.toString(),"${moduleChapters.size} episodes".takeIf{moduleChapters.isNotEmpty()},item.badge.takeIf{it.isNotBlank()}).joinToString("  •  "),16f))
        if(!extraHidden)info.add(text(item.synopsis.ifBlank{animeSupplement?.description.orEmpty()},15f).apply{maxLines=3})
        val progress:(String)->Progress?={id->store.progress(p.id,Policy.key(hit.first,hit.second.id,id))}
        val resume=moduleChapters.getOrNull(TelevisionContinuity.resumeIndex(moduleChapters.map{it.id},store.lastModuleEpisode(p.id,hit.first,hit.second.id),{progress(it)?.completed==true},{progress(it)?.position?:0L}))
        if(resume!=null&&!runtimeBusy){val pr=progress(resume.id);val resumeLabel=if(pr!=null&&pr.position>0&&!pr.completed)"▶  Continue · Episode ${resume.number}" else "▶  Play · Episode ${resume.number}";info.add(button(resumeLabel){resolveModule(hit,resume)}.apply{tag="focus:title:play";setTextColor(Color.BLACK);background=StateListDrawable().apply{addState(intArrayOf(android.R.attr.state_focused),rounded(0xffdddddd.toInt(),8,Themes.current.accent));addState(intArrayOf(),rounded(Color.WHITE,8))}},-1,48);if(pr!=null&&!pr.completed&&pr.duration>0){val pct=TelevisionContinuity.progressPercent(pr.position,pr.duration);info.add(ProgressBar(this,null,android.R.attr.progressBarStyleHorizontal).apply{max=100;this.progress=pct;progressTintList=android.content.res.ColorStateList.valueOf(Themes.current.accent)},-1,5,0);info.add(text("$pct% watched",13f))}}
        val secondary=row();val favoriteButton=button(if(key in store.favorites(p.id))"✓ My List" else "+ My List"){store.rememberModule(p.id,hit.first,hit.second);store.toggleFavorite(p.id,key);render()}.apply{tag="focus:title:favorite";textSize=13f;setPadding(dp(4),dp(4),dp(4),dp(4))};secondary.addView(favoriteButton,LinearLayout.LayoutParams(0,dp(44),1f));val more=button("More  ⋯"){SignatureDialog.show(this,"Title actions",choices=listOf(SignatureDialog.Choice(if(omega.queued(p.id,hit.first,hit.second.id))"Remove from Up next" else "Add to Up next"){store.rememberModule(p.id,hit.first,hit.second);omega.toggle(p.id,hit.first,hit.second.id,item.title);render()},SignatureDialog.Choice("Add to / manage collections"){store.rememberModule(p.id,hit.first,hit.second);chooseCollection(p,OmegaPolicy.Entry(hit.first,hit.second.id,item.title))}))}.apply{tag="focus:title:more";textSize=13f;setPadding(dp(4),dp(4),dp(4),dp(4))};secondary.addView(more,LinearLayout.LayoutParams(0,dp(44),1f).apply{leftMargin=dp(6)});info.add(secondary,-1,50,0)
        if(premiumUi()){
            val width=contentWidthDp().coerceIn(240,1920);val height=stageHeight(width).coerceAtLeast(260);val layer=FrameLayout(this);val stage=cinematicStage(layer)
            val wide=!extraHidden&&item.backdrop.isNotBlank()
            val titleArt=Title(hit.first,item.id+(if(wide)":backdrop" else ""),item.title,if(isAnime)"anime" else "series","",if(wide)item.backdrop else cover,emptyList(),"module")
            heroArt(layer,titleArt,wide,width,height);info.setPadding(dp(18),dp(12),dp(8),dp(12))
            stage.minimumHeight=dp(height)
            stage.addView(info,FrameLayout.LayoutParams(dp(ExperiencePresentation.infoWidth(Themes.current.id,width)),-2,Gravity.START or Gravity.CENTER_VERTICAL))
            body.add(stage,-1,-2,0)
        }else{hero.addView(info,LinearLayout.LayoutParams(0,-2,1f));body.add(hero)}
        body.add(text(runtimeMessage,14f));if(!runtimeBusy&&(moduleChapters.isEmpty()||runtimeMessage.startsWith("Stream extraction failed"))){body.add(button("Search other sources for this title"){publicSearch(hit.second.title,false)},-1,46);body.add(button("Source diagnostics"){showSourceLab(hit.first)},-1,46)};val tabs=row();listOf("Episodes","About","Trailers","Related","Source").forEach{section->tabs.add(button(section){titleSection=section;render()}.apply{tag="focus:title:$section";textSize=13f;setPadding(dp(10),dp(4),dp(10),dp(4));styleChip(this,section==titleSection)},-2,45,2)};body.add(HorizontalScrollView(this).apply{isHorizontalScrollBarEnabled=false;addView(tabs)},-1,54,0)
        if(titleSection=="About"){
            if(extraHidden)body.add(button("Reveal title information for this visit"){extrasRevealed=true;render()},-1,48)else{body.add(text(item.synopsis.ifBlank{animeSupplement?.description.orEmpty()}.ifBlank{"No synopsis available."},18f));animeSupplement?.let{body.add(text(it.genres.joinToString(" • "),15f))}}
        }else if(titleSection=="Related"||titleSection=="Trailers"){
            if(extraHidden)body.add(button("Reveal related titles and trailers"){extrasRevealed=true;render()},-1,48)else{
                body.add(text(if(titleSection=="Trailers")"Trailers and previews" else "Related anime and metadata",20f,true));val supplement=animeSupplement
                if(isAnime&&supplement==null&&!runtimeBusy)body.add(button("Find AniList metadata"){lookupAniList(hit,moduleSearchGeneration,true)},-1,46)
                if(VisionPolicy.trailerLookup(metadataVault.autoAniList(),extraHidden,titleSection,supplement?.id,titleExtrasBusy,titleExtras!=null,titleExtrasStatus)){
                    val exactId=supplement!!.id;val owner=p.id;val activeHit=hit;val section=titleSection
                    body.post{if(body.isAttachedToWindow&&page=="ModuleTitle"&&moduleHit==activeHit&&profile?.id==owner&&titleSection==section&&VisionPolicy.trailerLookup(metadataVault.autoAniList(),SpoilerShield.protectExtras(store.spoilerDepth(owner),extrasRevealed),titleSection,animeSupplement?.id,titleExtrasBusy,titleExtras!=null,titleExtrasStatus))loadTitleExtras(exactId)}
                }
                if(supplement!=null&&supplement.id>0&&!titleExtrasBusy&&titleExtras==null)body.add(button("Load trailers and recommendations"){loadTitleExtras(supplement.id)},-1,46)
                if(titleExtrasStatus.isNotBlank())body.add(text(titleExtrasStatus,14f))
                val extra=titleExtras
                if(titleSection=="Trailers")extra?.trailer?.let{url->body.add(button("Open trailer (YouTube)"){val ok=runCatching{startActivity(Intent(Intent.ACTION_VIEW,android.net.Uri.parse(url)))}.isSuccess;if(!ok)SignatureDialog.show(this,"Trailer unavailable","No compatible external video application is installed.",emptyList())},-1,46)}
                if(extra!=null&&titleSection=="Trailers"){if(extra.trailer==null)body.add(text("No supported trailer returned.",14f))}else if(extra!=null){titleMetadataRail(body,"Related anime",extra.related,"related");titleMetadataRail(body,"AniList recommendations",extra.recommendations,"recommendations");if(extra.related.isEmpty()&&extra.recommendations.isEmpty())body.add(text("No related or recommended anime returned.",14f))}else if(supplement==null)body.add(text("No exact AniList match loaded. Related metadata does not change the selected source.",15f))
            }
        }else if(titleSection=="Source"){
            if(!runtimeBusy&&isAnime)body.add(button("Find AniList artwork and metadata"){lookupAniList(hit,moduleSearchGeneration,true)},-1,46)
            if(!runtimeBusy&&moduleChapters.isNotEmpty())body.add(button(if(tmdbSupplement==null)"TMDB episode enrichment" else "TMDB • ${tmdbSupplement!!.name}, season ${tmdbSupplement!!.season}"){lookupTmdb(hit)},-1,46)
            body.add(button("Search all approved sources for this title"){publicSearch(hit.second.title,false)},-1,46)
            SourceLab.resolutionSummary(hit.first)?.let{body.add(text(it,14f))}
            body.add(button("SourceLab • ${hit.first}"){showSourceLab(hit.first)},-1,46)
        }else if(!runtimeBusy){
            val search=row();val entry=button(episodeQuery.ifBlank{"Filter episodes • OK to type"}){TvKeyboard.show(this,"Episode number or title",episodeQuery,100,"Apply"){episodeQuery=it;episodePage=0;render()}}
            search.addView(entry,LinearLayout.LayoutParams(0,dp(48),1f));val clear=button("Clear filter"){episodeQuery="";episodePage=0;render()};entry.nextFocusRightId=clear.id;clear.nextFocusLeftId=entry.id;search.add(clear,165,48);body.add(search)
            val seasons=moduleChapters.mapNotNull{CinemaHomePolicy.season(it.number)}.distinct().sorted();val filters=row();filters.add(button("Episodes: ${episodeFilter.label}"){SignatureDialog.show(this,"Episode filter",choices=CinemaHomePolicy.EpisodeFilter.entries.map{v->SignatureDialog.Choice(v.label,episodeFilter==v){episodeFilter=v;episodePage=0;render()}})},-2,42,3)
            if(seasons.size>1)filters.add(button(episodeSeason?.let{"Season $it"}?:"All seasons"){SignatureDialog.show(this,"Season",choices=listOf(SignatureDialog.Choice("All seasons",episodeSeason==null){episodeSeason=null;episodePage=0;render()})+seasons.map{v->SignatureDialog.Choice("Season $v",episodeSeason==v){episodeSeason=v;episodePage=0;render()}})},-2,42,3)
            filters.add(button("Spoiler Shield: ${depth.label}"){SignatureDialog.show(this,"Spoiler Shield",choices=SpoilerShield.Depth.entries.map{v->SignatureDialog.Choice(v.label,depth==v){store.setSpoilerDepth(p.id,v);episodePage=0;render()}})},-2,42,3);body.add(HorizontalScrollView(this).apply{isHorizontalScrollBarEnabled=false;addView(filters)},-1,50,0)
            val visible=moduleChapters.filter{ep->val watched=progress(ep.id)?.completed==true;CinemaHomePolicy.episodeMatches(episodeFilter,watched,episodeSeason,ep.number)&&TelevisionContinuity.episodeMatches(ep.number,ep.title,episodeQuery,SpoilerShield.hide(watched,depth,ep.id in revealedEpisodes))}
            val watchedCount=moduleChapters.count{progress(it.id)?.completed==true}
            episodePage=episodePage.coerceIn(0,((visible.size-1).coerceAtLeast(0)/20))
            body.add(text("$watchedCount / ${moduleChapters.size} watched  •  ${visible.size} matching episodes",14f))
            if(premiumUi()&&moduleChapters.isNotEmpty())body.add(ProgressBar(this,null,android.R.attr.progressBarStyleHorizontal).apply{max=moduleChapters.size;this.progress=watchedCount;progressTintList=android.content.res.ColorStateList.valueOf(Themes.current.accent)},-1,5,2)
            if(visible.isEmpty())body.add(text("No episodes match these filters.",14f))
            visible.drop(episodePage*20).take(20).forEach{ep->
                val pr=progress(ep.id);val hidden=SpoilerShield.hide(pr?.completed==true,depth,ep.id in revealedEpisodes);val supplement=MetadataPolicy.episodeIndex(ep.number)?.let{tmdbSupplement?.episodes?.get(it)}
                val epName=if(hidden)"Episode ${ep.number}" else ep.title.takeUnless{it.equals("Episode ${ep.number}",true)}?:supplement?.title?.takeIf{it.isNotBlank()}?:ep.title
                val epArt=if(hidden)"" else ep.artwork.ifBlank{supplement?.image.orEmpty()};val epSynopsis=if(hidden)"" else ep.synopsis.ifBlank{supplement?.synopsis.orEmpty()}
                val card=row();card.setPadding(dp(8),dp(5),dp(5),dp(5));if(premiumUi())card.background=rounded(Themes.mix(cinemaInk(),Color.WHITE,.055f),8);if(epArt.isNotBlank())card.add(art(Title(hit.first,ep.id,epName,"series","",epArt,emptyList(),"module"),148,84),148,84,2)
                val labels=col();labels.add(text(epName+(if(pr?.completed==true)"  ✓" else if(pr!=null)"  • ${TelevisionContinuity.progressPercent(pr.position,pr.duration)}%" else ""),19f,true));if(epSynopsis.isNotBlank())labels.add(text(epSynopsis,14f).apply{maxLines=3});if(!hidden&&supplement!=null)labels.add(text(listOfNotNull(supplement.runtime?.let{"$it min"},supplement.airDate.takeIf{it.isNotBlank()},"TMDB").joinToString(" • "),12f));if(hidden)labels.add(button("Reveal"){revealedEpisodes.add(ep.id);render()}.apply{tag="focus:episode:${ep.id}:reveal"},100,42);card.addView(labels,LinearLayout.LayoutParams(0,-2,1f))
                if(ep.sub)card.add(button("Sub / Play"){resolveModule(hit,ep,"sub")}.apply{tag="focus:${ep.id}:sub"},118,46)
                if(ep.dub)card.add(button("Dub"){resolveModule(hit,ep,"dub")}.apply{tag="focus:${ep.id}:dub"},90,46)
                if(!ep.sub&&!ep.dub)card.add(button("Play"){resolveModule(hit,ep)}.apply{tag="focus:${ep.id}:play"},90,46);body.add(card)
            }
            val pager=row();if(episodePage>0)pager.add(button("Previous episodes"){episodePage--;render()},180,46);if((episodePage+1)*20<visible.size)pager.add(button("Next episodes"){episodePage++;render()},180,46);body.add(pager)
        }
        if(runtimeBusy)body.add(button("Cancel"){cancelModuleTask();runtimeMessage="Cancelled";render()},-1,46)
        body.add(button("Back"){returnFromModuleTitle()},-1,46)
    }
    private fun titleMetadataRail(body:LinearLayout,label:String,titles:List<AniListMetadata.PublicTitle>,key:String){
        if(titles.isEmpty())return
        body.add(text(label,22f,true),-1,35,0)
        if(!premiumUi()){titles.forEach{t->body.add(button(t.title){showPublicTitle(t,false)},-1,46)};return}
        val w=if(lowMemory)112 else 148;val h=w*3/2
        val cards=titles.distinctBy{it.id}.take(12).map{t->col().apply{
            id=View.generateViewId();tag="focus:title:metadata:$key:${t.id}";isFocusable=true;isClickable=true;contentDescription="${t.title}, AniList metadata"
            background=artworkCardBg();setPadding(dp(3),dp(3),dp(3),dp(3));setOnClickListener{showPublicTitle(t,false)};styleFocus(this,artCard=true)
            add(art(Title("anilist",t.id.toString(),t.title,"anime","",t.cover,emptyList()),w,h).apply{scaleType=ImageView.ScaleType.FIT_CENTER},w,h,0)
            add(text(t.title,14f,true).apply{maxLines=2;ellipsize=android.text.TextUtils.TruncateAt.END},w,42,2)
        }}
        horizontalRail(body,cards,w+8,h+55,h+66,4)
    }
    private fun returnFromModuleTitle(){
        val focus=moduleReturnFocus;val scrollY=moduleReturnScroll
        cancelModuleTask();moduleHit=null;page=moduleReturnPage;runtimeMessage="";render()
        val scroll=activeScroll;scroll?.post{if(activeScroll===scroll){scroll.scrollTo(0,scrollY);if(focus!=null)window.decorView.findViewWithTag<View>(focus)?.requestFocus()}}
    }
    private fun loadTitleExtras(id:Int){
        if(titleExtrasBusy||id<=0)return;val token=++titleExtrasGeneration;val owner=profile?.id;val hit=moduleHit?:return;titleExtrasBusy=true;titleExtrasStatus="Loading AniList extras…";render()
        publicIo.execute{val result=runCatching{AniListMetadata.extras(id)};main.post{if(isDestroyed||isFinishing||token!=titleExtrasGeneration||profile?.id!=owner||moduleHit!=hit)return@post;titleExtrasBusy=false;result.onSuccess{titleExtras=it;titleExtrasStatus=""}.onFailure{titleExtrasStatus="Metadata unavailable. Try again later."};if(page=="ModuleTitle")render()}}
    }
    private fun lookupAniList(hit:Pair<String,ModuleResultDecoder.Media>,token:Int,explicit:Boolean){
        if(explicit){runtimeMessage="Looking up AniList…";render()}
        moduleIo.execute{val result=runCatching{AniListMetadata.lookup(hit.second.title)};main.post{if(token!=moduleSearchGeneration||page!="ModuleTitle"||isDestroyed)return@post;animeSupplement=result.getOrNull();if(explicit)runtimeMessage=if(animeSupplement!=null)"AniList exact match" else "No unique AniList match or metadata unavailable";render()}}
    }
    private fun lookupTmdb(hit:Pair<String,ModuleResultDecoder.Media>){
        if(!metadataVault.hasToken()){tmdbSettings();return}
        val suggestion=Regex("(?i)season\\s+(\\d+)").find(hit.second.title)?.groupValues?.get(1)?:"1"
        TvKeyboard.show(this,"Confirm TMDB season (1–100)",suggestion,3,"Look up"){value->
            val season=value.toIntOrNull();if(season==null||season !in 1..100){SignatureDialog.show(this,"Invalid season","Enter a number from 1 to 100.",emptyList());return@show}
            val token=moduleSearchGeneration;runtimeMessage="Looking up TMDB…";render();moduleIo.execute{val result=runCatching{TmdbMetadata.lookup(hit.second.title,season,metadataVault.read()?:error("No token"))};main.post{if(token!=moduleSearchGeneration||page!="ModuleTitle"||isDestroyed)return@post;tmdbSupplement=result.getOrNull();runtimeMessage=if(tmdbSupplement!=null)"TMDB exact title match • season $season • metadata only" else "TMDB unavailable or no unique exact series match";render()}}
        }
    }
    private fun tmdbSettings(){
        SignatureDialog.show(this,"TMDB metadata","Optional: enter your own TMDB API Read Access Token. It is encrypted using Android Keystore and only sent to TMDB. This product uses the TMDB API but is not endorsed or certified by TMDB.",listOf(SignatureDialog.Choice("Enter token"){TvKeyboard.show(this,"TMDB API Read Access Token","",4096,"Validate and save",privateInput=true){token->
            if(token.length !in 20..4096||token.any{it.isWhitespace()||it.isISOControl()}){SignatureDialog.show(this,"Invalid token","Use a TMDB API Read Access Token.",emptyList());return@show}
            moduleIo.execute{val result=runCatching{require(TmdbMetadata.validate(token));metadataVault.save(token)};main.post{if(!isDestroyed&&!isFinishing&&profile!=null){if(result.isSuccess){clearCatalogue();render()};SignatureDialog.show(this,if(result.isSuccess)"TMDB configured" else "TMDB unavailable or token rejected",if(result.isSuccess)"Open a title to enrich its episode metadata." else "No new token was saved.",emptyList())}}}
        }},SignatureDialog.Choice("Remove saved token"){metadataVault.clear();clearCatalogue();tmdbSupplement=null;render()}),"Cancel")
    }
    private fun resolveModule(hit:Pair<String,ModuleResultDecoder.Media>,ep:ModuleResultDecoder.Chapter,selectedLanguage:String?=null,continuing:Boolean=false){
        if(runtimeBusy)return
        val p=profile?:return;val m=moduleList.firstOrNull{it.id==hit.first&&modules.enabled(it)}?:return
        fun resolve(language:String){
            if(!continuing)moduleSessionCompleted=0
            runtimeBusy=true;runtimeMessage="Resolving episode ${ep.number}…";val token=++moduleSearchGeneration;render()
            val refs=listOf(ep.href,ep.id).filter{it.isNotBlank()}.distinct();val attempts=refs.map{listOf<Any>(it,language)}+listOf(listOf<Any>(refs.first(),language,true))
            fun attempt(i:Int){runModule(m,"extractStreamUrl",attempts[i],token){ok,raw,reviewed->
                val streams=if(ok&&reviewed!=null)runCatching{ModuleMedia.streams(org.json.JSONTokener(raw).nextValue(),reviewed.base,reviewed.streamHeaders)}.getOrDefault(emptyList())else emptyList()
                if(streams.isEmpty()||reviewed==null){
                    val diag=if(ok)runtimeProbe.lastNetworkDiagnostic else raw.take(220)
                    SourceLab.record(m.id,"extractStreamUrl",if(ok)"No compatible direct media • ${SourceLab.failure("",diag)}" else SourceLab.failure(raw,diag))
                    val denied=listOf("HTTP 401","HTTP 403","HTTP 429","HTTP 503","cooldown","denied").any{diag.contains(it,true)}
                    if(ok&&!denied&&i+1<attempts.size){runtimeMessage="Trying alternate episode reference (${i+2}/${attempts.size})…";render();attempt(i+1);return@runModule}
                    SourceLab.recordResolution(m.id,false);runtimeBusy=false;runtimeMessage="Stream extraction failed • ${if(ok)"No compatible direct media • $diag" else diag}";render();return@runModule
                }
                SourceLab.recordResolution(m.id,true);SourceLab.record(m.id,"extractStreamUrl","${streams.size} decoded media candidates");runtimeBusy=false;if(!store.incognito(p.id)){store.rememberModule(p.id,hit.first,hit.second);store.rememberModuleEpisode(p.id,hit.first,hit.second.id,ep.id)}
                runtimeMessage="${moduleChapters.size} episodes • ${streams.size} playable candidates";render();val kind=if(m.category.contains("anime",true))"anime" else "series"
                val index=moduleChapters.indexOfFirst{it.id==ep.id};moduleContinuation=Triple(hit,language,index)
                val t=Title(hit.first,hit.second.id,hit.second.title,kind,hit.second.synopsis,"",listOf(Episode(ep.id,ep.title,streams)),reviewed.base)
                PlaybackSession.data=PlaybackSession.Data(p,t,0, index>0,index>=0&&index+1<moduleChapters.size,moduleSessionCompleted,language)
                startActivityForResult(Intent(this,PlaybackActivity::class.java),701)
            }};attempt(0)
        }
        if(selectedLanguage!=null){resolve(selectedLanguage);return}
        InfinityPolicy.preferredLanguage(infinity.language(p.id),ep.sub,ep.dub)?.let{resolve(it);return}
        val choices=mutableListOf<SignatureDialog.Choice>();if(ep.sub)choices+=SignatureDialog.Choice("Sub / original"){resolve("sub")};if(ep.dub)choices+=SignatureDialog.Choice("Dub"){resolve("dub")};if(choices.isEmpty())choices+=SignatureDialog.Choice("Play"){resolve("sub")};SignatureDialog.show(this,"Playback language",ep.title,choices)
    }
    @Suppress("DEPRECATION") override fun onActivityResult(requestCode:Int,resultCode:Int,data:Intent?){
        super.onActivityResult(requestCode,resultCode,data)
        if(requestCode==UpdateCenter.INSTALL_REQUEST){updates.onInstallerResult(resultCode);return}
        if(requestCode==702){LibrarySnapshot.clear();if(resultCode==RESULT_OK&&data!=null&&data.getStringExtra("profile")==profile?.id){val source=data.getStringExtra("source");val id=data.getStringExtra("title");if(source!=null&&id!=null)openSavedTitle(source,id)};return}
        if(requestCode==703){val current=livePlayingId;livePlayingId=null;val step=data?.getIntExtra("channelStep",0)?:0;val m=liveSource;if(resultCode==RESULT_OK&&page=="Live"&&m!=null&&current!=null&&step in listOf(-1,1)){val index=liveChannels.indexOfFirst{it.id==current};if(index>=0)liveChannels.getOrNull(index+step)?.let{resolveLive(m,it)}};return}
        if(requestCode==704){val snapshot=exportSnapshot;val owner=exportOwner;exportSnapshot=null;exportOwner=null;val uri=data?.data;if(resultCode==RESULT_OK&&uri!=null&&snapshot!=null&&owner==profile?.id){reportIo.execute{val ok=runCatching{contentResolver.openOutputStream(uri,"w")?.use{it.write(snapshot.toByteArray(Charsets.UTF_8))}?:error("No output")}.isSuccess;main.post{if(!isDestroyed&&!isFinishing)SignatureDialog.show(this,if(ok)"Snapshot saved" else "Snapshot not saved","Local JSON only; cloud sync is not enabled.",emptyList())}}};return}
        if(requestCode!=701)return
        val plan=moduleContinuation;moduleContinuation=null
        if(resultCode!=RESULT_OK||plan==null||data==null||page!="ModuleTitle")return
        val step=data.getIntExtra("episodeStep",0);if(step !in listOf(-1,1))return
        moduleSessionCompleted=data.getIntExtra("completed",0).coerceIn(0,1000)
        val ep=moduleChapters.getOrNull(plan.third+step)?:return
        if(plan.second=="dub"&&!ep.dub||plan.second=="sub"&&!ep.sub){resolveModule(plan.first,ep);return}
        resolveModule(plan.first,ep,plan.second,true)
    }
    private fun openOmegaLibrary(p:Profile){
        val progress=store.titleProgress(p.id);val favorites=store.favorites(p.id);val queued=omega.queue(p.id).map{it.key}.toSet()
        val collectionKeys=infinity.collections(p.id).flatMap{it.entries}.map{it.key}.toSet()
        val saved=loaded.asSequence().filter{it.key in favorites||it.key in queued||it.key in collectionKeys||it.key in progress}.take(1000).mapNotNull{t->
            val e=OmegaPolicy.entry(t.source,t.id,t.name)?:return@mapNotNull null
            val pr=progress[e.key];InfinityPolicy.LibraryItem(e,t.art,t.kind,e.key in favorites,pr!=null,pr?.let{!it.completed&&it.position>0}==true,pr?.updated?:store.favoriteRevision(p.id,e.key),pr?.position?:0,pr?.duration?:0,pr?.completed==true)
        }.toList()
        LibrarySnapshot.set(p.id,saved)
        val ok=runCatching{startActivityForResult(Intent(this,OmegaLibraryActivity::class.java).putExtra("profile",p.id),702)}.isSuccess
        if(!ok)LibrarySnapshot.clear()
        if(!ok)SignatureDialog.show(this,"Compose library unavailable","The classic library is still available in My List.",emptyList())
    }
    private fun openSavedTitle(source:String,id:String){
        val p=profile?:return
        val hit=store.moduleTitles(p.id).firstOrNull{it.first==source&&it.second.id==id}
        if(hit!=null){openModule(hit);return}
        val direct=loaded.firstOrNull{it.source==source&&it.id==id}
        if(direct!=null)open(direct)else SignatureDialog.show(this,"Title unavailable","Refresh the original catalogue or enable its source. Kinetiq won't substitute a different title automatically.",emptyList())
    }
    private fun openCollections(){cancelModuleTask();selected=null;moduleHit=null;collectionId=null;collectionOffset=0;page="Collections";render()}
    private fun collectionName(p:Profile,existing:InfinityPolicy.Collection?=null,onSaved:()->Unit){
        TvKeyboard.show(this,if(existing==null)"New collection" else "Rename collection",existing?.name.orEmpty(),40,"Save"){name->
            val ok=if(existing==null)infinity.create(p.id,name)else infinity.rename(p.id,existing.id,name)
            if(ok)onSaved()else SignatureDialog.show(this,"Collection not saved","Use a unique nonempty name. Up to 20 collections per profile, subject to the local storage limit.",emptyList())
        }
    }
    private fun chooseCollection(p:Profile,entry:OmegaPolicy.Entry){
        if(OmegaPolicy.entry(entry.source,entry.id,entry.title)==null)return
        val choices=infinity.collections(p.id).map{c->SignatureDialog.Choice(c.name,c.entries.any{it.key==entry.key}){
            if(!infinity.toggleEntry(p.id,c.id,entry))SignatureDialog.show(this,"Collection full","Each collection holds up to 100 titles, with a combined local storage limit.",emptyList())else render()
        }}+SignatureDialog.Choice("+ Create collection"){collectionName(p){chooseCollection(p,entry)}}
        SignatureDialog.show(this,"Collections","Select a collection to add or remove this exact source title.",choices)
    }
    private fun collectionsScreen(body:LinearLayout,p:Profile){
        val collections=infinity.collections(p.id);val current=collections.firstOrNull{it.id==collectionId}
        if(current==null){collectionId=null;body.add(text("Collections",32f,true));body.add(text("${collections.size}/20 • Private to ${p.name}",15f));body.add(button("+ New collection"){collectionName(p){render()}},-1,48);collections.forEach{c->body.add(button("${c.name} • ${c.entries.size} titles"){collectionId=c.id;collectionOffset=0;render()}.apply{tag="focus:collection:${c.id}"},-1,52)};if(collections.isEmpty())body.add(text("Create a collection, then add titles from Title Space.",16f));return}
        body.add(text(current.name,32f,true));body.add(text("${current.entries.size}/100 titles • Original source identities",15f))
        val controls=row();controls.add(button("All collections"){collectionId=null;collectionOffset=0;render()},-2,46);controls.add(button("Rename"){collectionName(p,current){render()}},-2,46);controls.add(button("Delete"){SignatureDialog.show(this,"Delete collection","Remove this collection only? Favorites and watch history are kept.",listOf(SignatureDialog.Choice("Delete collection"){infinity.delete(p.id,current.id);collectionId=null;render()}),"Cancel")},-2,46);body.add(controls)
        collectionOffset=collectionOffset.coerceIn(0,((current.entries.size-1).coerceAtLeast(0)/12)*12)
        current.entries.drop(collectionOffset).take(12).forEach{e->val line=row();line.addView(button("${e.title} • ${e.source}"){openSavedTitle(e.source,e.id)}.apply{tag="focus:collection:entry:${e.key}"},LinearLayout.LayoutParams(0,dp(54),1f));line.add(button("Remove"){infinity.removeEntry(p.id,current.id,e.key);render()},100,48);body.add(line)}
        val nav=row();if(collectionOffset>0)nav.add(button("Previous"){collectionOffset-=12;render()},-2,46);if(collectionOffset+12<current.entries.size)nav.add(button("More"){collectionOffset+=12;render()},-2,46);body.add(nav)
    }
    private fun queueScreen(body:LinearLayout,p:Profile){
        val entries=omega.queue(p.id);queueOffset=queueOffset.coerceIn(0,((entries.size-1).coerceAtLeast(0)/12)*12)
        body.add(text("Up next",32f,true));body.add(text("${entries.size}/100 saved titles • Ordered, profile-specific watch queue. Select a title to resolve fresh playback through its original source.",15f))
        if(entries.isEmpty())body.add(text("Add titles from their information page.",18f))
        entries.drop(queueOffset).take(12).forEachIndexed{i,entry->
            val line=row();line.addView(button("${queueOffset+i+1}. ${entry.title} • ${entry.source}"){openSavedTitle(entry.source,entry.id)}.apply{tag="focus:queue:${entry.key}"},LinearLayout.LayoutParams(0,dp(54),1f))
            line.add(button("↑"){omega.move(p.id,entry.key,-1);render()}.apply{contentDescription="Move ${entry.title} earlier";isEnabled=queueOffset+i>0},50,48,2)
            line.add(button("↓"){omega.move(p.id,entry.key,1);render()}.apply{contentDescription="Move ${entry.title} later";isEnabled=queueOffset+i<entries.lastIndex},50,48,2)
            line.add(button("Remove"){omega.remove(p.id,entry.key);render()},92,48,2);body.add(line)
        }
        val nav=row();if(queueOffset>0)nav.add(button("Previous"){queueOffset-=12;render()},-2,46);if(queueOffset+12<entries.size)nav.add(button("More"){queueOffset+=12;render()},-2,46);body.add(nav)
        body.add(button("Back to My List"){page="My List";render()},-1,46)
    }
    private fun watchPlansScreen(body:LinearLayout,p:Profile){
        val plans=OmegaPolicy.plans(omega.plans(p.id),plansUpcoming,System.currentTimeMillis());plansOffset=plansOffset.coerceIn(0,((plans.size-1).coerceAtLeast(0)/12)*12)
        body.add(text("Watch plans",32f,true));body.add(text("Plan an appointment, not a synchronized streaming room. Invitations contain no stream link.",15f))
        val actions=row();actions.add(button("+ New plan"){editWatchPlan(p,null)},-2,48);actions.add(button(if(plansUpcoming)"Upcoming only" else "All plans"){plansUpcoming=!plansUpcoming;plansOffset=0;render()},-2,48);body.add(actions)
        if(plans.isEmpty())body.add(text("No matching watch plans.",18f))
        val formatter=java.time.format.DateTimeFormatter.ofPattern("EEE, dd MMM • HH:mm",java.util.Locale.getDefault()).withZone(java.time.ZoneId.systemDefault())
        plans.drop(plansOffset).take(12).forEach{plan->
            body.add(button("${plan.series} • Episode ${plan.episode}\n${formatter.format(java.time.Instant.ofEpochMilli(plan.start))}"){
                SignatureDialog.show(this,"Watch plan",OmegaPolicy.invitation(plan),listOf(
                    SignatureDialog.Choice("Search this title"){publicSearch(plan.series,false)},
                    SignatureDialog.Choice("Edit plan"){editWatchPlan(p,plan)},
                    SignatureDialog.Choice("Copy invitation"){val clipboard=getSystemService(CLIPBOARD_SERVICE) as android.content.ClipboardManager;clipboard.setPrimaryClip(android.content.ClipData.newPlainText("Kinetiq invitation",OmegaPolicy.invitation(plan)));SignatureDialog.show(this,"Invitation copied",choices=emptyList())},
                    SignatureDialog.Choice("Share invitation"){if(!runCatching{startActivity(Intent.createChooser(Intent(Intent.ACTION_SEND).setType("text/plain").putExtra(Intent.EXTRA_TEXT,OmegaPolicy.invitation(plan)),"Share watch plan"))}.isSuccess)SignatureDialog.show(this,"No share application","Use Copy invitation instead.",emptyList())},
                    SignatureDialog.Choice("Delete plan"){SignatureDialog.show(this,"Delete this watch plan?",choices=listOf(SignatureDialog.Choice("Delete"){omega.removePlan(p.id,plan.id);render()}),cancel="Cancel")}
                ))
            },-1,68)
        }
        val nav=row();if(plansOffset>0)nav.add(button("Previous"){plansOffset-=12;render()},-2,46);if(plansOffset+12<plans.size)nav.add(button("More"){plansOffset+=12;render()},-2,46);body.add(nav)
    }
    private fun editWatchPlan(p:Profile,old:OmegaPolicy.Plan?){
        var title=old?.series.orEmpty();var episode=old?.episode?:"1";var note=old?.note.orEmpty();var start=old?.start?:System.currentTimeMillis()+3600000L
        val zone=java.time.ZoneId.systemDefault();val format=java.time.format.DateTimeFormatter.ofPattern("uuuu-MM-dd HH:mm",java.util.Locale.ROOT).withResolverStyle(java.time.format.ResolverStyle.STRICT)
        fun editor(){if(isFinishing||isDestroyed||profile?.id!=p.id)return
            val date=format.format(java.time.Instant.ofEpochMilli(start).atZone(zone));SignatureDialog.show(this,if(old==null)"New watch plan" else "Edit watch plan","Local time: ${zone.id}",listOf(
                SignatureDialog.Choice("Title: ${title.ifBlank{"Enter title"}}"){TvKeyboard.show(this,"Title",title,160,"Apply"){title=it;editor()}},
                SignatureDialog.Choice("Episode: $episode"){TvKeyboard.show(this,"Episode or part",episode,100,"Apply"){episode=it;editor()}},
                SignatureDialog.Choice("Start: $date"){TvKeyboard.show(this,"Date YYYY-MM-DD HH:mm",date,16,"Apply"){val local=runCatching{java.time.LocalDateTime.parse(it,format)}.getOrNull();val offsets=local?.let{value->zone.rules.getValidOffsets(value)};val resolved=if(local!=null&&offsets?.size==1)local.atOffset(offsets.first()).toInstant().toEpochMilli()else null;if(resolved!=null&&resolved in 0..4102444800000L){start=resolved;editor()}else SignatureDialog.show(this,"Invalid or ambiguous time","Use YYYY-MM-DD HH:mm and a valid local time.",listOf(SignatureDialog.Choice("Try again"){editor()}))}},
                SignatureDialog.Choice("In one hour"){start=System.currentTimeMillis()+3600000L;editor()},
                SignatureDialog.Choice("Note: ${note.ifBlank{"Optional"}.take(60)}"){TvKeyboard.show(this,"Optional note",note,200,"Apply"){note=it;editor()}},
                SignatureDialog.Choice("Save plan"){if(omega.savePlan(p.id,title,episode,start,note,old)){plansOffset=0;render()}else SignatureDialog.show(this,"Plan not saved","Enter a title and episode.",listOf(SignatureDialog.Choice("Edit"){editor()}))}
            ),"Cancel")
        };editor()
    }
    private fun exportNexus(p:Profile){
        if(exportSnapshot!=null)return
        val snapshot=store.localNexusSnapshot(p.id);val bytes=snapshot.toByteArray(Charsets.UTF_8).size
        SignatureDialog.show(this,"Local Nexus snapshot","Export this profile's eligible opaque source identities, favorite changes and viewing progress as a private JSON file ($bytes bytes). URL-like IDs are omitted. No token, media or credential stores are read. This is a local snapshot, not an iOS import file or cloud synchronization.",listOf(SignatureDialog.Choice("Choose save location"){
            exportSnapshot=snapshot;exportOwner=p.id
            val ok=runCatching{startActivityForResult(Intent(Intent.ACTION_CREATE_DOCUMENT).addCategory(Intent.CATEGORY_OPENABLE).setType("application/json").putExtra(Intent.EXTRA_TITLE,"Kinetiq-Nexus-snapshot.json"),704)}.isSuccess
            if(!ok){exportSnapshot=null;exportOwner=null;SignatureDialog.show(this,"No file picker","This Fire OS installation has no compatible document provider. Your data remains local and unchanged.",emptyList())}
        }),"Cancel")
    }
    private fun playerPreferences(body:LinearLayout,p:Profile){
        body.add(text("Signature Player",24f,true))
        body.add(button("Module playback language: ${infinity.language(p.id).label}"){SignatureDialog.show(this,"Module playback language","Use this preference when the episode offers it. Direct Sub and Dub buttons always override it.",InfinityPolicy.Language.entries.map{l->SignatureDialog.Choice(l.label,l==infinity.language(p.id)){infinity.setLanguage(p.id,l);render()}})},-1,46)
        body.add(button("Quick Deck • ${store.quickDeck(p.id).size} pins"){QuickDeckEditor.show(this,store,p.id){render()}},-1,46)
        body.add(button("Default playback speed: ${store.playbackSpeed(p.id)}x"){SignatureDialog.show(this,"Playback speed",choices=PlayerPersonalization.speeds.map{v->SignatureDialog.Choice("${v}x",store.playbackSpeed(p.id)==v){store.setPlaybackSpeed(p.id,v);render()}})},-1,46)
        body.add(button("Default video aspect: ${if(store.fillVideo(p.id))"Fill" else "Fit"}"){SignatureDialog.show(this,"Video aspect",choices=listOf(false,true).map{fill->SignatureDialog.Choice(if(fill)"Fill (crop)" else "Fit (no crop)",store.fillVideo(p.id)==fill){store.setFillVideo(p.id,fill);render()}})},-1,46)
        for(forward in listOf(false,true)){val label=if(forward)"Forward seek" else "Backward seek";body.add(button("$label: ${store.seekStep(p.id,forward)}s"){SignatureDialog.show(this,label,choices=listOf(5,10,15,30,60).map{v->SignatureDialog.Choice("${v}s",store.seekStep(p.id,forward)==v){store.setSeekStep(p.id,forward,v);render()}})},-1,46)}
        body.add(button("Binge Guard: ${store.bingeLimit(p.id).takeIf{it>0}?.let{"$it episodes"}?:"Off"}"){SignatureDialog.show(this,"Binge Guard", "Pause automatic next episode after the selected number of completed episodes in one player session.", (0..3).map{v->SignatureDialog.Choice(if(v==0)"Off" else "$v episode(s)",store.bingeLimit(p.id)==v){store.setBingeLimit(p.id,v);render()}})},-1,46)
        body.add(button("Incognito playback: ${if(store.incognito(p.id))"On" else "Off"}"){store.toggleIncognito(p.id);render()},-1,46)
        for(audio in listOf(true,false)){val label=if(audio)"Preferred audio" else "Preferred subtitles";val current=if(audio)store.preferredAudio(p.id) else store.preferredSubtitle(p.id);val languages=listOf("" to "Automatic","en" to "English","de" to "German","tr" to "Turkish","ja" to "Japanese")+(if(audio)emptyList()else listOf("off" to "Off"));body.add(button("$label: ${languages.firstOrNull{it.first==current}?.second?:"Automatic"}"){SignatureDialog.show(this,label,choices=languages.map{(code,name)->SignatureDialog.Choice(name,code==current){store.setTrackLanguage(p.id,audio,code);render()}})},-1,46)}
    }
    private fun insightsScreen(body:LinearLayout,p:Profile){
        val summary=store.viewingSummary(p.id);body.add(text("Viewing Insights",32f,true));body.add(text("${p.name} • Local profile ledger",16f));val stats=row();listOf("Started" to summary.started,"Completed" to summary.completed,"In progress" to summary.inProgress,"Favorites" to summary.favorites).forEach{(label,n)->val c=col();c.background=rounded(panel);c.setPadding(dp(12),dp(12),dp(12),dp(12));c.add(text(n.toString(),32f,true).apply{setTextColor(Themes.current.accent)});c.add(text(label,14f));stats.addView(c,LinearLayout.LayoutParams(0,dp(90),1f).apply{setMargins(dp(4),dp(4),dp(4),dp(4))})};body.add(stats);body.add(text("Counts reflect recorded episode progress, not total time spent watching. Incognito sessions are excluded.",14f));body.add(text("Scene bookmarks • ${store.sceneCount(p.id)}",20f,true));val bySource=store.favoriteSources(p.id);if(bySource.isNotEmpty()){body.add(text("Favorites by source",22f,true));bySource.take(30).forEach{(source,count)->body.add(text("$source • $count",16f))}};body.add(button("My List"){page="My List";render()},-1,48);body.add(button("Back to settings"){page="Settings";render()},-1,48)
    }
    private fun styleChip(v:TextView,selected:Boolean){
        if(!premiumUi())return
        v.background=StateListDrawable().apply{
            addState(intArrayOf(android.R.attr.state_focused),rounded(Color.WHITE,presentation().chipRadius))
            addState(intArrayOf(),rounded(if(selected)Themes.mix(ink,Themes.current.accent,.25f) else Color.TRANSPARENT,presentation().chipRadius,if(selected)Themes.current.accent else 0))
        }
        v.setTextColor(android.content.res.ColorStateList(arrayOf(intArrayOf(android.R.attr.state_focused),intArrayOf()),intArrayOf(Color.BLACK,Color.WHITE)))
    }
    private fun settings(body:LinearLayout,p:Profile){
        screenHeader(body,"KINETIQ / PREFERENCES","Settings","Personalize the experience for ${p.name}.")
        val tabs=row();OmegaPolicy.Settings.entries.forEach{group->tabs.add(button(group.label){settingsGroup=group;render()}.apply{tag="focus:settings:${group.name}";if(settingsGroup==group)setTextColor(Themes.current.accent);styleChip(this,settingsGroup==group)},-2,46,3)};body.add(HorizontalScrollView(this).apply{isHorizontalScrollBarEnabled=false;addView(tabs)},-1,54,0)
        body.add(text(settingsGroup.label,24f,true))
        val firstSetting=body.childCount
        when(settingsGroup){
            OmegaPolicy.Settings.EXPERIENCE->{
                body.add(button("TV layout: ${store.tvLayout(p.id).label}"){chooseLayout(p)}.apply{tag="focus:settings:layout"},-1,46)
                body.add(button("Navigation: ${if(store.sideNavigation(p.id))"Sidebar" else "Top bar"}"){store.setSideNavigation(p.id,!store.sideNavigation(p.id));render()}.apply{tag="focus:settings:navigation"},-1,46)
                body.add(button("Appearance: ${Themes.current.name}"){page="Appearance";render()}.apply{tag="focus:settings:appearance"},-1,46)
                body.add(button("RGB Studio: ${if(store.rgb(p.id)!=null)"On" else "Off"}"){rgbStudio(p)}.apply{tag="focus:settings:rgb"},-1,46)
                body.add(button("Reduce motion: ${if(store.reduceMotion(p.id))"On" else "Off"}"){store.toggleMotion(p.id);render()}.apply{tag="focus:settings:motion"},-1,46)
                body.add(button("Keep Signature branding across themes: ${if(store.keepSignature(p.id))"On" else "Off"}"){store.toggleSignature(p.id);render()}.apply{tag="focus:settings:branding"},-1,46)
                body.add(button("Use theme navigation default"){store.setSideNavigation(p.id,experience().sidebar);render()}.apply{tag="focus:settings:navdefault"},-1,46)
                body.add(text("Theme-native follows the experience’s preferred poster wall or cinematic presentation. Explicit Cinematic and Library layouts remain available.",14f))
            }
            OmegaPolicy.Settings.PLAYER->{
                body.add(button("Automatic same-episode recovery: ${if(store.autoRecovery(p.id))"On" else "Off"}"){store.toggleRecovery(p.id);render()},-1,46)
                body.add(button("Subtitle size: ${store.subtitleSize(p.id)}%"){SignatureDialog.show(this,"Subtitle size",choices=PlayerPersonalization.sizes.map{v->SignatureDialog.Choice("$v%",store.subtitleSize(p.id)==v){store.setSubtitleSize(p.id,v);render()}})},-1,46)
                body.add(button("Autoplay: ${if(store.autoplay(p.id))"On" else "Off"}"){store.toggleAutoplay(p.id);render()},-1,46)
                body.add(button("Quality: ${PlayerPersonalization.qualityLabel(store.quality(p.id))}"){SignatureDialog.show(this,"Quality preference",choices=PlayerPersonalization.qualities.map{v->SignatureDialog.Choice(PlayerPersonalization.qualityLabel(v),store.quality(p.id)==v){store.setQuality(p.id,v);render()}})},-1,46)
                playerPreferences(body,p)

            }
            OmegaPolicy.Settings.PROFILE->{
                body.add(button("Viewing Insights"){page="Insights";render()},-1,46);body.add(button("Collections"){openCollections()},-1,46);body.add(button("Save recent searches: ${if(infinity.enabled(p.id))"On" else "Off"}"){infinity.toggle(p.id);render()},-1,46);body.add(button("Clear recent searches"){SignatureDialog.show(this,"Clear recent searches","Only this profile’s recent searches.",listOf(SignatureDialog.Choice("Clear"){infinity.clear(p.id);render()}),"Cancel")},-1,46)
                body.add(button("Spoiler Shield: ${store.spoilerDepth(p.id).label}"){SignatureDialog.show(this,"Spoiler Shield","Hide unwatched episode metadata or protect all episodes and About until revealed.",SpoilerShield.Depth.entries.map{v->SignatureDialog.Choice(v.label,store.spoilerDepth(p.id)==v){store.setSpoilerDepth(p.id,v);render()}})},-1,46)
                body.add(button("Edit profile: ${p.name}"){editName(p)},-1,46)
                body.add(button("Language / Sprache / Dil: ${p.language}"){val langs=arrayOf("English","Deutsch","Türkçe");SignatureDialog.show(this,"Language",choices=langs.mapIndexed{i,label->SignatureDialog.Choice(label,p.language==listOf("en","de","tr")[i]){store.editProfile(p,p.name,listOf("en","de","tr")[i]);profile=store.profiles().first{it.id==p.id};render()}})},-1,46)
                body.add(button("Nexus • Local continuity status"){val (f,w)=store.syncInventory(p.id);SignatureDialog.show(this,"Kinetiq Nexus","${p.name}: $f favorites • $w progress records with portable identities. Cloud linking is not enabled. Existing local history is preserved.",emptyList())},-1,46)
                body.add(button("Clear watch history"){SignatureDialog.show(this,"Clear watch history","Clear only this profile’s progress?",listOf(SignatureDialog.Choice("Clear history"){store.clearHistory(p.id);render()}),"Cancel")},-1,46)
                body.add(button("Delete profile"){SignatureDialog.show(this,"Delete profile","Delete ${p.name} and its local history/list?",listOf(SignatureDialog.Choice("Delete profile"){store.deleteProfile(p);showProfiles()}),"Cancel")},-1,46)
                body.add(button("Up next • ${omega.queue(p.id).size} titles"){page="UpNext";queueOffset=0;render()},-1,46)
                body.add(button("Watch plans"){page="WatchPlans";plansOffset=0;render()},-1,46)
                body.add(button("Resume last profile on launch: ${if(omega.resumeProfile())"On" else "Off"}"){omega.setResumeProfile(!omega.resumeProfile());render()},-1,46)
                body.add(button("Export local Nexus snapshot"){exportNexus(p)},-1,46)
                body.add(button("Clear recently watched live channels"){SignatureDialog.show(this,"Clear recent channels","Only this profile’s recent channel list.",listOf(SignatureDialog.Choice("Clear"){omega.clearRecents(p.id);render()}),"Cancel")},-1,46)
            }
            OmegaPolicy.Settings.SOURCES->{
                body.add(button("Automatic AniList metadata: ${if(metadataVault.autoAniList())"On" else "Off"}"){metadataVault.toggleAniList();render()},-1,46)
                body.add(button("TMDB metadata: ${if(metadataVault.hasToken())"Configured" else "Not configured"}"){tmdbSettings()},-1,46)
                body.add(button("Kinetiq Modules • ${moduleList.size} candidates"){page="Modules";selected=null;render()},-1,46)
                body.add(button("+ Add catalogue"){addSource()},-1,46)
                body.add(button("Refresh catalogues"){refresh()},-1,46)
                store.sources().forEach{s->body.add(button("${s.name}  •  ${Policy.host(s.url)}"){SignatureDialog.show(this,"Remove catalogue","Remove this catalogue for all profiles?",listOf(SignatureDialog.Choice("Remove"){store.removeSource(s);refresh()}),"Cancel")},-1,46)}

            }
            OmegaPolicy.Settings.SYSTEM->{
                body.add(button("About & credits"){page="Credits";render()}.apply{tag="focus:settings:credits"},-1,46)
                body.add(button("Update Center${if(updates.offer!=null)" • Update available" else ""}"){page="Updates";selected=null;render();updates.automaticCheck()},-1,46)
                body.add(button("SourceLab • Provider diagnostics"){showSourceLab()},-1,46)
                body.add(button("Developer reports • Send diagnostics"){openReports()},-1,46)
                body.add(button("Isolated runtime diagnostics"){runtimeDiagnostic()},-1,46)
                body.add(button("HTTPS broker diagnostic"){networkDiagnostic()},-1,46)
                body.add(button("Direct playback diagnostic"){SignatureDialog.show(this,"Direct playback diagnostic","Play a public Google MP4 or Apple HLS developer sample. This bypasses module extraction and does not add a catalogue or watch history.",listOf(SignatureDialog.Choice("Test MP4"){testDirect("https://storage.googleapis.com/gtv-videos-bucket/sample/BigBuckBunny.mp4","video/mp4")},SignatureDialog.Choice("Test HLS"){testDirect("https://devstreaming-cdn.apple.com/videos/streaming/examples/bipbop_4x3/bipbop_4x3_variant.m3u8","application/x-mpegURL")}),"Cancel")},-1,46)
                body.add(button("Memory status / trim artwork cache"){val am=getSystemService(ACTIVITY_SERVICE) as android.app.ActivityManager;val memory=android.app.ActivityManager.MemoryInfo();am.getMemoryInfo(memory);SignatureDialog.show(this,"Device memory","Available system RAM: ${memory.availMem/1048576} MiB • app memory class ${am.memoryClass} MiB\nLow-memory browsing: $lowMemory",listOf(SignatureDialog.Choice("Clear artwork RAM cache"){artworkLoader.trimMemory(true)}))},-1,46)
            }
        }
        if(premiumUi())for(i in firstSetting until body.childCount){
            val v=body.getChildAt(i) as? TextView?:continue
            if(!v.isClickable||!v.isFocusable)continue
            v.gravity=Gravity.CENTER_VERTICAL;v.setPadding(dp(16),dp(4),dp(16),dp(4));v.textSize=15f
            v.background=StateListDrawable().apply{addState(intArrayOf(android.R.attr.state_focused),rounded(Color.WHITE,presentation().radius));addState(intArrayOf(),rounded(Themes.mix(cinemaInk(),Color.WHITE,.065f),presentation().radius))}
            v.setTextColor(android.content.res.ColorStateList(arrayOf(intArrayOf(android.R.attr.state_focused),intArrayOf()),intArrayOf(Color.BLACK,0xffe6e7ea.toInt())))
            if(v.tag==null&&settingsGroup!=OmegaPolicy.Settings.SOURCES)v.tag="focus:settings:${settingsGroup.name}:$i"
        }
        body.add(text("Kinetiq  •  ${updates.version} (${updates.build})  •  Fire OS 7 / API 28",14f))
    }
    private fun appearanceScreen(body:LinearLayout,p:Profile){
        screenHeader(body,"EXPERIENCE ENGINE","Choose your experience","14 visual identities. Your profile, watch history, sources and Signature player stay intact.")
        val columns=ExperiencePresentation.galleryColumns(contentWidthDp());val gap=6
        val width=((contentWidthDp()-columns*gap*2)/columns).coerceAtLeast(100)
        val cards=Themes.all.map{theme->
            val spec=ExperiencePresentation.spec(theme.id);val active=theme.id==Themes.current.id
            col().apply{
                id=View.generateViewId();tag="focus:appearance:${theme.id}";isFocusable=true;isClickable=true
                contentDescription=theme.name+(if(active)", selected" else "")
                background=StateListDrawable().apply{
                    addState(intArrayOf(android.R.attr.state_focused),rounded(Themes.mix(theme.backdrop,Color.WHITE,.15f),spec.radius,Color.WHITE))
                    addState(intArrayOf(),rounded(Themes.mix(theme.backdrop,Color.WHITE,.07f),spec.radius,if(active)theme.accent else 0))
                }
                setPadding(dp(8),dp(8),dp(8),dp(8));styleFocus(this,artCard=true)
                setOnClickListener{if(theme.id!=Themes.current.id)chooseTheme(p,theme.id)}
                val sample=FrameLayout(this@MainActivity).apply{
                    background=GradientDrawable(GradientDrawable.Orientation.TL_BR,intArrayOf(Themes.mix(theme.backdrop,theme.accent,.40f),theme.backdrop));clipToOutline=true
                    val title=text("K",34f,true).apply{gravity=Gravity.CENTER;setTextColor(theme.accent);typeface=Typeface.create(spec.heroFont,Typeface.BOLD)}
                    addView(title,FrameLayout.LayoutParams(-1,-1))
                    val swatch=View(this@MainActivity).apply{setBackgroundColor(theme.accent)}
                    addView(swatch,FrameLayout.LayoutParams(-1,dp(3),Gravity.BOTTOM))
                }
                add(sample,-1,76,0)
                add(text(theme.name,15f,true).apply{maxLines=2;ellipsize=android.text.TextUtils.TruncateAt.END},-1,48,0)
                add(text(if(active)"Selected • ${spec.label}" else spec.label,12f).apply{maxLines=2;ellipsize=android.text.TextUtils.TruncateAt.END;setTextColor(0xffd0d2d8.toInt())},-1,40,0)
            }
        }
        // Gallery widths include all margins and padding. No artwork or network work is needed.
        cardGrid(body,cards,columns,width-12,190)
        body.add(button("Back to settings"){page="Settings";render()},-2,46)
    }
    private fun chooseTheme(p:Profile,id:String){if(store.rgb(p.id)==null){store.setTheme(p.id,id);render();return};SignatureDialog.show(this,"RGB Studio is active","Disable RGB Studio when changing the theme?",listOf(SignatureDialog.Choice("Yes"){store.setRgb(p.id,null);store.setTheme(p.id,id);render()},SignatureDialog.Choice("No"){store.setTheme(p.id,id);render()}),"Cancel")}
    private fun rgbStudio(p:Profile){SignatureDialog.show(this,"RGB Studio","Set an independent accent color. Use six hexadecimal digits.",listOf(SignatureDialog.Choice("Enter color"){TvKeyboard.show(this,"RGB hex color",String.format(java.util.Locale.ROOT,"%06X",(store.rgb(p.id)?:Themes.current.accent) and 0xffffff),6,"Apply"){v->if(v.matches(Regex("[0-9A-Fa-f]{6}"))){store.setRgb(p.id,Color.parseColor("#$v"));render()}else SignatureDialog.show(this,"Invalid color","Use six hexadecimal digits.",listOf(SignatureDialog.Choice("Try again"){rgbStudio(p)}))}},SignatureDialog.Choice("Disable RGB Studio"){store.setRgb(p.id,null);render()}),"Cancel")}

    private fun showSourceLab(sourceId:String?=null){
        val rows=SourceLab.snapshot().filterKeys{sourceId==null||it==sourceId}
        SignatureDialog.show(this,"Kinetiq SourceLab","Session-only diagnostics. Handler completion is not playback certification. No URLs, cookies or credentials are recorded. Select a provider for its latest stages.",rows.entries.map{(source,stages)->SignatureDialog.Choice(source){SignatureDialog.show(this,source,(stages.entries.map{(stage,result)->"$stage: $result"}+listOfNotNull(SourceLab.resolutionSummary(source))).joinToString("\n"),emptyList())}}+SignatureDialog.Choice("Send developer report"){openReports()}+SignatureDialog.Choice("Clear session diagnostics"){SourceLab.clear();showSourceLab()})
    }
    private fun testDirect(url:String,mime:String){play(Title("diagnostic","sample","Player diagnostic","live","","",listOf(Episode("test","Public sample",listOf(Stream(url,"Sample",mime)))),url),0)}
    private fun networkDiagnostic(){
        if(runtimeBusy||moduleBusy)return
        runtimeProbe.network(ReviewedModule("async function searchResults(){const r=await fetch('https://raw.githubusercontent.com/Haimiya612/Kinetiq-Modules/main/repository.json');if(!r.ok)throw Error('HTTP');const data=await r.json();return {count:data.modules.length};}","https://raw.githubusercontent.com",1024*1024,15000),"searchResults","[]"){ok,raw->
            if(!isDestroyed&&!isFinishing){val count=if(ok)runCatching{org.json.JSONObject(raw).getInt("count")}.getOrNull()else null;SignatureDialog.show(this,if(count!=null)"HTTPS diagnostic passed" else "HTTPS diagnostic failed",if(count!=null)"Isolated QuickJS fetched the Kinetiq repository index through the native HTTPS broker: $count entries. This does not certify external providers." else raw.take(220),emptyList())}
        }
    }
    private fun runtimeDiagnostic(){runtimeProbe.run("async function searchResults(q){const a=await Promise.resolve({title:q});return [{id:'fixture',title:a?.title,href:'fixture'}];}","searchResults","Kinetiq"){ok,result->if(!isDestroyed&&!isFinishing)SignatureDialog.show(this,if(ok)"Runtime diagnostic passed" else "Runtime diagnostic failed",if(ok)"Isolated JavaScript handler returned a result. Networking and provider playback are not certified." else result,emptyList())}}
    private fun openReports(){reportPreview=null;reportPage=0;reportStatus="";selected=null;moduleHit=null;page="Reports";render()}
    private fun reportSettings(){
        var endpoint=reports.endpoint;var code=""
        fun editor(){SignatureDialog.show(this,"Developer report destination","Use the private Cloudflare Worker and upload code supplied by the developer. The upload code is stored in Android Keystore-protected storage.",listOf(
            SignatureDialog.Choice("Endpoint: ${endpoint.ifBlank{"Enter endpoint"}}"){TvKeyboard.show(this,"HTTPS Worker endpoint",endpoint,200,"Apply"){endpoint=it;editor()}},
            SignatureDialog.Choice(if(code.isBlank())"Enter upload code" else "Replace entered upload code"){TvKeyboard.show(this,"Developer upload code","",128,"Apply",privateInput=true){code=it;editor()}},
            SignatureDialog.Choice("Save"){val ok=runCatching{reports.configure(endpoint.trim(),code.trim())}.isSuccess;code="";reportStatus=if(ok)"Destination configured." else "Invalid endpoint/code or secure storage unavailable.";reportPreview=null;render()}
        ),"Cancel")};editor()
    }
    private fun reportScreen(body:LinearLayout){
        body.add(text("Developer reports",30f,true));body.add(text("Optional, manual diagnostic upload. No account tokens, stream URLs, cookies, watch history, profiles, search terms or raw logcat. Includes app build, device model, Android SDK, signing fingerprint prefix and selected SourceLab/updater stages. Report retention: 7 days on the configured developer Worker.",16f));body.add(text(reportStatus,16f))
        body.add(text(if(reports.configured())"Destination: ${reports.endpoint}" else "No developer endpoint configured.",15f))
        if(!reportBusy){body.add(button("Configure destination"){reportSettings()},-1,46);body.add(button("Prepare report preview"){reportPreview=reports.preview(updates,moduleList.map{it.id}.toSet());reportPage=0;reportStatus="Review the exact payload below before sending.";render()},-1,46)}
        val payload=reportPreview
        if(payload!=null){body.add(text("Exact report payload",19f,true));if(!reportBusy&&reports.configured())body.add(button("Send reviewed report"){SignatureDialog.show(this,"Send report?","Send only the displayed diagnostic data to ${reports.endpoint}?",listOf(SignatureDialog.Choice("Send"){reportBusy=true;reportStatus="Uploading…";render();reportIo.execute{val result=runCatching{reports.upload(payload)};main.post{if(!isDestroyed&&!isFinishing){reportBusy=false;reportStatus=result.fold({"Report sent. Give the developer this ID: $it"},{"Upload failed. Check destination, upload code and connection."});if(page=="Reports")render()}}}}),"Cancel")},-1,50);val pages=payload.lines().chunked(14);reportPage=reportPage.coerceIn(0,pages.lastIndex);body.add(text("Preview ${reportPage+1}/${pages.size}",15f,true));body.add(text(pages[reportPage].joinToString("\n"),13f));val nav=row();if(reportPage>0)nav.add(button("Previous preview page"){reportPage--;render()},220,46);if(reportPage<pages.lastIndex)nav.add(button("Next preview page"){reportPage++;render()},220,46);body.add(nav)}
        if(reports.lastId.isNotBlank())body.add(text("Last report ID: ${reports.lastId}",16f,true));if(!reportBusy)body.add(button("Remove destination and upload code"){reports.clear();reportPreview=null;reportStatus="Local report configuration removed.";render()},-1,46);body.add(button("Back"){page="Settings";render()},160,46)
    }
    private fun creditsScreen(body:LinearLayout){
        screenHeader(body,"KINETIQ","About & credits","Kinetiq FireOS • ${updates.version} (${updates.build})")
        body.add(Themes.header(this,large=true,keepSignature=true),-2,58,4)
        body.add(text("The Movie Database",22f,true),-1,38,2)
        val logo=Title("credits","tmdb-logo","TMDB","movie","","https://thumb.wikimedia.org/wikipedia/commons/thumb/8/89/Tmdb.new.logo.svg/330px-Tmdb.new.logo.svg.png",emptyList())
        body.add(art(logo,110,80,false,false).apply{scaleType=ImageView.ScaleType.FIT_CENTER;contentDescription="TMDB logo"},110,80,2)
        body.add(text("This product uses the TMDB API but is not endorsed or certified by TMDB.",15f))
        body.add(text("TMDB logo: Travis Bell, via Wikimedia Commons (CC BY-SA 4.0).",12f))
        body.add(text("creativecommons.org/licenses/by-sa/4.0/ • themoviedb.org",12f))
        body.add(button("Back to Settings"){page="Settings";render()}.apply{tag="focus:credits:back";primaryAction(this)},-2,46)
    }
    private fun updateScreen(body:LinearLayout){
        body.add(Themes.header(this,large=true,keepSignature=store.keepSignature(profile!!.id)),-2,56)
        screenHeader(body,"SYSTEM","Update Center","Installed: ${updates.version} • build ${updates.build}")
        val pending=updates.installationPending();val offer=updates.offer
        val stage=col().apply{setPadding(dp(16),dp(10),dp(16),dp(10));background=rounded(Themes.mix(ink,Themes.current.accent,.09f),experience().radius)}
        stage.add(text(if(pending)"INSTALLATION PENDING" else if(updates.busy)"IN PROGRESS" else if(updates.isReady())"VERIFIED • READY TO INSTALL" else if(offer!=null)"UPDATE AVAILABLE" else "RELEASE STATUS",12f,true).apply{setTextColor(Themes.current.accent);letterSpacing=.07f},-1,24,0)
        stage.add(text(updates.status,18f),-1,-2,2)
        if(offer!=null){stage.add(text("Kinetiq ${offer.version} • build ${offer.build}",24f,true),-1,-2,2);stage.add(text("${if(offer.test) "Test APK" else "Stable APK"} • ${(offer.bytes+1048575)/1048576} MB • matching signer",14f),-1,30,0)}
        if(updates.busy)stage.add(ProgressBar(this,null,android.R.attr.progressBarStyleHorizontal).apply{val value=updates.downloadProgress;isIndeterminate=value==null;max=100;progress=value?:0;progressTintList=android.content.res.ColorStateList.valueOf(Themes.current.accent)},-1,5,4)
        if(!updates.busy&&pending&&updates.hasConfirmation())stage.add(button("Continue installation"){updates.continueConfirmation()}.apply{tag="focus:update:primary";primaryAction(this)},-1,50)
        else if(!updates.busy&&!pending&&offer!=null)stage.add(button(if(updates.isReady())"Install update" else "Download & install"){updates.primaryAction()}.apply{tag="focus:update:primary";primaryAction(this)},-1,50)
        if(updates.canCancelInstallation())stage.add(button("Cancel pending installation / retry"){updates.cancelInstallation()}.apply{tag=if(updates.hasConfirmation())"focus:update:cancel" else "focus:update:primary"},-1,48)
        body.add(stage,-1,-2,2)
        if(offer!=null)body.add(button("Release information"){SignatureDialog.show(this,"Release information",offer.notes.take(2500),emptyList())},-1,48)
        if(offer!=null&&!updates.isReady()&&!updates.busy&&!pending)body.add(button("Download only"){updates.download()},-1,48)
        if(updates.isReady()&&!updates.busy&&!pending)body.add(button("Standard installer (fallback)"){updates.installFallback()},-1,48)
        if(!updates.busy&&!pending){
            body.add(button("Auto-download stable updates: ${if(updates.autoDownload)"On" else "Off"}"){updates.setAutoDownload(!updates.autoDownload);render()},-1,48)
            body.add(button("Check for updates"){updates.check()}.apply{tag=if(offer==null)"focus:update:primary" else "focus:update:check"},-1,48)
            body.add(button("Install permission for Kinetiq"){updates.requestPermission()},-1,48)
            body.add(button("Clear temporary APK"){updates.clean()},-1,48)
        }
        body.add(text("Signing certificate: ${updates.signerPrefix}",14f));body.add(button("Updater diagnostics"){showSourceLab("updater")}.apply{tag="focus:update:diagnostics"},-1,48);body.add(button("Send developer report"){openReports()}.apply{tag="focus:update:report"},-1,48)
        body.add(text("Updates retain profiles and require the same signing certificate. Fire OS must approve installation. Auto-download never installs automatically. If Fire OS blocks both installers, use the matching release APK via Downloader without uninstalling Kinetiq.",15f));body.add(button("Back"){page="Settings";render()},160,48)
    }
    override fun dispatchKeyEvent(event:android.view.KeyEvent):Boolean {
        val rail=navRailHost;val focus=currentFocus
        if(event.action==android.view.KeyEvent.ACTION_DOWN&&event.keyCode==android.view.KeyEvent.KEYCODE_DPAD_RIGHT&&rail!=null&&focus!=null&&isDescendant(focus,rail)){
            val explicit=focus.nextFocusRightId.takeIf{it!=View.NO_ID&&it!=0}?.let{window.decorView.findViewById<View>(it)}
            val previous=navReturnView?.takeIf{v->v.isAttachedToWindow&&v.isShown&&v.isFocusable&&navContent?.let{isDescendant(v,it)}==true}
            val first=navContent?.getFocusables(View.FOCUS_FORWARD)?.firstOrNull{it.isClickable&&it.isShown}
            if((explicit?:previous?:first)?.requestFocus()==true)return true
        }
        return super.dispatchKeyEvent(event)
    }
    private fun backFromSearch(){
        val destination=searchReturnPage
        val restore=destination in listOf("Home","Movies","Series","Anime")&&homeSearchOwner==profile?.id
        val focus=homeSearchReturnFocus;val y=homeSearchReturnScroll
        homeSearchOwner=null;homeSearchReturnFocus=null;homeSearchReturnScroll=0
        cancelModuleTask();page=searchReturnPage?:"Home";searchReturnPage=null;render()
        if(restore){val scroll=activeScroll;scroll?.post{if(activeScroll===scroll&&page==destination){scroll.scrollTo(0,y);focus?.let{window.decorView.findViewWithTag<View>(it)?.requestFocus()}}}}
    }
    override fun onBackPressed(){if(profile==null){super.onBackPressed();return};if(selected!=null){closeDirectTitle()}else if(page=="ModuleTitle"){returnFromModuleTitle()}else if(page=="ModuleSearch"){backFromSearch()}else if(page=="HomeShelf"){backFromHomeShelf()}else if(page in listOf("Discovery","Live","PublicMetadata")){cancelModuleTask();page="Home";render()}else if(page=="Collections"){if(collectionId!=null){collectionId=null;collectionOffset=0;render()}else{page="My List";render()}}else if(page in listOf("Modules","Updates","Reports","Insights","WatchPlans","UpNext","Credits","Appearance")){page="Settings";render()}else if(page!="Home"){page="Home";render()}else showProfiles()}
}
