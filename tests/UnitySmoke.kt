package com.kinetiq.player.fireos

fun main(){
    val u=UnityPolicy;var n=0
    fun verify(v:Boolean){check(v){"UNITY assertion ${n+1}"};n++}
    verify(u.genres("Movies").size==9);verify(u.genres("Series").size==8);verify(u.genres("Anime").isEmpty())
    verify(u.endpoint("Movies")=="movie");verify(u.endpoint("Series")=="tv");verify(u.endpoint("../../bad")==null)
    for(kind in listOf("Movies","Series")){
        val genres=u.genres(kind);verify(genres.map{it.key}.distinct().size==genres.size)
        for(g in genres){
            verify(g.tint ushr 24==255)
            for(page in -1..9)for(epoch in -1L..8L){
                val r=UnityPolicy.Request("profile-a",kind,g.key,page,epoch);val valid=page in 1..7&&epoch>0
                verify(u.valid(r)==valid);verify(u.accepts(r,r,"profile-a")==valid);verify(!u.accepts(r,r,"profile-b"));verify(!u.accepts(r.copy(epoch=epoch+1),r,"profile-a"));verify(!u.accepts(null,r,"profile-a"));verify(!u.valid(r.copy(owner="")))
                if(valid){verify(u.acceptsGenre(r,setOfNotNull(g.tmdbId)));verify(u.acceptsGenre(r,emptySet())==(g.tmdbId==null))}
            }
        }
    }
    verify(u.genreId(UnityPolicy.Request("a","Movies","action",1,1))==28);verify(u.genreId(UnityPolicy.Request("a","Series","action",1,1))==10759)
    for(index in -1..9)for(pages in -1..20)verify(u.nextPage(index,pages)==if(index in 1..6&&index<pages)index+1 else null)
    for(count in 0..300)for(low in listOf(true,false))for(page in -1..30){val size=u.episodeWindow(low);val clamped=u.clampPage(page,count,size);verify(clamped>=0);verify(clamped*size<count||count==0);verify(clamped<=((count.coerceAtLeast(1)-1)/size))}
    for(s in listOf("", "https://bad.example/p.jpg","//bad.jpg","/../foo.jpg","/foo..jpg","/a/b.jpg","/foo?token=x","/foo#x","/foo%2F.jpg","/a\\b.jpg","/"+"x".repeat(161)))verify(u.image(s).isEmpty())
    verify(u.image("/abc.jpg")=="https://image.tmdb.org/t/p/w500/abc.jpg");verify(u.image("/abc.jpg",true)=="https://image.tmdb.org/t/p/w780/abc.jpg")
    verify(u.year("2026-12-03")=="2026");verify(u.year("bad").isEmpty());verify(u.year("0000-01-01").isEmpty());verify(u.year("99999").isEmpty())
    verify(u.window(true)<u.window(false));verify(u.episodeWindow(true)<u.episodeWindow(false));println("$n UNITY portable assertions passed")
}
