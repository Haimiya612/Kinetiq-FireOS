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
    private lateinit var omega:OmegaStore
    private var liveRecorded=false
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
    private val recovery=MirrorRecovery()
    private var lastPosition=0L
    private var lastSeek:Long?=null
    private var resumePlaying=true
    private var muted=false
    private var audioMemory:TrackContinuity.Identity?=null
    private var subtitleMemory:TrackContinuity.Identity?=null
    private var subtitleMode:String?=null // null = profile default; off/auto/manual = explicit session selection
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
    override fun onCreate(state:Bundle?){super.onCreate(state);val session=PlaybackSession.data;if(session==null){finish();return};data=session;completedInSession=session.completedInSession;store=Store(this);omega=OmegaStore(this);episode=state?.getInt("episode")?.coerceIn(data.title.episodes.indices)?:data.episodeIndex;server=state?.getInt("server")?.coerceIn(current().streams.indices)?:0;lastPosition=state?.getLong("pos")?:resume();resumePlaying=state?.getBoolean("playing",true)?:true;window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);window.decorView.systemUiVisibility=5894
        val root=FrameLayout(this).apply{setBackgroundColor(Color.BLACK)}
        view=PlayerView(this).apply{useController=false;setShowBuffering(PlayerView.SHOW_BUFFERING_WHEN_PLAYING);isFocusable=false}
        root.addView(view,FrameLayout.LayoutParams(-1,-1));applySubStyle();applyAspect()
        overlay=LinearLayout(this).apply{orientation=LinearLayout.VERTICAL;setPadding(dp(20),dp(10),dp(20),dp(14));background=android.graphics.drawable.GradientDrawable(android.graphics.drawable.GradientDrawable.Orientation.TOP_BOTTOM,intArrayOf(0x99101720.toInt(),0xf3090e15.toInt()))}
        heading=TextView(this).apply{setTextColor(Color.WHITE);textSize=22f;setTypeface(null,android.graphics.Typeface.BOLD);maxLines=2};overlay.addView(heading)
        clock=TextView(this).apply{setTextColor(0xffc7d7e8.toInt());textSize=14f};overlay.addView(clock)
        timeline=android.widget.ProgressBar(this,null,android.R.attr.progressBarStyleHorizontal).apply{max=1000;progressTintList=android.content.res.ColorStateList.valueOf(Themes.signature.accent)};overlay.addView(timeline,LinearLayout.LayoutParams(-1,dp(16)))
        timeline.isFocusable=data.title.kind!="live";timeline.contentDescription="Playback timeline • Left and right to seek, OK to jump";timeline.setOnFocusChangeListener{_,focused->timeline.alpha=if(focused)1f else .8f};timeline.setOnKeyListener{_,key,event->if(event.action!=KeyEvent.ACTION_DOWN)false else when(key){KeyEvent.KEYCODE_DPAD_LEFT->{seekRelative(-store.seekStep(data.profile.id,false));true};KeyEvent.KEYCODE_DPAD_RIGHT->{seekRelative(store.seekStep(data.profile.id,true));true};KeyEvent.KEYCODE_DPAD_CENTER,KeyEvent.KEYCODE_ENTER->{seekPanel();true};else->false}}
        val scroller=android.widget.HorizontalScrollView(this).apply{isHorizontalScrollBarEnabled=false;isFillViewport=false}
        controls=LinearLayout(this).apply{orientation=LinearLayout.HORIZONTAL};scroller.addView(controls);overlay.addView(scroller)
        root.addView(overlay,FrameLayout.LayoutParams(-1,-2,Gravity.BOTTOM));setContentView(root);buildControls();reveal();main.postDelayed(tick,1000)

    }
    private fun reveal(focus:Boolean=true){overlay.visibility=View.VISIBLE;main.removeCallbacks(hideControls);main.postDelayed(hideControls,7000);if(focus)playToggle.requestFocus()}
    private fun updateTransport(){val p=player?:return;val d=p.duration;val pos=p.currentPosition.coerceAtLeast(0);playToggle.text=if(p.playWhenReady)"Pause" else "Play";timeline.progress=if(d>0)(pos.toDouble()/d*1000).toInt().coerceIn(0,1000)else 0;clock.text=if(d>0)"${time(pos)} / ${time(d)}   •   ${time((d-pos).coerceAtLeast(0))} remaining" else if(data.title.kind=="live")"LIVE • ${time(pos)}" else "Preparing playback"}
    private fun time(ms:Long):String{val sec=ms/1000;return if(sec>=3600)String.format(java.util.Locale.ROOT,"%d:%02d:%02d",sec/3600,sec/60%60,sec%60)else String.format(java.util.Locale.ROOT,"%02d:%02d",sec/60,sec%60)}
    private fun resume()=if(data.title.kind=="live"||store.incognito(data.profile.id))0L else store.progress(data.profile.id,key())?.takeUnless{it.completed}?.position?:0L
    private fun label() { heading.text="${data.title.name}  •  ${current().label}  •  ${current().streams[server].label}" }
    private fun action(label:String,doIt:()->Unit):TextView{val b=TextView(this).apply{text=label;setTextColor(Color.WHITE);textSize=15f;gravity=Gravity.CENTER;setPadding(dp(13),0,dp(13),0);isFocusable=true;isClickable=true;setBackgroundColor(0xff282930.toInt());setOnFocusChangeListener{_,focused->setBackgroundColor(if(focused)Themes.signature.focus else 0xff282930.toInt())};setOnClickListener{doIt();reveal(false)}};controls.addView(b,LinearLayout.LayoutParams(-2,dp(43)).apply{rightMargin=dp(5)});return b}
    private fun buildControls(){controls.removeAllViews();label();playToggle=action("Pause"){player?.let{if(it.playWhenReady)it.pause() else it.play()};updateTransport()};action("Quick Deck"){quickDeck()};action("−${store.seekStep(data.profile.id,false)}s"){seekRelative(-store.seekStep(data.profile.id,false))};action("+${store.seekStep(data.profile.id,true)}s"){seekRelative(store.seekStep(data.profile.id,true))};action("Back"){finish()};if(data.title.kind!="live")action("Restart"){prompt("Start from beginning?","Restart this episode without changing the source.",listOf(SignatureDialog.Choice("Restart episode"){seekTo(0)}))};if(data.livePrevious)action("Previous channel"){switchChannel(-1)};if(data.liveNext)action("Next channel"){switchChannel(1)};if(episode>0||data.modulePrevious)action("Previous"){if(data.modulePrevious)continueModule(-1) else changeEpisode(episode-1)};if(episode+1<data.title.episodes.size||data.moduleNext)action("Next"){nextEpisode()};if(current().streams.size>1)action("Servers"){servers()};if(undo!=null)action("Undo"){val old=undo!!;undo=null;switch(old,false)};action("Audio / Subs"){tracks()};if(data.title.kind!="live"&&!store.incognito(data.profile.id))action("Scenes"){scenes()};action("SubStudio"){subStyle()};action("Fit / Fill"){setAspect(!store.fillVideo(data.profile.id))};action("Speed"){prompt("Playback speed",choices=PlayerPersonalization.speeds.map{speed->SignatureDialog.Choice("${speed}x",store.playbackSpeed(data.profile.id)==speed){setSpeed(speed)}})};action("Quality"){qualityMenu()};action("Info"){playbackInfo()};action("Retry"){retryCurrent()}}
    private fun prompt(title:String,message:String="",choices:List<SignatureDialog.Choice>){modal?.setOnDismissListener(null);modal?.dismiss();modal=SignatureDialog.show(this,title,message,choices);modal?.setOnDismissListener{reveal()}}
    private fun applyAspect(){view.resizeMode=if(store.fillVideo(data.profile.id))androidx.media3.ui.AspectRatioFrameLayout.RESIZE_MODE_ZOOM else androidx.media3.ui.AspectRatioFrameLayout.RESIZE_MODE_FIT}
    private fun setAspect(fill:Boolean){store.setFillVideo(data.profile.id,fill);applyAspect()}
    private fun setSpeed(speed:Float){store.setPlaybackSpeed(data.profile.id,speed);player?.setPlaybackSpeed(store.playbackSpeed(data.profile.id))}
    private fun seekTo(target:Long){val p=player?:return;if(data.title.kind=="live"||!p.isCurrentMediaItemSeekable||p.duration<=0)return;lastSeek=p.currentPosition.coerceIn(0,p.duration-1);p.seekTo(target.coerceIn(0,p.duration-1));updateTransport()}
    private fun seekRelative(seconds:Int){val p=player?:return;if(data.title.kind=="live"){if(p.isCurrentMediaItemSeekable){if(seconds<0)p.seekBack() else if(seconds>0)p.seekForward()};return};PlayerPersonalization.offset(p.currentPosition,p.duration,seconds)?.let{seekTo(it)}}
    private fun undoSeek(){val previous=lastSeek?:return;val p=player?:return;if(p.duration>0&&p.isCurrentMediaItemSeekable&&data.title.kind!="live"){lastSeek=null;p.seekTo(previous.coerceIn(0,p.duration-1))}}
    private fun seekPanel(){val p=player?:return;if(data.title.kind=="live"||p.duration<=0||!p.isCurrentMediaItemSeekable){prompt("Jump to position","This media is not seekable.",emptyList());return};prompt("Jump to position","${time(p.currentPosition)} / ${time(p.duration)}",(0..90 step 10).map{pct->SignatureDialog.Choice("$pct% • ${time(PlayerPersonalization.target(p.duration,pct)?:0)}"){if(player===p)PlayerPersonalization.target(p.duration,pct)?.let{seekTo(it)}}})}
    private fun retryCurrent(){recovery.reset();val p=player;val pos=if(p!=null&&!failed&&p.duration>0)p.currentPosition.coerceAtLeast(0) else lastPosition;start(pos,p?.playWhenReady?:resumePlaying)}
    private fun qualityMenu(){prompt("Quality preference","A resolution ceiling is a preference, not a forced stream rendition.",PlayerPersonalization.qualities.map{q->SignatureDialog.Choice(PlayerPersonalization.qualityLabel(q),store.quality(data.profile.id)==q){store.setQuality(data.profile.id,q);player?.let{it.trackSelectionParameters=it.trackSelectionParameters.buildUpon().setMaxVideoSize(Int.MAX_VALUE,PlayerPersonalization.qualityHeight(q)).build()}}})}
    private fun playbackInfo(){val p=player?:return;val video=p.videoFormat;val audio=p.audioFormat;val resolution=video?.let{if(it.width>0&&it.height>0)"${it.width} × ${it.height}" else "Not reported"}?:"Not reported";val bitrate=video?.bitrate?.takeIf{it>0}?.let{"${it/1000} kb/s"}?:"Not reported";val selected=p.currentTracks.groups.filter{it.type==C.TRACK_TYPE_TEXT}.flatMap{g->(0 until g.length).filter{g.isTrackSelected(it)}.map{g.getTrackFormat(it).language?:"Unknown language"}}.joinToString().ifBlank{"None selected"};prompt("Playback information","Video: $resolution • $bitrate\nVideo format: ${video?.sampleMimeType?:"Not reported"}\nAudio: ${audio?.language?:"Not reported"} • ${audio?.sampleMimeType?:"Not reported"}\nSubtitles: $selected\nSpeed: ${p.playbackParameters.speed}x\nQuality: ${PlayerPersonalization.qualityLabel(store.quality(data.profile.id))}\nBuffer: ${time((p.bufferedPosition-p.currentPosition).coerceAtLeast(0))}\nNo stream URLs or credentials.",listOf(SignatureDialog.Choice("Refresh"){playbackInfo()}))}
    private fun quickDeck(){val isLive=data.title.kind=="live";val pins=store.quickDeck(data.profile.id).filter{action->when(action){QuickDeckPolicy.Action.previousEpisode->episode>0||data.modulePrevious;QuickDeckPolicy.Action.nextEpisode->episode+1<data.title.episodes.size||data.moduleNext;QuickDeckPolicy.Action.bookmarkScene->!isLive&&!store.incognito(data.profile.id);QuickDeckPolicy.Action.seekBack5,QuickDeckPolicy.Action.seekForward5,QuickDeckPolicy.Action.seekBack10,QuickDeckPolicy.Action.seekForward10,QuickDeckPolicy.Action.seekBack15,QuickDeckPolicy.Action.seekForward15,QuickDeckPolicy.Action.seekBack30,QuickDeckPolicy.Action.seekForward30,QuickDeckPolicy.Action.seekBack60,QuickDeckPolicy.Action.seekForward60,QuickDeckPolicy.Action.undoSeek,QuickDeckPolicy.Action.seekPanel->!isLive;else->true}};prompt("Quick Deck","${pins.size} available pinned actions • Edit in profile settings.",pins.map{action->SignatureDialog.Choice(action.label){runPinned(action)}})}
    private fun runPinned(action:QuickDeckPolicy.Action){val p=player?:return;when(action){
        QuickDeckPolicy.Action.playPause->if(p.playWhenReady)p.pause() else p.play()
        QuickDeckPolicy.Action.previousEpisode->if(data.modulePrevious)continueModule(-1) else if(episode>0)changeEpisode(episode-1) else Unit
        QuickDeckPolicy.Action.nextEpisode->nextEpisode()
        QuickDeckPolicy.Action.seekBack5->seekRelative(-5);QuickDeckPolicy.Action.seekForward5->seekRelative(5)
        QuickDeckPolicy.Action.seekBack10->seekRelative(-10);QuickDeckPolicy.Action.seekForward10->seekRelative(10)
        QuickDeckPolicy.Action.seekBack15->seekRelative(-15);QuickDeckPolicy.Action.seekForward15->seekRelative(15)
        QuickDeckPolicy.Action.seekBack30->seekRelative(-30);QuickDeckPolicy.Action.seekForward30->seekRelative(30)
        QuickDeckPolicy.Action.seekBack60->seekRelative(-60);QuickDeckPolicy.Action.seekForward60->seekRelative(60)
        QuickDeckPolicy.Action.undoSeek->undoSeek();QuickDeckPolicy.Action.rateSlow->setSpeed(.5f);QuickDeckPolicy.Action.rateStudy->setSpeed(.75f);QuickDeckPolicy.Action.rateNormal->setSpeed(1f);QuickDeckPolicy.Action.rateFine->setSpeed(1.25f);QuickDeckPolicy.Action.rateFast->setSpeed(1.5f);QuickDeckPolicy.Action.rateFaster->setSpeed(1.75f);QuickDeckPolicy.Action.rateDouble->setSpeed(2f)
        QuickDeckPolicy.Action.captionsOff->disableSubtitles(p)
        QuickDeckPolicy.Action.muteToggle->{muted=!muted;p.volume=if(muted)0f else 1f}
        QuickDeckPolicy.Action.aspectFit->setAspect(false);QuickDeckPolicy.Action.aspectFill->setAspect(true)
        QuickDeckPolicy.Action.autoplayToggle->store.toggleAutoplay(data.profile.id)
        QuickDeckPolicy.Action.retryServer->retryCurrent();QuickDeckPolicy.Action.bookmarkScene->{if(data.title.kind!="live"&&!store.incognito(data.profile.id)){val saved=store.addScene(data.profile.id,Policy.key(key(),data.moduleLanguage,"scene"),p.currentPosition,p.duration);prompt("Scene Memory",if(saved)"Scene saved locally." else "Scene unavailable or already saved.",listOf(SignatureDialog.Choice("View scenes"){scenes()}))}}
        QuickDeckPolicy.Action.pauseAfter1->{completedInSession=0;store.setBingeLimit(data.profile.id,1)};QuickDeckPolicy.Action.pauseAfter2->{completedInSession=0;store.setBingeLimit(data.profile.id,2)};QuickDeckPolicy.Action.pauseAfter3->{completedInSession=0;store.setBingeLimit(data.profile.id,3)};QuickDeckPolicy.Action.cancelBinge->store.setBingeLimit(data.profile.id,0)
        QuickDeckPolicy.Action.tracks->tracks();QuickDeckPolicy.Action.subStudio->subStyle();QuickDeckPolicy.Action.playbackInfo->playbackInfo();QuickDeckPolicy.Action.seekPanel->seekPanel()
    };updateTransport()}
    private fun scenes(){
        val active=player?:return;val identity=Policy.key(key(),data.moduleLanguage,"scene");val profile=data.profile.id;val saved=store.scenes(profile,identity)
        val choices=mutableListOf<SignatureDialog.Choice>()
        choices+=SignatureDialog.Choice("Save current scene • ${time(active.currentPosition.coerceAtLeast(0))}"){
            val p=player;if(p===active){val ok=store.addScene(profile,identity,active.currentPosition,active.duration);prompt("Scene Memory",if(ok)"Scene saved locally." else "Scene unavailable or already saved.",listOf(SignatureDialog.Choice("View scenes"){scenes()}))}
        }
        saved.forEach{s->choices+=SignatureDialog.Choice("Scene • ${time(s.position)}"){
            val target=ScenePolicy.map(s.position,s.duration,active.duration)
            val actions=mutableListOf<SignatureDialog.Choice>()
            if(target!=null)actions+=SignatureDialog.Choice("Jump to scene"){if(player===active)seekTo(target)}
            actions+=SignatureDialog.Choice("Delete scene"){store.removeScene(profile,identity,s.id);scenes()}
            prompt("Scene • ${time(s.position)}",if(target==null)"The current media duration does not match the saved cut." else "Same episode and language • duration compatible",actions)
        }}
        prompt("Scene Memory","Bookmarks stay in this profile. No stream URL or credentials are saved.",choices)
    }
    private fun servers(){prompt("Choose server","Same episode • ${current().label}",current().streams.mapIndexed{i,stream->SignatureDialog.Choice(stream.label,i==server){switch(i)}})}
    private fun applySubStyle(){val id=data.profile.id;view.subtitleView?.let{v->
        val edge=when(store.subtitleEdge(id)){PlayerPersonalization.Edge.OUTLINE->androidx.media3.ui.CaptionStyleCompat.EDGE_TYPE_OUTLINE;PlayerPersonalization.Edge.SHADOW->androidx.media3.ui.CaptionStyleCompat.EDGE_TYPE_DROP_SHADOW;PlayerPersonalization.Edge.NONE->androidx.media3.ui.CaptionStyleCompat.EDGE_TYPE_NONE}
        v.setApplyEmbeddedStyles(store.subtitleSourceStyles(id));v.setApplyEmbeddedFontSizes(store.subtitleSourceStyles(id));v.setFractionalTextSize(.0533f*store.subtitleSize(id)/100f);v.setBottomPaddingFraction(store.subtitleInset(id)/100f);v.alpha=store.subtitleOpacity(id)/100f
        v.setStyle(androidx.media3.ui.CaptionStyleCompat(store.subtitleInk(id).argb,if(store.subtitleBackground(id))Color.BLACK else Color.TRANSPARENT,Color.TRANSPARENT,edge,Color.BLACK,null))
    }}
    private fun subStyle(){val id=data.profile.id
        fun changed(){applySubStyle();subStyle()}
        prompt("SubStudio","Appearance for Media3-rendered subtitles. Embedded cue positioning and bitmap subtitles may not support every option.",listOf(
            SignatureDialog.Choice("Size: ${store.subtitleSize(id)}%") {prompt("Subtitle size",choices=PlayerPersonalization.sizes.map{v->SignatureDialog.Choice("$v%",store.subtitleSize(id)==v){store.setSubtitleSize(id,v);changed()}})},
            SignatureDialog.Choice("Color: ${store.subtitleInk(id).label}"){prompt("Subtitle color",choices=PlayerPersonalization.Ink.entries.map{v->SignatureDialog.Choice(v.label,store.subtitleInk(id)==v){store.setSubtitleInk(id,v);changed()}})},
            SignatureDialog.Choice("Edge: ${store.subtitleEdge(id).label}"){prompt("Subtitle edge",choices=PlayerPersonalization.Edge.entries.map{v->SignatureDialog.Choice(v.label,store.subtitleEdge(id)==v){store.setSubtitleEdge(id,v);changed()}})},
            SignatureDialog.Choice("Opacity: ${store.subtitleOpacity(id)}%"){prompt("Subtitle opacity",choices=PlayerPersonalization.opacities.map{v->SignatureDialog.Choice("$v%",store.subtitleOpacity(id)==v){store.setSubtitleOpacity(id,v);changed()}})},
            SignatureDialog.Choice("Bottom spacing: ${store.subtitleInset(id)}%"){prompt("Bottom spacing",choices=PlayerPersonalization.bottomInsets.map{v->SignatureDialog.Choice("$v%",store.subtitleInset(id)==v){store.setSubtitleInset(id,v);changed()}})},
            SignatureDialog.Choice("Background: ${if(store.subtitleBackground(id))"On" else "Off"}"){store.toggleSubtitleBackground(id);changed()},
            SignatureDialog.Choice("Honor embedded styles: ${if(store.subtitleSourceStyles(id))"On" else "Off"}"){store.toggleSubtitleSourceStyles(id);changed()},
            SignatureDialog.Choice("Restore defaults"){store.resetSubtitleStyle(id);changed()}
        ))
    }
    private fun identity(f:androidx.media3.common.Format)=TrackContinuity.Identity(f.language.orEmpty(),f.label.orEmpty(),f.sampleMimeType.orEmpty(),f.roleFlags,f.channelCount)
    private fun disableSubtitles(p:ExoPlayer){if(player!==p)return;subtitleMode="off";subtitleMemory=null;p.trackSelectionParameters=p.trackSelectionParameters.buildUpon().clearOverridesOfType(C.TRACK_TYPE_TEXT).setTrackTypeDisabled(C.TRACK_TYPE_TEXT,true).build()}
    private fun tracks(){
        val p=player?:return
        val groups=p.currentTracks.groups.filter{it.type==C.TRACK_TYPE_AUDIO||it.type==C.TRACK_TYPE_TEXT}
        val choices=mutableListOf<SignatureDialog.Choice>()
        choices+=SignatureDialog.Choice("Audio • Automatic",p.trackSelectionParameters.overrides.values.none{it.type==C.TRACK_TYPE_AUDIO}){if(player===p){audioMemory=null;p.trackSelectionParameters=p.trackSelectionParameters.buildUpon().clearOverridesOfType(C.TRACK_TYPE_AUDIO).setTrackTypeDisabled(C.TRACK_TYPE_AUDIO,false).setPreferredAudioLanguage(store.preferredAudio(data.profile.id).takeIf{it.isNotBlank()}).build()}}
        groups.filter{it.type==C.TRACK_TYPE_AUDIO}.forEach{g->for(i in 0 until g.length){if(g.isTrackSupported(i)){val f=g.getTrackFormat(i);choices+=SignatureDialog.Choice("Audio • ${f.label?:f.language?:"Track ${i+1}"}",g.isTrackSelected(i)){if(player===p){audioMemory=identity(f).takeIf{it.identifiable()};p.trackSelectionParameters=p.trackSelectionParameters.buildUpon().setTrackTypeDisabled(g.type,false).setOverrideForType(androidx.media3.common.TrackSelectionOverride(g.mediaTrackGroup,i)).build()}}}}}
        choices+=SignatureDialog.Choice("Subtitles • Off",C.TRACK_TYPE_TEXT in p.trackSelectionParameters.disabledTrackTypes){disableSubtitles(p)}
        choices+=SignatureDialog.Choice("Subtitles • Automatic",subtitleMode=="auto"){if(player===p){subtitleMode="auto";subtitleMemory=null;p.trackSelectionParameters=p.trackSelectionParameters.buildUpon().clearOverridesOfType(C.TRACK_TYPE_TEXT).setTrackTypeDisabled(C.TRACK_TYPE_TEXT,false).setPreferredTextLanguage(store.preferredSubtitle(data.profile.id).takeIf{it.isNotBlank()&&it!="off"}).build()}}
        groups.filter{it.type==C.TRACK_TYPE_TEXT}.forEach{g->for(i in 0 until g.length){if(g.isTrackSupported(i)){val f=g.getTrackFormat(i);choices+=SignatureDialog.Choice("Subtitle • ${f.label?:f.language?:"Track ${i+1}"}",g.isTrackSelected(i)){if(player===p){subtitleMode="manual";subtitleMemory=identity(f).takeIf{it.identifiable()};p.trackSelectionParameters=p.trackSelectionParameters.buildUpon().setTrackTypeDisabled(g.type,false).setOverrideForType(androidx.media3.common.TrackSelectionOverride(g.mediaTrackGroup,i)).build()}}}}}
        prompt("Audio & subtitles","Select available tracks for this stream. Unambiguous selections are retained across same-episode server changes.",choices)
    }
    private fun restoreTrack(p:ExoPlayer,tracks:androidx.media3.common.Tracks,type:Int,wanted:TrackContinuity.Identity?):Boolean{
        if(wanted==null)return true
        val candidates=tracks.groups.filter{it.type==type}.flatMap{g->(0 until g.length).filter{g.isTrackSupported(it)}.map{g to it}}
        if(candidates.isEmpty())return false
        val index=TrackContinuity.match(wanted,candidates.map{(g,i)->identity(g.getTrackFormat(i))})?:return true
        val (g,i)=candidates[index];p.trackSelectionParameters=p.trackSelectionParameters.buildUpon().setTrackTypeDisabled(type,false).setOverrideForType(androidx.media3.common.TrackSelectionOverride(g.mediaTrackGroup,i)).build();return true
    }
    private fun switch(next:Int,recordUndo:Boolean=true){if(next==server)return;recovery.reset();save();val pos=player?.takeIf{!failed&&it.duration>0}?.currentPosition?.coerceAtLeast(0)?:lastPosition;val playing=player?.playWhenReady?:true;if(recordUndo)undo=server;server=next;buildControls();start(pos,playing)}
    private fun switchChannel(step:Int){if(data.title.kind!="live"||step !in listOf(-1,1))return;setResult(RESULT_OK,android.content.Intent().putExtra("channelStep",step));finish()}
    private fun continueModule(step:Int){save();setResult(RESULT_OK,android.content.Intent().putExtra("episodeStep",step).putExtra("completed",completedInSession));finish()}
    private fun nextEpisode(){if(data.moduleNext)continueModule(1) else if(episode+1<data.title.episodes.size)changeEpisode(episode+1)}
    private fun changeEpisode(i:Int){save();episode=i;server=0;undo=null;lastSeek=null;audioMemory=null;subtitleMemory=null;subtitleMode=null;recovery.reset();finishedEpisode=false;lastPosition=resume();buildControls();start(lastPosition)}
    private fun start(position:Long,playWhenReady:Boolean=true){release();resumePlaying=playWhenReady;failed=false;finishedEpisode=false;lastPosition=position;SourceLab.record(data.title.source,"Media3","Preparing media");SourceLab.record(data.title.source,"Video frame","Not rendered yet");val stream=current().streams[server];val factory=DefaultMediaSourceFactory(OkHttpDataSource.Factory(data.title.moduleOrigin?.let{ModuleBridge.mediaClient(stream.url,headers=stream.headers)}?:Network.client)).setLoadErrorHandlingPolicy(object: androidx.media3.exoplayer.upstream.DefaultLoadErrorHandlingPolicy(){override fun getRetryDelayMsFor(info: androidx.media3.exoplayer.upstream.LoadErrorHandlingPolicy.LoadErrorInfo):Long {val code=generateSequence<Throwable>(info.exception){it.cause}.filterIsInstance<androidx.media3.datasource.HttpDataSource.InvalidResponseCodeException>().firstOrNull()?.responseCode;return if(code in listOf(401,403,429,503)||generateSequence<Throwable>(info.exception){it.cause}.any{it.message=="Source cooldown active"}) C.TIME_UNSET else super.getRetryDelayMsFor(info)}});val p=ExoPlayer.Builder(this).setMediaSourceFactory(factory).setSeekBackIncrementMs(store.seekStep(data.profile.id,false)*1000L).setSeekForwardIncrementMs(store.seekStep(data.profile.id,true)*1000L).build();player=p;view.player=p;p.setPlaybackSpeed(store.playbackSpeed(data.profile.id));p.volume=if(muted)0f else 1f;p.trackSelectionParameters=p.trackSelectionParameters.buildUpon().setMaxVideoSize(Int.MAX_VALUE,PlayerPersonalization.qualityHeight(store.quality(data.profile.id))).apply{(audioMemory?.language?.takeIf{it.isNotBlank()}?:store.preferredAudio(data.profile.id)).takeIf{it.isNotBlank()}?.let{setPreferredAudioLanguage(it)};val sub=store.preferredSubtitle(data.profile.id);if(subtitleMode=="off"||subtitleMode==null&&sub=="off")setTrackTypeDisabled(C.TRACK_TYPE_TEXT,true) else {(subtitleMemory?.language?.takeIf{it.isNotBlank()}?:sub).takeIf{it.isNotBlank()&&it!="off"}?.let{setPreferredTextLanguage(it)}}}.build();val m=MediaItem.Builder().setUri(stream.url).apply{if(stream.mime.isNotBlank())setMimeType(stream.mime);setSubtitleConfigurations(stream.subtitles.map{s->MediaItem.SubtitleConfiguration.Builder(android.net.Uri.parse(s.url)).setLanguage(s.language).setMimeType(s.mime).build()})}.build();p.setMediaItem(m);if(position>0&&data.title.kind!="live")p.seekTo(position);val desiredAudio=audioMemory;val desiredSubtitle=subtitleMemory.takeIf{subtitleMode=="manual"};p.addListener(object:Player.Listener{private var restoreAudio=desiredAudio!=null;private var restoreSubtitle=desiredSubtitle!=null;override fun onTracksChanged(tracks:androidx.media3.common.Tracks){if(player!==p)return;if(restoreAudio){restoreAudio=false;if(audioMemory==desiredAudio&&!restoreTrack(p,tracks,C.TRACK_TYPE_AUDIO,desiredAudio))restoreAudio=true};if(restoreSubtitle){restoreSubtitle=false;if(subtitleMemory==desiredSubtitle&&subtitleMode=="manual"&&!restoreTrack(p,tracks,C.TRACK_TYPE_TEXT,desiredSubtitle))restoreSubtitle=true}};override fun onIsPlayingChanged(isPlaying:Boolean){if(isPlaying&&player===p){SourceLab.record(data.title.source,"Media3","Playing (Media3 isPlaying)");if(data.title.kind=="live"&&!liveRecorded&&!store.incognito(data.profile.id)){liveRecorded=true;omega.recent(data.profile.id,data.title.source,data.title.id,data.title.name)}}} ;override fun onRenderedFirstFrame(){if(player===p)SourceLab.record(data.title.source,"Video frame","First video frame rendered")};override fun onPlaybackStateChanged(state:Int){if(player!==p||isFinishing)return;if(state==Player.STATE_READY)SourceLab.record(data.title.source,"Media3","Ready (not necessarily playing)");if(state==Player.STATE_ENDED&&!finishedEpisode){finishedEpisode=true;save(true);completedInSession++;if(data.title.kind!="live"&&store.autoplay(data.profile.id)&&(episode+1<data.title.episodes.size||data.moduleNext))main.post{if(player===p&&!isFinishing){val limit=store.bingeLimit(data.profile.id);if(limit>0&&completedInSession>=limit){reveal();prompt("Binge Guard","You completed $completedInSession episodes in this session.",listOf(SignatureDialog.Choice("Continue watching"){completedInSession=0;nextEpisode()},SignatureDialog.Choice("Return to title"){finish()}))}else nextEpisode()}}}};override fun onPlayerError(error:PlaybackException){if(player!==p||isFinishing||failed)return;save();failed=true;val code=generateSequence<Throwable>(error){it.cause}.filterIsInstance<androidx.media3.datasource.HttpDataSource.InvalidResponseCodeException>().firstOrNull()?.responseCode;val blocked=generateSequence<Throwable>(error){it.cause}.any{it.message=="Source cooldown active"};SourceLab.record(data.title.source,"Media3",SourceLab.playback(code,error.errorCode))
        val online=runCatching{val cm=getSystemService(android.content.Context.CONNECTIVITY_SERVICE) as android.net.ConnectivityManager;val caps=cm.getNetworkCapabilities(cm.activeNetwork);caps?.hasCapability(android.net.NetworkCapabilities.NET_CAPABILITY_INTERNET)==true}.getOrDefault(false)
        if(store.autoRecovery(data.profile.id)&&MirrorRecovery.permitted(code,error.errorCode,blocked,online)){
            val next=recovery.next(server,current().streams.size){Network.gate.remaining(current().streams[it].url)==0L}
            if(next!=null){main.post{if(player===p&&!isFinishing){val playing=p.playWhenReady;undo=recovery.original?:server;server=next;buildControls();start(lastPosition,playing)}};return}
        }
        val message=when(code){401,403->"Access denied by provider. No automatic retry.";429,503->"Provider unavailable or rate limited. Try later.";else->"Playback failed (${error.errorCodeName}). Choose another authorized server or retry."};reveal();val choices=mutableListOf<SignatureDialog.Choice>();if(!blocked&&code !in listOf(401,403,429,503)&&Network.gate.remaining(stream.url)==0L)choices+=SignatureDialog.Choice("Retry"){retryCurrent()};if(!blocked&&current().streams.size>1&&code !in listOf(401,403,429,503))choices+=SignatureDialog.Choice("Choose another server"){servers()};choices+=SignatureDialog.Choice("Return to title"){finish()};prompt("Playback stopped",message+"\n"+SourceLab.playback(code,error.errorCode)+" • Settings → SourceLab",choices)}});p.prepare();p.playWhenReady=playWhenReady;reveal();playToggle.requestFocus()}
    private fun save(complete:Boolean=finishedEpisode){val p=player?:return;val duration=p.duration;val pos=p.currentPosition;if(duration>0&&pos>=0&&!failed&&data.title.kind!="live"){lastPosition=pos;if(!store.incognito(data.profile.id))store.writeProgress(data.profile.id,key(),pos,duration,complete)}}
    private fun release(){modal?.setOnDismissListener(null);modal?.dismiss();modal=null;main.removeCallbacks(hideControls);val previous=player;player=null;view.player=null;previous?.release()}
    override fun onStart(){super.onStart();if(::data.isInitialized&&player==null)start(lastPosition,resumePlaying)}
    override fun onStop(){if(::data.isInitialized){resumePlaying=player?.playWhenReady?:resumePlaying;save();release()};super.onStop()}
    override fun onSaveInstanceState(out:Bundle){if(::data.isInitialized){save();out.putInt("episode",episode);out.putInt("server",server);out.putLong("pos",lastPosition);out.putBoolean("playing",player?.playWhenReady?:resumePlaying)};super.onSaveInstanceState(out)}
    override fun onDestroy(){main.removeCallbacksAndMessages(null);if(::view.isInitialized)release();if(isFinishing&&::data.isInitialized&&PlaybackSession.data===data)PlaybackSession.data=null;super.onDestroy()}
    override fun dispatchKeyEvent(event:KeyEvent):Boolean{if(event.action==KeyEvent.ACTION_DOWN&&player!=null){if(event.keyCode in listOf(KeyEvent.KEYCODE_DPAD_UP,KeyEvent.KEYCODE_DPAD_DOWN,KeyEvent.KEYCODE_DPAD_LEFT,KeyEvent.KEYCODE_DPAD_RIGHT) && overlay.visibility!=View.VISIBLE){reveal();return true};if(overlay.visibility==View.VISIBLE)reveal(false);when(event.keyCode){KeyEvent.KEYCODE_MEDIA_PLAY_PAUSE->{val p=player!!;if(p.playWhenReady)p.pause() else p.play();return true};KeyEvent.KEYCODE_MEDIA_REWIND->{seekRelative(-store.seekStep(data.profile.id,false));return true};KeyEvent.KEYCODE_MEDIA_FAST_FORWARD->{seekRelative(store.seekStep(data.profile.id,true));return true};KeyEvent.KEYCODE_DPAD_CENTER->{if(overlay.visibility!=View.VISIBLE){reveal();return true}}}};return super.dispatchKeyEvent(event)}
}
