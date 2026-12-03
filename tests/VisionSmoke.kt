package com.kinetiq.player.fireos

fun main(){
    val p=VisionPolicy;var count=0
    fun verify(value:Boolean){check(value){"VISION assertion ${count+1}"};count++}
    data class Media(val id:Int,val genres:List<String>)
    verify(p.collections.size==9);verify(p.collections.distinctBy{it.id}.size==9)
    for(c in p.collections){
        verify(TvDiscoveryPolicy.validGenre(c.genre));verify(c.tint ushr 24==255)
        for(page in -1..9)for(epoch in -1L..8L){
            val req=VisionPolicy.Request("owner",c.id,page,epoch)
            val valid=page in 1..7&&epoch>0
            verify(p.valid(req)==valid)
            verify(p.accepts(req,req,"owner")==valid)
            verify(!p.accepts(req,req,"another"));verify(!p.accepts(req,req,null))
            verify(!p.accepts(req.copy(epoch=epoch+1),req,"owner"))
            verify(!p.accepts(req.copy(page=page+1),req,"owner"))
            verify(!p.accepts(req.copy(collection="other"),req,"owner"))
            verify(!p.accepts(null,req,"owner"))
        }
        val fixtures=(1..50).map{Media(it,if(it%2==0)listOfNotNull(c.genre)else listOf("other"))}+Media(2,listOfNotNull(c.genre))+Media(0,listOfNotNull(c.genre))
        val titles=p.visible(c,fixtures,{it.id},{it.genres})
        verify(titles.size==if(c.genre==null)30 else 25)
        verify(titles.map{it.id}.distinct().size==titles.size)
        verify(titles.all{it.id>0&&(c.genre==null||c.genre in it.genres)})
        verify(p.key(c,1)!=p.key(c,2));verify(p.key(c,0)!=p.key(c,1))
        for(index in -5..10)for(more in listOf(true,false))verify(p.nextPage(index,more)==if(more&&index in 1..6)index+1 else null)
    }
    verify(p.pageSize(true)<p.pageSize(false));verify(p.pageSize(false)<=30)
    for(allowed in listOf(true,false))for(hidden in listOf(true,false))for(section in listOf("Episodes","Trailers","Related","About","Source"))for(id in listOf(null,-1,0,1,100))for(busy in listOf(true,false))for(loaded in listOf(true,false))for(status in listOf("","error")){
        verify(p.trailerLookup(allowed,hidden,section,id,busy,loaded,status)==(allowed&&!hidden&&(section=="Trailers"||section=="Related")&&(id?:0)>0&&!busy&&!loaded&&status.isBlank()))
    }
    data class SourceTitle(val id:String,val name:String,val year:Int?)
    val a=SourceTitle("a","Blue Box",2024);val b=SourceTitle("b","Blue Box",2025);val unknown=SourceTitle("c","Blue Box",null)
    fun match(items:List<SourceTitle>,year:Int?,aliases:List<String> = listOf("Blue Box"))=p.uniqueTitleMatch(aliases,year,items,{it.id},{it.name},{it.year})
    verify(match(listOf(a,b),2024)==a);verify(match(listOf(a,b),null)==null);verify(match(listOf(a,unknown),2024)==null)
    verify(match(listOf(a,a),2024)==a);verify(match(listOf(b),2024)==null);verify(match(listOf(unknown),2024)==unknown)
    verify(match(listOf(a.copy(name="Blue Box Season 2")),2024)==null);verify(match(listOf(a.copy(name="BLUE BOX")),2024)?.id=="a")
    verify(match(listOf(a),2024,listOf("Other","Blue Box"))==a);verify(match(listOf(a),2024,listOf(""))==null)
    verify(match(List(501){a.copy(id="id-$it")},2024)==null)
    for(url in listOf("https://s4.anilist.co/file.jpg","https://s3.anilist.co/image.png","https://img.anili.st/a.webp"))verify(p.metadataArtwork(url)==url)
    for(url in listOf("http://s4.anilist.co/a","https://example.org/a","https://s4.anilist.co.evil.example/a","https://user@s4.anilist.co/a","https://s4.anilist.co/a#fragment",""))verify(p.metadataArtwork(url).isBlank())
    println("$count VISION portable assertions passed")
}
