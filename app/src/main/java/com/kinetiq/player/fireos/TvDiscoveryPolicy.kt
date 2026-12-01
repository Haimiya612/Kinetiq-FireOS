package com.kinetiq.player.fireos

/** UI and public metadata policy; never changes provider identity or playback. */
object TvDiscoveryPolicy {
    enum class Layout(val label:String){CINEMATIC("Cinematic"),LIBRARY("Library wall"),THEME("Theme-native")}
    fun layout(value:String?)=Layout.entries.firstOrNull{it.name==value}?:Layout.CINEMATIC
    data class Grid(val columns:Int,val width:Int,val height:Int)
    fun grid(available:Int,wide:Boolean=false):Grid {
        val width=available.coerceIn(200,2400)
        val columns=(width/(if(wide)190 else 116)).coerceIn(1,if(wide)6 else 10)
        val card=(width/columns-12).coerceIn(80,if(wide)260 else 160)
        return Grid(columns,card,if(wide)card*9/16 else card*3/2)
    }
    fun titleKey(s:String)=MetadataPolicy.normalized(s).replace(" ","")
    fun favoriteMatch(names:List<String>,favorites:Set<String>)=names.any{titleKey(it).let{k->k.isNotEmpty()&&k in favorites}}
    fun youtube(id:String):String?=id.takeIf{it.matches(Regex("[A-Za-z0-9_-]{11}"))}?.let{"https://www.youtube.com/watch?v=$it"}
    fun future(episode:Int,at:Long,after:Long,before:Long)=episode>0&&at>after&&at<before
    fun nextPage(current:Int,more:Boolean)=if(more&&current in 1..6)current+1 else null
    val genres=listOf("Action","Adventure","Comedy","Drama","Fantasy","Horror","Mystery","Psychological","Romance","Sci-Fi","Slice of Life","Sports","Supernatural","Thriller","Music","Mecha")
    fun validGenre(genre:String?)=genre==null||genre in genres
}
