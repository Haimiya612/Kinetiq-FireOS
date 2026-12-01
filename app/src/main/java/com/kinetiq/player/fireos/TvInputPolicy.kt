package com.kinetiq.player.fireos

import java.util.Locale
object TvInputPolicy {
    private val regular="abcdefghijklmnopqrstuvwxyz1234567890-'.?"
    private val alternate="äöüßéèêáàçğışİöüñøåæ0123456789&!+:,()/ _"
    fun keys(symbols:Boolean,upper:Boolean):List<String> = (if(symbols)alternate else regular).map{if(upper)it.toString().uppercase(Locale.ROOT) else it.toString()}.let{(it+List(40){" "}).take(40)}
    fun keys(page:Int,upper:Boolean):List<String> = when(Math.floorMod(page,3)){
        0->keys(false,upper);1->keys(true,upper);else->listOf("0","1","2","3","4","5","6","7","8","9",":","/",".","-","_","?","=","&","%","#","@","+","!","$","*","~","[","]","(",")","{","}","<",">",";",",","'","|","^"," ")
    }
    fun limit(value:String,max:Int):String {val cap=max.coerceIn(0,4096);val clean=value.filterNot{it.isISOControl()};val result=clean.take(cap);return if(result.lastOrNull()?.isHighSurrogate()==true)result.dropLast(1) else result}
    fun append(value:String,key:String,max:Int):String=limit(value+key,max)
    fun delete(value:String):String=if(value.isEmpty())value else value.dropLast(Character.charCount(value.codePointBefore(value.length)))
    fun column(index:Int,from:Int,to:Int):Int=if(from<=0||to<=0)0 else (((index.coerceIn(0,from-1)+0.5)*to/from).toInt()).coerceIn(0,to-1)
}
