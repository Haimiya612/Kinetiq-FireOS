package com.kinetiq.player.fireos
fun main(){
    check(ArtworkPolicy.sample(240,1500,200,300)==1)
    check(ArtworkPolicy.sample(1200,1800,300,450)==4)
    check(ArtworkPolicy.sample(100,150,200,300)==1)
    check(!ArtworkPolicy.adequate(100,300,200,300))
    check(ArtworkPolicy.adequate(200,300,200,300))
    check(ArtworkPolicy.score(400,600,200,300)>ArtworkPolicy.score(100,300,200,300))
    check(SourceLab.failure("https://example.org/private?token=SECRET HTTP 403","")=="Provider denied access (HTTP 403)")
    check(SourceLab.failure("secret-text","")=="Handler or response decoding failed")
    check(SourceLab.failure("Runtime timed out","")=="Runtime or network timeout")
    check(SourceLab.failure("","HTTP 429")=="Provider unavailable or rate limited (HTTP 429)")
    check(SourceLab.playback(null,2004)=="Playback failed • Media3 error 2004")
    SourceLab.clear();SourceLab.record("fixture","searchResults","3 decoded titles");SourceLab.record("fixture","Media3","Playing")
    check(SourceLab.snapshot().getValue("fixture").size==2)
    SourceLab.clear();check(SourceLab.snapshot().isEmpty())
    println("HORIZON II portable policy checks: 13 passed")
}
