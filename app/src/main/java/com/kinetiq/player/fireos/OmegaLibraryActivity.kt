package com.kinetiq.player.fireos

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.tv.material3.*

/** Lazy, remote-first display of the active profile's exact source titles. */
class OmegaLibraryActivity : ComponentActivity() {
    private lateinit var loader:ArtworkLoader
    @OptIn(ExperimentalTvMaterial3Api::class)
    override fun onCreate(savedInstanceState:Bundle?) {
        super.onCreate(savedInstanceState)
        val store=Store(this);val omega=OmegaStore(this);val infinity=InfinityStore(this)
        val profile=store.profiles().firstOrNull{it.id==intent.getStringExtra("profile")}?:run{finish();return}
        val theme=Themes.all.firstOrNull{it.id==store.theme(profile.id)}?:Themes.signature
        val accent=store.rgb(profile.id)?:theme.accent
        val favoriteKeys=store.favorites(profile.id);val progress=store.titleProgress(profile.id)
        val modules=store.moduleTitles(profile.id).mapNotNull{(source,media)->
            val entry=OmegaPolicy.entry(source,media.id,media.title)?:return@mapNotNull null
            val pr=progress[entry.key];val fallback=store.lastModuleEpisode(profile.id,source,media.id)?.let{store.progress(profile.id,Policy.key(source,media.id,it))};val actual=pr?:fallback
            InfinityPolicy.LibraryItem(entry,media.artwork,"module",entry.key in favoriteKeys,actual!=null,actual?.let{it.position>0&&!it.completed}==true,actual?.updated?:store.favoriteRevision(profile.id,entry.key),actual?.position?:0,actual?.duration?:0,actual?.completed==true)
        }
        val queue=omega.queue(profile.id);val collections=infinity.collections(profile.id)
        val existing=(modules+LibrarySnapshot.get(profile.id)).distinctBy{it.entry.key}
        val byKey=existing.associateBy{it.entry.key}
        fun item(entry:OmegaPolicy.Entry)=byKey[entry.key]?:InfinityPolicy.LibraryItem(entry,favorite=entry.key in favoriteKeys)
        val favorites=existing.filter{it.favorite};val history=existing.filter{it.watched};val queueItems=queue.map{item(it)}
        val collectionItems=collections.flatMap{it.entries}.distinctBy{it.key}.map{item(it)}
        loader=ArtworkLoader(this,MetadataVault(this))
        window.decorView.systemUiVisibility=View.SYSTEM_UI_FLAG_FULLSCREEN or View.SYSTEM_UI_FLAG_HIDE_NAVIGATION or View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
        fun select(e:OmegaPolicy.Entry){setResult(Activity.RESULT_OK,Intent().putExtra("profile",profile.id).putExtra("source",e.source).putExtra("title",e.id));finish()}
        setContent{
            MaterialTheme(colorScheme=darkColorScheme(background=Color(theme.backdrop),surface=Color(theme.panel),primary=Color(accent),onSurface=Color.White)){
                var tab by rememberSaveable{mutableStateOf(0)}
                var sortName by rememberSaveable{mutableStateOf(InfinityPolicy.LibrarySort.SAVED.name)}
                var query by rememberSaveable{mutableStateOf("")}
                var source by rememberSaveable{mutableStateOf<String?>(null)}
                var collectionId by rememberSaveable{mutableStateOf<String?>(null)}
                var compact by rememberSaveable{mutableStateOf(true)}
                var onlyActive by rememberSaveable{mutableStateOf(true)}
                val initial=remember{FocusRequester()}
                val sort=InfinityPolicy.LibrarySort.entries.firstOrNull{it.name==sortName}?:InfinityPolicy.LibrarySort.SAVED
                val selectedCollection=collections.firstOrNull{it.id==collectionId}
                val tabEntries=when(tab){0->favorites;1->if(onlyActive)history.filter{it.inProgress}else history;2->queueItems;else->selectedCollection?.entries?.map{item(it)}?:collectionItems}
                val entriesForTab=remember(tabEntries,query,source,sort){InfinityPolicy.filter(tabEntries,query,source,sort)}
                Column(Modifier.fillMaxSize().background(Color(theme.backdrop)).padding(horizontal=24.dp,vertical=14.dp)){
                    Row(Modifier.fillMaxWidth(),verticalAlignment=Alignment.CenterVertically){Column{Text("K I N E T I Q",color=Color(accent),fontSize=17.sp);Text("Library · ${profile.name}",fontSize=28.sp,color=Color.White)};Spacer(Modifier.weight(1f));Button(onClick={finish()}){Text("Back")}}
                    Row(Modifier.fillMaxWidth().padding(vertical=7.dp),horizontalArrangement=Arrangement.spacedBy(8.dp),verticalAlignment=Alignment.CenterVertically){
                        listOf("Favorites","Continue watching","Up next","Collections").forEachIndexed{i,name->Button(onClick={tab=i;source=null;query="";sortName=if(i==1)InfinityPolicy.LibrarySort.RECENT.name else InfinityPolicy.LibrarySort.SAVED.name},modifier=if(i==0)Modifier.focusRequester(initial) else Modifier){Text(if(tab==i)"• $name" else name)}}
                    }
                    LaunchedEffect(Unit){runCatching{initial.requestFocus()}}
                    Row(Modifier.fillMaxWidth().padding(bottom=6.dp),horizontalArrangement=Arrangement.spacedBy(7.dp),verticalAlignment=Alignment.CenterVertically){
                        Button(onClick={TvKeyboard.show(this@OmegaLibraryActivity,"Filter library",query,100,"Apply"){query=it}}){Text(if(query.isBlank())"Filter title" else query.take(18),maxLines=1)}
                        Button(onClick={val sources=tabEntries.map{it.entry.source}.distinct().sorted();SignatureDialog.show(this@OmegaLibraryActivity,"Library source",choices=listOf(SignatureDialog.Choice("All sources",source==null){source=null})+sources.map{s->SignatureDialog.Choice(s,source==s){source=s}})}){Text(if(source==null)"All sources" else source.orEmpty().take(17),maxLines=1)}
                        Button(onClick={SignatureDialog.show(this@OmegaLibraryActivity,"Library sort",choices=InfinityPolicy.LibrarySort.entries.map{s->SignatureDialog.Choice(s.label,sort==s){sortName=s.name}})}){Text(sort.label)}
                        Button(onClick={compact=!compact}){Text(if(compact)"Compact" else "Large")}
                    }
                    if(tab==1)Button(onClick={onlyActive=!onlyActive}){Text(if(onlyActive)"In progress only" else "All watch history")}
                    if(tab==3)Button(onClick={SignatureDialog.show(this@OmegaLibraryActivity,"Select collection",choices=listOf(SignatureDialog.Choice("All collections",collectionId==null){collectionId=null})+collections.map{c->SignatureDialog.Choice(c.name,c.id==collectionId){collectionId=c.id}})}){Text(selectedCollection?.name?:"All collections",maxLines=1)}
                    Text("${entriesForTab.size} / ${tabEntries.size} titles · Exact source identities",fontSize=13.sp,color=Color(0xffc7c8ce))
                    if(entriesForTab.isEmpty())Text("No matching titles. Add titles in the main app or change the filters.",modifier=Modifier.padding(top=16.dp),fontSize=17.sp,color=Color.White)
                    else key(tab,sortName,source,query,compact,collectionId,onlyActive){LazyVerticalGrid(columns=GridCells.Adaptive(if(compact)124.dp else 175.dp),modifier=Modifier.weight(1f),contentPadding=PaddingValues(8.dp),horizontalArrangement=Arrangement.spacedBy(12.dp),verticalArrangement=Arrangement.spacedBy(12.dp)){
                        items(entriesForTab,key={it.entry.key}){media->
                            Card(onClick={select(media.entry)},modifier=Modifier.fillMaxWidth()){
                                val height=if(compact)160 else 210
                                if(media.artwork.isNotBlank()){val density=resources.displayMetrics.density;AndroidView(factory={loader.view(Title(media.entry.source,media.entry.id,media.entry.title,if(media.kind=="module")"series" else media.kind,"",media.artwork,emptyList(),if(media.kind=="module")"module" else null),((if(compact)135 else 180)*density).toInt(),(height*density).toInt(),null,false).apply{scaleType=ImageView.ScaleType.FIT_CENTER}},modifier=Modifier.fillMaxWidth().height(height.dp))}
                                else Box(Modifier.fillMaxWidth().height(height.dp).background(Color(theme.panel)),contentAlignment=Alignment.Center){Text("K",color=Color(accent),fontSize=40.sp)}
                                Column(Modifier.padding(8.dp)){Text(media.entry.title,maxLines=2,overflow=TextOverflow.Ellipsis,fontSize=14.sp);Text(media.entry.source,maxLines=1,overflow=TextOverflow.Ellipsis,fontSize=11.sp);if(media.watched){val pct=InfinityPolicy.percent(media.position,media.duration);if(pct!=null){Box(Modifier.fillMaxWidth().padding(top=5.dp).height(3.dp).background(Color(0xff49515a))){Box(Modifier.fillMaxWidth(pct/100f).height(3.dp).background(Color(accent)))};Text(if(media.completed)"Last episode completed" else "$pct% of last episode",fontSize=10.sp,color=Color(0xffc7c8ce))}}}
                            }
                        }
                    }}
                }
            }
        }
    }
    override fun onTrimMemory(level:Int){super.onTrimMemory(level);if(::loader.isInitialized)loader.trimMemory(level>=android.content.ComponentCallbacks2.TRIM_MEMORY_RUNNING_LOW)}
    override fun onDestroy(){if(::loader.isInitialized)loader.close();if(isFinishing)LibrarySnapshot.clear();super.onDestroy()}
}
