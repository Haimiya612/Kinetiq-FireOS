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

/** An independent, opt-in Compose TV library screen. No new player or runtime instance. */
class OmegaLibraryActivity : ComponentActivity() {
    private lateinit var loader:ArtworkLoader
    @OptIn(ExperimentalTvMaterial3Api::class)
    override fun onCreate(savedInstanceState:Bundle?) {
        super.onCreate(savedInstanceState)
        val store=Store(this);val omega=OmegaStore(this)
        val profile=store.profiles().firstOrNull{it.id==intent.getStringExtra("profile")}?:run{finish();return}
        val theme=Themes.all.firstOrNull{it.id==store.theme(profile.id)}?:Themes.signature
        val accent=store.rgb(profile.id)?:theme.accent
        val entries=store.moduleTitles(profile.id)
        val favoriteKeys=store.favorites(profile.id)
        val favorites=entries.filter{Policy.key(it.first,it.second.id,"") in favoriteKeys}
        val history=entries.filter{store.lastModuleEpisode(profile.id,it.first,it.second.id)!=null}
        val byKey=entries.associateBy{Policy.key(it.first,it.second.id,"")}
        val queue=omega.queue(profile.id)
        loader=ArtworkLoader(this,MetadataVault(this))
        window.decorView.systemUiVisibility=View.SYSTEM_UI_FLAG_FULLSCREEN or View.SYSTEM_UI_FLAG_HIDE_NAVIGATION or View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
        fun select(e:OmegaPolicy.Entry){setResult(Activity.RESULT_OK,Intent().putExtra("profile",profile.id).putExtra("source",e.source).putExtra("title",e.id));finish()}
        setContent{
            MaterialTheme(colorScheme=darkColorScheme(background=Color(theme.backdrop),surface=Color(theme.panel),primary=Color(accent),onSurface=Color.White)){
                var tab by rememberSaveable{mutableStateOf(0)}
                val initial=remember{FocusRequester()}
                val entriesForTab=when(tab){0->favorites.mapNotNull{OmegaPolicy.entry(it.first,it.second.id,it.second.title)};1->history.mapNotNull{OmegaPolicy.entry(it.first,it.second.id,it.second.title)};else->queue}
                Column(Modifier.fillMaxSize().background(Color(theme.backdrop)).padding(horizontal=28.dp,vertical=20.dp)){
                    Text("K I N E T I Q",color=Color(accent),fontSize=19.sp)
                    Text("Library · ${profile.name}",fontSize=30.sp,color=Color.White)
                    Row(Modifier.fillMaxWidth().padding(vertical=10.dp),horizontalArrangement=Arrangement.spacedBy(12.dp),verticalAlignment=Alignment.CenterVertically){
                        listOf("Favorites","Continue watching","Up next").forEachIndexed{i,name->Button(onClick={tab=i},modifier=if(i==0)Modifier.focusRequester(initial) else Modifier){Text(if(tab==i)"• $name" else name)}}
                        Spacer(Modifier.weight(1f));Button(onClick={finish()}){Text("Back")}
                    }
                    LaunchedEffect(Unit){runCatching{initial.requestFocus()}}
                    Text("${entriesForTab.size} saved titles · Compose TV preview",fontSize=14.sp,color=Color(0xffc7c8ce))
                    if(entriesForTab.isEmpty())Text("Nothing saved here yet. Add a title in the main app.",modifier=Modifier.padding(top=20.dp),fontSize=19.sp,color=Color.White)
                    else key(tab){LazyVerticalGrid(columns=GridCells.Adaptive(140.dp),modifier=Modifier.weight(1f),contentPadding=PaddingValues(8.dp),horizontalArrangement=Arrangement.spacedBy(12.dp),verticalArrangement=Arrangement.spacedBy(12.dp)){
                        items(entriesForTab,key={it.key}){entry->
                            Card(onClick={select(entry)},modifier=Modifier.fillMaxWidth()){
                                val media=byKey[entry.key]?.second
                                if(media!=null){val density=resources.displayMetrics.density;AndroidView(factory={loader.view(Title(entry.source,entry.id,entry.title,"series","",media.artwork,emptyList(),"module"),(150*density).toInt(),(185*density).toInt(),null,false).apply{scaleType=ImageView.ScaleType.FIT_CENTER}},modifier=Modifier.fillMaxWidth().height(185.dp))}
                                else Box(Modifier.fillMaxWidth().height(185.dp).background(Color(theme.panel)),contentAlignment=Alignment.Center){Text("K",color=Color(accent),fontSize=40.sp)}
                                Column(Modifier.padding(9.dp)){Text(entry.title,maxLines=2,overflow=TextOverflow.Ellipsis,fontSize=15.sp);Text(entry.source,maxLines=1,overflow=TextOverflow.Ellipsis,fontSize=11.sp)}
                            }
                        }
                    }}
                }
            }
        }
    }
    override fun onTrimMemory(level:Int){super.onTrimMemory(level);if(::loader.isInitialized)loader.trimMemory(level>=android.content.ComponentCallbacks2.TRIM_MEMORY_RUNNING_LOW)}
    override fun onDestroy(){if(::loader.isInitialized)loader.close();super.onDestroy()}
}
