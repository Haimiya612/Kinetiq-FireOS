package com.kinetiq.player.fireos

import android.app.Activity
import android.graphics.Color
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.Gravity
import android.view.KeyEvent
import android.view.View
import android.view.WindowManager
import android.widget.FrameLayout
import android.widget.LinearLayout
import android.widget.TextView
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.common.PlaybackException
import androidx.media3.common.C
import androidx.media3.common.util.UnstableApi
import androidx.media3.datasource.okhttp.OkHttpDataSource
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.exoplayer.source.DefaultMediaSourceFactory
import androidx.media3.ui.PlayerView

@androidx.annotation.OptIn(UnstableApi::class)
class PlaybackActivity : Activity() {
    private lateinit var data: PlaybackSession.Data
    private lateinit var store: Store
    private lateinit var view: PlayerView
    private lateinit var heading: TextView
    private lateinit var controls: LinearLayout
    private lateinit var overlay: LinearLayout
    private lateinit var timeline: android.widget.ProgressBar
    private lateinit var clock: TextView
    private lateinit var playToggle: TextView
    private val hideControls=Runnable { if(player?.isPlaying==true && modal?.isShowing!=true) overlay.visibility=View.GONE }
    private var player: ExoPlayer?=null
    private var episode=0
    private var server=0
    private var undo: Int?=null
    private var recoveryUsed=false
        private var lastPosition=0L
    private var failed=false
    private var modal: android.app.Dialog?=null
    private var finishedEpisode=false
    private var completedInSession=0
    private val main=Handler(Looper.getMainLooper())
    private var ticks=0
    private val tick=object:Runnable{override fun run(){updateTransport();if(++ticks%5==0)save();main.postDelayed(this,1000)}}
    private fun current()=data.title.episodes[episode]
    private fun key()=data.title.episodeKey(current())
    private fun dp(v:Int)=(v*resources.displayMetrics.density+0.5f).toInt()
    override fun onCreate(state:Bundle?){super.onCreate(state);val session=PlaybackSession.data;if(session==null){finish();return};data=session;completedInSession=session.completedInSession;store=Store(this);episode=state?.getInt("episode")?.coerceIn(data.title.episodes.indices)?:data.episodeIndex;server=state?.getInt("server")?.coerceIn(current().streams.indices)?:0;lastPosition=state?.getLong("pos")?:resume();window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);window.decorView.systemUiVisibility=5894
        val root=FrameLayout(this).apply{setBackgroundColor(Color.BLACK)}
        view=PlayerView(this).apply{useController=false;setShowBuffering(PlayerView.SHOW_BUFFERING_WHEN_PLAYING);isFocusable=false}
        root.addView(view,FrameLayout.LayoutParams(-1,-1));applySubStyle()
        overlay=LinearLayout(this).apply{orientation=LinearLayout.VERTICAL;setPadding(dp(20),dp(10),dp(20),dp(14));setBackgroundColor(0xe6111720.toInt())}
        heading=TextView(this).apply{setTextColor(Color.WHITE);textSize=18f};overlay.addView(heading)
        clock=TextView(this).apply{setTextColor(0xffc7d7e8.toInt());textSize=14f};overlay.addView(clock)
        timeline=android.widget.ProgressBar(this,null,android.R.attr.progressBarStyleHorizontal).apply{max=1000;progressTintList=android.content.res.ColorStateList.valueOf(Themes.signature.accent)};overlay.addView(timeline,LinearLayout.LayoutParams(-1,dp(8)))
        val scroller=android.widget.HorizontalScrollView(this).apply{isHorizontalScrollBarEnabled=false;isFillViewport=false}
        controls=LinearLayout(this).apply{orientation=LinearLayout.HORIZONTAL};scroller.addView(controls);overlay.addView(scroller)
        root.addView(overlay,FrameLayout.LayoutParams(-1,-2,Gravity.BOTTOM));setContentView(root);buildControls();reveal();main.postDelayed(tick,1000)

    }
    private fun reveal(focus:Boolean=true){overlay.visibility=View.VISIBLE;main.removeCallbacks(hideControls);main.postDelayed(hideControls,7000);if(focus)playToggle.requestFocus()}
    private fun updateTransport(){val p=player?:return;val d=p.duration;val pos=p.currentPosition.coerceAtLeast(0);playToggle.text=if(p.isPlaying)"Pause" else "Play";timeline.progress=if(d>0)(pos.toDouble()/d*1000).toInt().coerceIn(0,1000)else 0;clock.text=if(d>0)"${time(pos)} / ${time(d)}" else "LIVE / ${time(pos)}"}
    private fun time(ms:Long):String{val sec=ms/1000;return if(sec>=3600)String.format(java.util.Locale.ROOT,"%d:%02d:%02d",sec/3600,sec/60%60,sec%60)else String.format(java.util.Locale.ROOT,"%02d:%02d",sec/60,sec%60)}
    private fun resume()=if(data.title.kind=="live"||store.incognito(data.profile.id))0L else store.progress(data.profile.id,key())?.takeUnless{it.completed}?.position?:0L
    private fun label() { heading.text="${data.title.name}  •  ${current().label}  •  ${current().streams[server].label}" }
    private fun action(label:String,doIt:()->Unit):TextView{val b=TextView(this).apply{text=label;setTextColor(Color.WHITE);textSize=15f;gravity=Gravity.CENTER;setPadding(dp(13),0,dp(13),0);isFocusable=true;isClickable=true;setBackgroundColor(0xff282930.toInt());setOnFocusChangeListener{_,focused->setBackgroundColor(if(focused)Themes.signature.focus else 0xff282930.toInt())};setOnClickListener{doIt();reveal(false)}};controls.addView(b,LinearLayout.LayoutParams(-2,dp(43)).apply{rightMargin=dp(5)});return b}
    private fun buildControls(){controls.removeAllViews();label();playToggle=action("Pause"){player?.let{if(it.isPlaying)it.pause() else it.play()};updateTransport()};action("−${store.seekStep(data.profile.id,false)}s"){player?.seekBack()};action("+${store.seekStep(data.profile.id,true)}s"){player?.seekForward()};action("Back"){finish()};if(episode>0||data.modulePrevious)action("Previous"){if(data.modulePrevious)continueModule(-1) else changeEpisode(episode-1)};if(episode+1<data.title.episodes.size||data.moduleNext)action("Next"){nextEpisode()};if(current().streams.size>1)action("Servers"){servers()};if(undo!=null)action("Undo"){val old=undo!!;undo=null;switch(old,false)};action("Audio / Subs"){tracks()};action("SubStudio"){subStyle()};action("Fit / Fill"){view.resizeMode=if(view.resizeMode==androidx.media3.ui.AspectRatioFrameLayout.RESIZE_MODE_FIT)androidx.media3.ui.AspectRatioFrameLayout.RESIZE_MODE_ZOOM else androidx.media3.ui.AspectRatioFrameLayout.RESIZE_MODE_FIT};action("Speed"){prompt("Playback speed",choices=listOf(.75f,1f,1.25f,1.5f,2f).map{speed->SignatureDialog.Choice("${speed}x",player?.playbackParameters?.speed==speed){player?.setPlaybackSpeed(speed)}})};action("Quality"){prompt("Quality preference",choices=listOf(1080,720,480).map{q->SignatureDialog.Choice("${q}p",store.quality(data.profile.id)==q){store.setQuality(data.profile.id,q);player?.let{it.trackSelectionParameters=it.trackSelectionParameters.buildUpon().setMaxVideoSize(Int.MAX_VALUE,q).build()}}})};action("Retry"){start(lastPosition)}}
    private fun prompt(title:String,message:String="",choices:List<SignatureDialog.Choice>){modal?.setOnDismissListener(null);modal?.dismiss();modal=SignatureDialog.show(this,title,message,choices);modal?.setOnDismissListener{reveal()}}
    private fun servers(){prompt("Choose server","Same episode • ${current().label}",current().streams.mapIndexed{i,stream->SignatureDialog.Choice(stream.label,i==server){switch(i)}})}
    private fun applySubStyle(){view.subtitleView?.let{v->v.setFractionalTextSize(.0533f*store.subtitleSize(data.profile.id)/100f);v.setStyle(androidx.media3.ui.CaptionStyleCompat(Color.WHITE,if(store.subtitleBackground(data.profile.id))Color.BLACK else Color.TRANSPARENT,Color.TRANSPARENT,androidx.media3.ui.CaptionStyleCompat.EDGE_TYPE_OUTLINE,Color.BLACK,null))}}
    private fun subStyle(){prompt("Subtitle appearance",choices=listOf(80,100,125,150).map{v->SignatureDialog.Choice("Size $v%",store.subtitleSize(data.profile.id)==v){store.setSubtitleSize(data.profile.id,v);applySubStyle()}}+SignatureDialog.Choice("Background: ${if(store.subtitleBackground(data.profile.id))"On" else "Off"}"){store.toggleSubtitleBackground(data.profile.id);applySubStyle()})}
    private fun tracks(){
        val p=player?:return
        val groups=p.currentTracks.groups.filter{it.type==C.TRACK_TYPE_AUDIO||it.type==C.TRACK_TYPE_TEXT}
        val choices=mutableListOf<SignatureDialog.Choice>()
        choices+=SignatureDialog.Choice("Audio • Automatic",p.trackSelectionParameters.overrides.values.none{it.type==C.TRACK_TYPE_AUDIO}){if(player===p)p.trackSelectionParameters=p.trackSelectionParameters.buildUpon().clearOverridesOfType(C.TRACK_TYPE_AUDIO).setTrackTypeDisabled(C.TRACK_TYPE_AUDIO,false).build()}
        groups.filter{it.type==C.TRACK_TYPE_AUDIO}.forEach{g->for(i in 0 until g.length){if(g.isTrackSupported(i)){val f=g.getTrackFormat(i);choices+=SignatureDialog.Choice("Audio • ${f.label?:f.language?:"Track ${i+1}"}",g.isTrackSelected(i)){if(player===p)p.trackSelectionParameters=p.trackSelectionParameters.buildUpon().setTrackTypeDisabled(g.type,false).setOverrideForType(androidx.media3.common.TrackSelectionOverride(g.mediaTrackGroup,i)).build()}}}}
        choices+=SignatureDialog.Choice("Subtitles • Off",C.TRACK_TYPE_TEXT in p.trackSelectionParameters.disabledTrackTypes){if(player===p)p.trackSelectionParameters=p.trackSelectionParameters.buildUpon().clearOverridesOfType(C.TRACK_TYPE_TEXT).setTrackTypeDisabled(C.TRACK_TYPE_TEXT,true).build()}
        choices+=SignatureDialog.Choice("Subtitles • Automatic",false){if(player===p)p.trackSelectionParameters=p.trackSelectionParameters.buildUpon().clearOverridesOfType(C.TRACK_TYPE_TEXT).setTrackTypeDisabled(C.TRACK_TYPE_TEXT,false).build()}
        groups.filter{it.type==C.TRACK_TYPE_TEXT}.forEach{g->for(i in 0 until g.length){if(g.isTrackSupported(i)){val f=g.getTrackFormat(i);choices+=SignatureDialog.Choice("Subtitle • ${f.label?:f.language?:"Track ${i+1}"}",g.isTrackSelected(i)){if(player===p)p.trackSelectionParameters=p.trackSelectionParameters.buildUpon().setTrackTypeDisabled(g.type,false).setOverrideForType(androidx.media3.common.TrackSelectionOverride(g.mediaTrackGroup,i)).build()}}}}
        prompt("Audio & subtitles","Select available tracks for this stream.",choices)
    }
    private fun switch(next:Int,recordUndo:Boolean=true){if(next==server)return;save();val pos=lastPosition;if(recordUndo)undo=server;server=next;buildControls();start(pos)}
    private fun continueModule(step:Int){save();setResult(RESULT_OK,android.content.Intent().putExtra("episodeStep",step).putExtra("completed",completedInSession));finish()}
    private fun nextEpisode(){if(data.moduleNext)continueModule(1) else if(episode+1<data.title.episodes.size)changeEpisode(episode+1)}
    private fun changeEpisode(i:Int){save();episode=i;server=0;undo=null;recoveryUsed=false;finishedEpisode=false;lastPosition=resume();buildControls();start(lastPosition)}
    private fun start(position:Long){release();failed=false;finishedEpisode=false;lastPosition=position;SourceLab.record(data.title.source,"Media3","Preparing media");SourceLab.record(data.title.source,"Video frame","Not rendered yet");val stream=current().streams[server];val factory=DefaultMediaSourceFactory(OkHttpDataSource.Factory(data.title.moduleOrigin?.let{ModuleBridge.mediaClient(stream.url,headers=stream.headers)}?:Network.client)).setLoadErrorHandlingPolicy(object: androidx.media3.exoplayer.upstream.DefaultLoadErrorHandlingPolicy(){override fun getRetryDelayMsFor(info: androidx.media3.exoplayer.upstream.LoadErrorHandlingPolicy.LoadErrorInfo):Long {val code=generateSequence<Throwable>(info.exception){it.cause}.filterIsInstance<androidx.media3.datasource.HttpDataSource.InvalidResponseCodeException>().firstOrNull()?.responseCode;return if(code in listOf(401,403,429,503)||generateSequence<Throwable>(info.exception){it.cause}.any{it.message=="Source cooldown active"}) C.TIME_UNSET else super.getRetryDelayMsFor(info)}});val p=ExoPlayer.Builder(this).setMediaSourceFactory(factory).setSeekBackIncrementMs(store.seekStep(data.profile.id,false)*1000L).setSeekForwardIncrementMs(store.seekStep(data.profile.id,true)*1000L).build();player=p;view.player=p;p.trackSelectionParameters=p.trackSelectionParameters.buildUpon().setMaxVideoSize(Int.MAX_VALUE,store.quality(data.profile.id)).apply{store.preferredAudio(data.profile.id).takeIf{it.isNotBlank()}?.let{setPreferredAudioLanguage(it)};store.preferredSubtitle(data.profile.id).takeIf{it.isNotBlank()}?.let{if(it=="off")setTrackTypeDisabled(C.TRACK_TYPE_TEXT,true) else setPreferredTextLanguage(it)}}.build();val m=MediaItem.Builder().setUri(stream.url).apply{if(stream.mime.isNotBlank())setMimeType(stream.mime);setSubtitleConfigurations(stream.subtitles.map{s->MediaItem.SubtitleConfiguration.Builder(android.net.Uri.parse(s.url)).setLanguage(s.language).setMimeType(s.mime).build()})}.build();p.setMediaItem(m);if(position>0&&data.title.kind!="live")p.seekTo(position);p.addListener(object:Player.Listener{override fun onIsPlayingChanged(isPlaying:Boolean){if(isPlaying&&player===p)SourceLab.record(data.title.source,"Media3","Playing (Media3 isPlaying)")} ;override fun onRenderedFirstFrame(){if(player===p)SourceLab.record(data.title.source,"Video frame","First video frame rendered")};override fun onPlaybackStateChanged(state:Int){if(state==Player.STATE_READY&&player===p)SourceLab.record(data.title.source,"Media3","Ready (not necessarily playing)");if(state==Player.STATE_ENDED&&!finishedEpisode){finishedEpisode=true;save(true);completedInSession++;if(data.title.kind!="live"&&store.autoplay(data.profile.id)&&(episode+1<data.title.episodes.size||data.moduleNext))main.post{if(player===p&&!isFinishing){val limit=store.bingeLimit(data.profile.id);if(limit>0&&completedInSession>=limit){reveal();prompt("Binge Guard","You completed $completedInSession episodes in this session.",listOf(SignatureDialog.Choice("Continue watching"){completedInSession=0;nextEpisode()},SignatureDialog.Choice("Return to title"){finish()}))}else nextEpisode()}}}};override fun onPlayerError(error:PlaybackException){if(player!==p||isFinishing)return;save();failed=true;val code=generateSequence<Throwable>(error){it.cause}.filterIsInstance<androidx.media3.datasource.HttpDataSource.InvalidResponseCodeException>().firstOrNull()?.responseCode;val blocked=generateSequence<Throwable>(error){it.cause}.any{it.message=="Source cooldown active"};SourceLab.record(data.title.source,"Media3",SourceLab.playback(code,error.errorCode))
        if(!recoveryUsed&&!blocked&&code !in listOf(401,403,429,503)&&store.autoRecovery(data.profile.id)){
            val next=current().streams.indices.firstOrNull{it!=server&&Network.gate.remaining(current().streams[it].url)==0L}
            if(next!=null){recoveryUsed=true;main.post{if(player===p&&!isFinishing){undo=server;server=next;buildControls();start(lastPosition)}};return}
        }
        val message=when(code){401,403->"Access denied by provider. No automatic retry.";429,503->"Provider unavailable or rate limited. Try later.";else->"Playback failed (${error.errorCodeName}). Choose another authorized server or retry."};reveal();val choices=mutableListOf<SignatureDialog.Choice>();if(!blocked&&code !in listOf(401,403,429,503)&&Network.gate.remaining(stream.url)==0L)choices+=SignatureDialog.Choice("Retry"){start(lastPosition)};if(!blocked&&current().streams.size>1&&code !in listOf(401,403,429,503))choices+=SignatureDialog.Choice("Choose another server"){servers()};choices+=SignatureDialog.Choice("Return to title"){finish()};prompt("Playback stopped",message+"\n"+SourceLab.playback(code,error.errorCode)+" • Settings → SourceLab",choices)}});p.prepare();p.playWhenReady=true;reveal();playToggle.requestFocus()}
    private fun save(complete:Boolean=finishedEpisode){val p=player?:return;val duration=p.duration;val pos=p.currentPosition;if(duration>0&&pos>=0&&!failed&&data.title.kind!="live"){lastPosition=pos;if(!store.incognito(data.profile.id))store.writeProgress(data.profile.id,key(),pos,duration,complete)}}
    private fun release(){modal?.setOnDismissListener(null);modal?.dismiss();modal=null;main.removeCallbacks(hideControls);view.player=null;player?.release();player=null}
    override fun onStart(){super.onStart();if(::data.isInitialized&&player==null)start(lastPosition)}
    override fun onStop(){if(::data.isInitialized){save();release()};super.onStop()}
    override fun onSaveInstanceState(out:Bundle){if(::data.isInitialized){save();out.putInt("episode",episode);out.putInt("server",server);out.putLong("pos",lastPosition)};super.onSaveInstanceState(out)}
    override fun onDestroy(){main.removeCallbacksAndMessages(null);if(::view.isInitialized)release();if(isFinishing&&::data.isInitialized&&PlaybackSession.data===data)PlaybackSession.data=null;super.onDestroy()}
    override fun dispatchKeyEvent(event:KeyEvent):Boolean{if(event.action==KeyEvent.ACTION_DOWN&&player!=null){if(event.keyCode in listOf(KeyEvent.KEYCODE_DPAD_UP,KeyEvent.KEYCODE_DPAD_DOWN,KeyEvent.KEYCODE_DPAD_LEFT,KeyEvent.KEYCODE_DPAD_RIGHT) && overlay.visibility!=View.VISIBLE){reveal();return true};if(overlay.visibility==View.VISIBLE)reveal(false);when(event.keyCode){KeyEvent.KEYCODE_MEDIA_PLAY_PAUSE->{val p=player!!;if(p.isPlaying)p.pause() else p.play();return true};KeyEvent.KEYCODE_MEDIA_REWIND->{player!!.seekBack();return true};KeyEvent.KEYCODE_MEDIA_FAST_FORWARD->{player!!.seekForward();return true};KeyEvent.KEYCODE_DPAD_CENTER->{if(overlay.visibility!=View.VISIBLE){reveal();return true}}}};return super.dispatchKeyEvent(event)}
}
