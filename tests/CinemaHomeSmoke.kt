package com.kinetiq.player.fireos
fun main(){
    val p=CinemaHomePolicy;var n=0
    fun verify(value:Boolean){check(value){"Cinema assertion ${n+1}"};n++}
    val cards=listOf("movie","Movie","show","", "fast")
    for(scope in CinemaHomePolicy.Scope.entries){verify(p.scope(scope.name)==scope);verify(p.visibleCards(scope,"New releases",cards){it}==when(scope){CinemaHomePolicy.Scope.SHOWS->listOf("show","","fast");CinemaHomePolicy.Scope.MOVIES->listOf("movie","Movie");else->cards})}
    verify(p.scope("unknown")==CinemaHomePolicy.Scope.FOR_YOU);verify(p.visibleCards(CinemaHomePolicy.Scope.NEW_HOT,"Archive",cards){it}.isEmpty());for(label in listOf("new","neu","hot","trending","popular","beliebt","top","aktuell","derzeit"))verify(p.visibleCards(CinemaHomePolicy.Scope.NEW_HOT,label.uppercase(),cards){it}==cards)
    verify(p.genres.size==65);verify(p.genres.distinctBy{it.id}.size==65);for(g in p.genres){verify(p.genre(g.id)==g);verify(g.terms.isNotEmpty());verify(g.examples.isNotEmpty());for(term in g.terms){verify(p.genreMatches(term,"","",g));verify(p.genreMatches("",term.uppercase(),null,g));verify(p.genreMatches("","",term,g))};verify(!p.genreMatches("ZZZ","ZZZ",null,g))}
    verify(p.genreMatches("id","title",null,null));verify(p.genre("missing")==null)
    for(scope in CinemaHomePolicy.Scope.entries){verify(p.featured(listOf("first","second"),scope,true,listOf("continue"),listOf("fav"),listOf("recent"))=="first");verify(p.featured(emptyList(),scope,true,listOf("continue"),listOf("fav"),listOf("recent"))==null);verify(p.featured(emptyList(),scope,false,listOf("continue"),listOf("fav"),listOf("recent"))==if(scope==CinemaHomePolicy.Scope.FOR_YOU)"continue" else null)}
    verify(p.featured(emptyList(),CinemaHomePolicy.Scope.FOR_YOU,false,emptyList(),listOf("fav"),listOf("recent"))=="fav");verify(p.featured(emptyList(),CinemaHomePolicy.Scope.FOR_YOU,false,emptyList(),emptyList(),listOf("recent"))=="recent")
    val one="source-a" to "same";val two="source-b" to "same";val three="source-c" to "different";verify(p.recent(listOf(one,two,three,three),listOf(one),emptyList()){it}==listOf(two,three));verify(p.recent(listOf(one,two,three),listOf(one),listOf(two)){it}==listOf(three))
    verify(!p.allowProviderFeed(CinemaHomePolicy.Scope.MOVIES));verify(!p.allowProviderFeed(CinemaHomePolicy.Scope.SHOWS));verify(p.allowProviderFeed(CinemaHomePolicy.Scope.EXPLORE));for(w in listOf(100,300,480,720,1080,1920,4000)){verify(p.heroHeight(w,true) in 180..280);verify(p.heroHeight(w,false) in 200..340)}
    verify(p.pageSize(true)==12);verify(p.pageSize(false)==18)
    for((label,season) in listOf("S02E04" to 2,"season 12 episode 3" to 12,"2x05" to 2,"S0E1" to null,"Episode 12" to null,"12" to null,"123x12" to null,"season 1 ep 2" to 1,"S1 E 22" to 1)){verify(p.season(label)==season)}
    for(f in CinemaHomePolicy.EpisodeFilter.entries)for(watched in listOf(false,true)){val expected=f==CinemaHomePolicy.EpisodeFilter.ALL||f==CinemaHomePolicy.EpisodeFilter.WATCHED&&watched||f==CinemaHomePolicy.EpisodeFilter.UNWATCHED&&!watched;verify(p.episodeMatches(f,watched,null,"Episode 4")==expected);verify(p.episodeMatches(f,watched,2,"S02E04")==expected);verify(!p.episodeMatches(f,watched,2,"Episode 4"));verify(!p.episodeMatches(f,watched,2,"S03E04"))}
    println("$n CINEMA HOME portable assertions passed")
}
