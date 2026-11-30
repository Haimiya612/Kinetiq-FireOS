package com.kinetiq.player.fireos

import android.app.Activity
import android.app.Dialog
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.ColorDrawable
import android.graphics.drawable.GradientDrawable
import android.graphics.drawable.StateListDrawable
import android.view.Gravity
import android.view.View
import android.view.Window
import android.view.WindowManager
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView

/** Own visual content and D-pad focus; platform Dialog is only the window host. */
object SignatureDialog {
    data class Choice(val label:String,val selected:Boolean=false,val action:()->Unit)
    fun show(activity:Activity,title:String,message:String="",choices:List<Choice>,cancel:String="Close",content:View?=null):Dialog{
        fun dp(n:Int)=(n*activity.resources.displayMetrics.density+0.5f).toInt()
        fun shape(color:Int,stroke:Int=0)=GradientDrawable().apply{setColor(color);cornerRadius=dp(10).toFloat();if(stroke!=0)setStroke(dp(2),stroke)}
        val theme=if(activity is PlaybackActivity)Themes.signature else Themes.current
        val previous=activity.currentFocus
        val dialog=Dialog(activity);dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
        val body=LinearLayout(activity).apply{orientation=LinearLayout.VERTICAL;setPadding(dp(24),dp(20),dp(24),dp(20));background=shape(theme.backdrop)}
        fun text(s:String,size:Float,color:Int=Color.WHITE)=TextView(activity).apply{text=s;textSize=size;setTextColor(color);setPadding(0,dp(4),0,dp(8))}
        body.addView(text("KINETIQ",13f,theme.accent).apply{setTypeface(null,Typeface.BOLD)})
        body.addView(text(title,25f).apply{setTypeface(null,Typeface.BOLD)})
        if(message.isNotBlank())body.addView(text(message,16f,0xffc7c8ce.toInt()))
        if(content!=null)body.addView(content)
        val list=LinearLayout(activity).apply{orientation=LinearLayout.VERTICAL}
        fun row(label:String,selected:Boolean,run:()->Unit):TextView=TextView(activity).apply{
            text=if(selected)"✓  $label" else label;textSize=16f;gravity=Gravity.CENTER_VERTICAL;setTextColor(Color.WHITE);setPadding(dp(14),dp(8),dp(14),dp(8));minHeight=dp(46);isFocusable=true;isClickable=true
            background=StateListDrawable().apply{addState(intArrayOf(android.R.attr.state_focused),shape(theme.focus,Color.WHITE));addState(intArrayOf(),shape(if(selected)theme.focus else theme.panel))};setOnClickListener{run()}
        }
        var initial:View?=null
        var selectedFound=false
        choices.forEach{c->val v=row(c.label,c.selected){dialog.dismiss();c.action()};list.addView(v,LinearLayout.LayoutParams(-1,-2).apply{bottomMargin=dp(6)});if(initial==null||(c.selected&&!selectedFound))initial=v;if(c.selected)selectedFound=true}
        val close=row(cancel,false){dialog.dismiss()};list.addView(close);if(initial==null||cancel=="Cancel"&&content==null)initial=close
        val scroll=ScrollView(activity).apply{isFillViewport=false;isVerticalScrollBarEnabled=true;addView(list)}
        body.addView(scroll,LinearLayout.LayoutParams(-1,-2).apply{height=dp(minOf(choices.size*52+52, maxOf(96,(activity.resources.displayMetrics.heightPixels/activity.resources.displayMetrics.density).toInt()-240)))})
        dialog.setContentView(body);dialog.setOnDismissListener{previous?.requestFocus()};dialog.show();dialog.window?.apply{setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT));addFlags(WindowManager.LayoutParams.FLAG_DIM_BEHIND);setDimAmount(.72f);setLayout(minOf(dp(540),activity.resources.displayMetrics.widthPixels-dp(40)),-2)};if(content==null)initial?.requestFocus();return dialog
    }
}
