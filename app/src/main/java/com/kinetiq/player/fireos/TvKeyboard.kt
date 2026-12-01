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
import android.widget.TextView

/** Shared, IME-independent search keyboard. Only confirmed text leaves the dialog. */
object TvKeyboard {
    fun show(activity:Activity,title:String,initial:String,maxLength:Int=200,confirmLabel:String="Search",confirmed:(String)->Unit) {
        if(activity.isFinishing||activity.isDestroyed)return
        val theme=Themes.current
        val oldFocus=activity.currentFocus
        val dialog=Dialog(activity)
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
        val dp:(Int)->Int={n->(n*activity.resources.displayMetrics.density+0.5f).toInt()}
        var value=TvInputPolicy.limit(initial,maxLength)
        var symbols=false
        var upper=false
        val body=LinearLayout(activity).apply{orientation=LinearLayout.VERTICAL;setPadding(dp(18),dp(10),dp(18),dp(10));setBackgroundColor(theme.backdrop)}
        fun shape(color:Int,stroke:Int=0)=GradientDrawable().apply{setColor(color);cornerRadius=dp(6).toFloat();if(stroke!=0)setStroke(dp(2),stroke)}
        body.addView(TextView(activity).apply{text=title;textSize=22f;setTextColor(Color.WHITE);setTypeface(null,Typeface.BOLD)})
        val preview=TextView(activity).apply{textSize=19f;setTextColor(Color.WHITE);gravity=Gravity.CENTER_VERTICAL;setPadding(dp(10),0,dp(10),0);setSingleLine(true);ellipsize=android.text.TextUtils.TruncateAt.START;background=shape(theme.panel)}
        body.addView(preview,LinearLayout.LayoutParams(-1,dp(43)))
        fun update(){preview.text=if(value.isEmpty())"Enter text with your remote" else "$value▏";preview.contentDescription=if(value.isEmpty())"Empty input" else value}
        update()
        val rows=mutableListOf<List<TextView>>()
        fun key(label:String,action:()->Unit)=TextView(activity).apply{id=View.generateViewId();text=label;textSize=17f;gravity=Gravity.CENTER;setTextColor(Color.WHITE);isFocusable=true;isFocusableInTouchMode=true;isClickable=true;background=StateListDrawable().apply{addState(intArrayOf(android.R.attr.state_focused),shape(theme.focus,Color.WHITE));addState(intArrayOf(),shape(theme.panel))};setOnClickListener{action()}}
        val characterKeys=mutableListOf<TextView>()
        fun refreshKeys(){val letters=TvInputPolicy.keys(symbols,upper);characterKeys.forEachIndexed{i,v->v.text=letters[i];v.contentDescription=letters[i]}}
        fun addRow(keys:List<TextView>){val row=LinearLayout(activity).apply{orientation=LinearLayout.HORIZONTAL};keys.forEach{v->row.addView(v,LinearLayout.LayoutParams(0,dp(38),1f).apply{setMargins(dp(2),dp(2),dp(2),dp(2))})};body.addView(row);rows.add(keys)}
        repeat(4){r->addRow((0 until 10).map{c->val i=r*10+c;key(""){value=TvInputPolicy.append(value,TvInputPolicy.keys(symbols,upper)[i],maxLength);update()}.also{characterKeys.add(it)}})}
        refreshKeys()
        addRow(listOf(key("ABC / 123"){symbols=!symbols;refreshKeys()},key("Aa"){upper=!upper;refreshKeys()},key("Space"){value=TvInputPolicy.append(value," ",maxLength);update()},key("Delete"){value=TvInputPolicy.delete(value);update()},key("Clear"){value="";update()}))
        addRow(listOf(key("Cancel"){dialog.dismiss()},key(confirmLabel){val result=value.trim();dialog.dismiss();confirmed(result)}))
        // Explicit directional graph, including different column counts in action rows.
        rows.forEachIndexed{r,keys->keys.forEachIndexed{c,v->
            v.nextFocusLeftId=keys[(c-1).coerceAtLeast(0)].id;v.nextFocusRightId=keys[(c+1).coerceAtMost(keys.lastIndex)].id
            fun vertical(target:List<TextView>)=target[TvInputPolicy.column(c,keys.size,target.size)].id
            v.nextFocusUpId=if(r>0)vertical(rows[r-1]) else v.id
            v.nextFocusDownId=if(r<rows.lastIndex)vertical(rows[r+1]) else v.id
        }}
        dialog.setContentView(body)
        dialog.setOnDismissListener{if(oldFocus?.isAttachedToWindow==true)oldFocus.requestFocus()}
        dialog.window?.addFlags(WindowManager.LayoutParams.FLAG_ALT_FOCUSABLE_IM)
        dialog.show()
        dialog.window?.apply{setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT));setLayout(minOf(dp(760),activity.resources.displayMetrics.widthPixels-dp(24)),-2);addFlags(WindowManager.LayoutParams.FLAG_DIM_BEHIND);setDimAmount(.8f)}
        characterKeys.first().requestFocus()
    }
}
