package com.kinetiq.player.fireos

/** Pure presentation and metadata boundaries; no inference of provider availability. */
object UnityPolicy {
    data class Genre(val key:String,val label:String,val tmdbId:Int?,val tint:Int)
    private val popular=Genre("popular","Popular",null,0xff427eaa.toInt())
    private val comedy=Genre("comedy","Comedy",35,0xffba8644.toInt())
    private val drama=Genre("drama","Drama",18,0xffa65370.toInt())
    private val crime=Genre("crime","Crime",80,0xff4c6589.toInt())
    private val mystery=Genre("mystery","Mystery",9648,0xff6466a0.toInt())
    private val movies=listOf(popular,Genre("action","Action",28,0xffb65d3b.toInt()),Genre("romance","Romance",10749,0xffbb527a.toInt()),comedy,drama,crime,mystery,Genre("scifi","Sci-fi",878,0xff427eaa.toInt()),Genre("fantasy","Fantasy",14,0xff7959b6.toInt()))
    private val series=listOf(popular,Genre("action","Action & adventure",10759,0xffb65d3b.toInt()),comedy,drama,crime,mystery,Genre("scifi","Sci-fi & fantasy",10765,0xff7959b6.toInt()),Genre("documentary","Documentary",99,0xff3d8272.toInt()))
    fun genres(kind:String):List<Genre> = when(kind){"Movies"->movies;"Series"->series;else->emptyList()}
    data class Request(val owner:String,val kind:String,val genre:String,val page:Int,val epoch:Long)
    fun valid(r:Request)=r.owner.isNotBlank()&&r.page in 1..7&&r.epoch>0&&genres(r.kind).any{it.key==r.genre}
    fun accepts(expected:Request?,actual:Request,owner:String?)=valid(actual)&&expected==actual&&actual.owner==owner
    fun endpoint(kind:String)=when(kind){"Movies"->"movie";"Series"->"tv";else->null}
    fun genreId(r:Request)=genres(r.kind).firstOrNull{it.key==r.genre}?.tmdbId
    fun acceptsGenre(r:Request,ids:Set<Int>)=valid(r)&&(genreId(r)?.let{it in ids}?:true)
    fun nextPage(index:Int,pages:Int):Int?=if(index in 1..6&&index<pages)index+1 else null
    fun window(lowMemory:Boolean)=if(lowMemory)10 else 16
    fun episodeWindow(lowMemory:Boolean)=if(lowMemory)12 else 20
    fun clampPage(page:Int,count:Int,size:Int):Int=page.coerceIn(0,((count.coerceAtLeast(1)-1)/size.coerceAtLeast(1)))
    fun image(path:String,wide:Boolean=false):String=if(!path.contains("..")&&path.matches(Regex("/[A-Za-z0-9._-]{1,160}")))"https://image.tmdb.org/t/p/${if(wide)"w780" else "w500"}$path" else ""
    fun year(date:String)=date.takeIf{it.matches(Regex("[0-9]{4}-[0-9]{2}-[0-9]{2}"))}?.take(4)?.takeIf{it.toIntOrNull() in 1000..9999}.orEmpty()
}
