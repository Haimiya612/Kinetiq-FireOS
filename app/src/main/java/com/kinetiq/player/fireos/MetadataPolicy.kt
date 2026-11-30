package com.kinetiq.player.fireos

import java.text.Normalizer
import java.util.Locale
object MetadataPolicy {
    fun normalized(raw:String):String=Normalizer.normalize(raw,Normalizer.Form.NFD).replace(Regex("\\p{M}+"),"").lowercase(Locale.ROOT)
        .replace(Regex("\\b(\\d+)(?:st|nd|rd|th)\\s+season\\b"),"season $1")
        .replace(Regex("[^\\p{L}\\p{N}]+")," ").trim()
    fun exact(a:String,b:String)=normalized(a).isNotBlank()&&normalized(a)==normalized(b)
    fun episodeIndex(s:String):Int?=s.trim().toIntOrNull()?.takeIf{it in 1..10000}
}
