package com.kinetiq.player.fireos

import android.graphics.Color
import android.content.Context
import android.graphics.Typeface
import android.view.Gravity
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView

data class TvTheme(val id:String,val name:String,val accent:Int,val highlight:Int,val backdrop:Int) {
    val panel:Int get()=Themes.mix(backdrop,Color.WHITE,.10f)
    val focus:Int get()=Themes.mix(backdrop,accent,.33f)
}
data class TvLayout(val cardWidth:Int,val cardHeight:Int,val heroWidth:Int,val heroHeight:Int,val sectionSize:Float)
object Themes {
    // Distinct TV proportions for the shared theme IDs. No claim of full iOS layout parity.
    fun layout(id:String=current.id)=when(id){
        "cinema"->TvLayout(202,114,350,196,24f)
        "anime"->TvLayout(130,180,270,175,23f)
        "aurora"->TvLayout(190,110,330,186,23f)
        "nocturne"->TvLayout(235,132,380,214,21f)
        "studio"->TvLayout(174,100,320,180,22f)
        "prism"->TvLayout(150,205,340,191,25f)
        "atelier"->TvLayout(188,126,290,195,22f)
        "signal"->TvLayout(205,115,300,169,22f)
        "ember"->TvLayout(136,190,290,170,23f)
        "vault"->TvLayout(150,210,310,175,20f)
        "zen"->TvLayout(142,198,280,185,21f)
        "nebula"->TvLayout(216,122,360,202,24f)
        "synthetiq"->TvLayout(175,106,300,169,23f)
        else->TvLayout(165,95,320,180,22f)
    }
    val all=listOf(
        TvTheme("signature","Kinetiq Original",0xff40c2e8.toInt(),0xff4c91fc.toInt(),0xff090e15.toInt()),
        TvTheme("cinema","Netflix-inspired",0xfffa4c57.toInt(),0xffffa15c.toInt(),0xff11080c.toInt()),
        TvTheme("anime","Crunchyroll-inspired",0xffff8c38.toInt(),0xffc257fa.toInt(),0xff140a16.toInt()),
        TvTheme("aurora","Hulu-inspired",0xff45e3c9.toInt(),0xff339cff.toInt(),0xff051215.toInt()),
        TvTheme("nocturne","Apple TV-inspired",0xffa194ff.toInt(),0xff5461db.toInt(),0xff05060d.toInt()),
        TvTheme("studio","Prime Video-inspired",0xff67bcff.toInt(),0xff1e66dc.toInt(),0xff07101e.toInt()),
        TvTheme("prism","HBO Max-inspired",0xff79a3ff.toInt(),0xffd8a1ff.toInt(),0xff0b102b.toInt()),
        TvTheme("atelier","MUBI-inspired",0xffebbb84.toInt(),0xffd38273.toInt(),0xff1c1514.toInt()),
        TvTheme("signal","YouTube-inspired",0xffff5e68.toInt(),0xffffaf65.toInt(),0xff160a15.toInt()),
        TvTheme("ember","HIDIVE-inspired",0xffffa14b.toInt(),0xffff5b82.toInt(),0xff1f1014.toInt()),
        TvTheme("vault","Plex-inspired",0xffe7ba63.toInt(),0xffa4885b.toInt(),0xff111110.toInt()),
        TvTheme("zen","Criterion Channel-inspired",0xffe4e3dc.toInt(),0xff9ba5aa.toInt(),0xff161a1d.toInt()),
        TvTheme("nebula","Disney+-inspired",0xffd19aff.toInt(),0xff6d8bff.toInt(),0xff110b24.toInt()),
        TvTheme("synthetiq","Synthetiq-inspired",0xff4fedc2.toInt(),0xff3899f5.toInt(),0xff051417.toInt())
    )
    val signature=all.first()
    var current=signature;private set
    fun select(id:String,rgb:Int?=null){val base=all.firstOrNull{it.id==id}?:signature;current=if(rgb==null)base else base.copy(accent=rgb,highlight=mix(rgb,Color.WHITE,.2f))}
    fun mix(a:Int,b:Int,amount:Float):Int=Color.rgb((Color.red(a)*(1-amount)+Color.red(b)*amount).toInt(),(Color.green(a)*(1-amount)+Color.green(b)*amount).toInt(),(Color.blue(a)*(1-amount)+Color.blue(b)*amount).toInt())
    fun header(context:Context,theme:TvTheme=current,large:Boolean=false,keepSignature:Boolean=false):LinearLayout {
        fun dp(n:Int)=(n*context.resources.displayMetrics.density+.5f).toInt()
        val row=LinearLayout(context).apply{orientation=LinearLayout.HORIZONTAL;gravity=Gravity.CENTER_VERTICAL;contentDescription="Kinetiq — Your Media Universe"}
        val logo=ImageView(context).apply{setImageResource(R.drawable.signature_logo);scaleType=ImageView.ScaleType.FIT_CENTER;importantForAccessibility=android.view.View.IMPORTANT_FOR_ACCESSIBILITY_NO}
        row.addView(logo,LinearLayout.LayoutParams(dp(if(large)48 else 36),dp(if(large)48 else 36)).apply{rightMargin=dp(8)})
        val words=LinearLayout(context).apply{orientation=LinearLayout.VERTICAL}
        val brand=if(keepSignature)signature else theme
        words.addView(TextView(context).apply{text="KINETIQ";textSize=if(large)25f else 17f;letterSpacing=.11f;setTextColor(brand.accent);typeface=Typeface.create(if(keepSignature)"sans-serif-black" else OmegaPolicy.experience(theme.id).font,Typeface.BOLD)})
        words.addView(TextView(context).apply{text="YOUR MEDIA UNIVERSE";textSize=if(large)10f else 7f;letterSpacing=.08f;setTextColor(0xffc7c8ce.toInt());typeface=Typeface.DEFAULT_BOLD})
        row.addView(words);return row
    }
}
