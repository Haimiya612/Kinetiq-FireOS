package com.kinetiq.player.fireos

/** Metadata collections are independent of provider catalogues. Never infer stream availability. */
object VisionPolicy {
    data class Collection(val id:String,val title:String,val subtitle:String,val genre:String?,val tint:Int)
    val collections=listOf(
        Collection("trending","Trending anime","What's popular right now",null,0xff357ec8.toInt()),
        Collection("romance","Romance","Stories of connection","Romance",0xffc04b83.toInt()),
        Collection("action","Action","High-energy adventures","Action",0xffe36b38.toInt()),
        Collection("fantasy","Fantasy","Other worlds await","Fantasy",0xff8865d5.toInt()),
        Collection("slice","Slice of life","Everyday stories","Slice of Life",0xff329b89.toInt()),
        Collection("mystery","Mystery","Secrets and suspense","Mystery",0xff5366a6.toInt()),
        Collection("comedy","Comedy","A lighter mood","Comedy",0xffdca84b.toInt()),
        Collection("drama","Drama","Stories that stay with you","Drama",0xffa65370.toInt()),
        Collection("scifi","Sci-fi","Beyond the ordinary","Sci-Fi",0xff418dba.toInt())
    )
    data class Request(val owner:String,val collection:String,val page:Int,val epoch:Long)
    fun valid(request:Request)=request.owner.isNotBlank()&&collections.any{it.id==request.collection}&&request.page in 1..7&&request.epoch>0
    fun accepts(expected:Request?,actual:Request,owner:String?)=valid(actual)&&expected==actual&&owner==actual.owner
    fun pageSize(lowMemory:Boolean)=if(lowMemory)10 else 16
    fun nextPage(index:Int,more:Boolean)=if(more&&index in 1..6)index+1 else null
    fun <T> visible(collection:Collection,items:List<T>,id:(T)->Int,genres:(T)->List<String>):List<T> = items.filter{item->id(item)>0&&(collection.genre==null||collection.genre in genres(item))}.distinctBy(id).take(30)
    /** A possible catalogue match, never a playback or identity guarantee. Reject ambiguity and conflicting known years. */
    fun <T> uniqueTitleMatch(aliases:List<String>,year:Int?,candidates:List<T>,identity:(T)->String,title:(T)->String,candidateYear:(T)->Int?):T? {
        val keys=aliases.take(24).map(MetadataPolicy::normalized).filter{it.isNotBlank()}.toSet()
        if(keys.isEmpty()||candidates.size>500)return null
        return candidates.asSequence().filter{item->
            val y=candidateYear(item)
            identity(item).isNotBlank()&&MetadataPolicy.normalized(title(item)) in keys&&(year==null||y==null||year==y)
        }.distinctBy(identity).take(2).toList().singleOrNull()
    }
    fun metadataArtwork(url:String):String=Policy.https(url)?.takeIf{Policy.host(it) in setOf("s4.anilist.co","s3.anilist.co","img.anili.st")}.orEmpty()
    fun key(collection:Collection,id:Int)= "vision:${collection.id}:$id"
    fun trailerLookup(allowed:Boolean,hidden:Boolean,section:String,exactId:Int?,busy:Boolean,loaded:Boolean,status:String)=allowed&&!hidden&&section in setOf("Trailers","Related")&&(exactId?:0)>0&&!busy&&!loaded&&status.isBlank()
}
