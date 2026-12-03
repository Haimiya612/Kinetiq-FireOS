package com.kinetiq.player.fireos

fun main(){
    val p=ImmersionPolicy
    var n=0
    fun verify(value:Boolean){check(value){"IMMERSION assertion ${n+1}"};n++}
    for(w in 320..1920 step 40)for(h in 320..1080 step 20){
        verify(p.stickyAllowed(w,h)==(w>=540&&h>=400))
        if(p.stickyAllowed(w,h)){
            for(low in listOf(true,false)){
                val stage=p.stickyHeight(h,low)
                val poster=p.posterWidth(w,h,low)
                val landscape=p.landscapeWidth(w,low)
                verify(stage in 148..if(low)210 else 270)
                verify(poster in 96..if(low)132 else 160)
                verify(landscape in 140..if(low)184 else 220)
                verify(stage+poster*3/2+81<=h)
                verify(stage+landscape*9/16+81<=h)
            }
            verify(p.stickyHeight(h,true)<=p.stickyHeight(h,false))
            verify(p.posterWidth(w,h,true)<=p.posterWidth(w,h,false))
            verify(p.landscapeWidth(w,true)<=p.landscapeWidth(w,false))
        }
    }
    verify(p.navWidth(true)>p.navWidth(false));verify(p.navWidth(false)==52);verify(p.navWidth(true)==170)
    val c=ImmersionPolicy.Context("p1","s1","digest","FOR_YOU","","")
    val key=Policy.key("s1","id","")
    val other=Policy.key("s2","id","")
    verify(key!=other);verify(p.restoreKey(c,c,key,listOf(key,other))==key)
    verify(p.restoreKey(c,c,key,listOf(other))==null);verify(p.restoreKey(null,c,key,listOf(key))==null);verify(p.restoreKey(c,c,null,listOf(key))==null)
    for(changed in listOf(c.copy(profile="p2"),c.copy(source="s2"),c.copy(digest="new"),c.copy(scope="EXPLORE"),c.copy(genre="romance"),c.copy(category="new")))verify(p.restoreKey(c,changed,key,listOf(key))==null)
    verify(Policy.key("Continue watching",key,"")!=Policy.key("My List",key,""))
    verify(Policy.key("s1","same","shelf-a")!=Policy.key("s1","same","shelf-b"))
    for(scope in CinemaHomePolicy.Scope.entries)for(kind in listOf("movie","series","anime","live","manga","unknown")){
        val expected=when(scope){CinemaHomePolicy.Scope.FOR_YOU,CinemaHomePolicy.Scope.EXPLORE->kind in listOf("movie","series","anime","live");CinemaHomePolicy.Scope.SHOWS->kind in listOf("series","anime");CinemaHomePolicy.Scope.MOVIES->kind=="movie";CinemaHomePolicy.Scope.NEW_HOT->false}
        verify(p.directVisible(scope.name,kind)==expected)
    }
    val epoch=ArtworkPolicy.RequestEpoch()
    for(i in 0 until 40){val first=epoch.next();verify(epoch.current(first));epoch.invalidate();verify(!epoch.current(first));val second=epoch.next();verify(epoch.current(second));verify(!epoch.current(first))}
    println("$n IMMERSION portable assertions passed")
}
