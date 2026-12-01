package com.kinetiq.player.fireos
fun main(){
    val p=DeveloperReportPolicy
    check(p.endpoint("https://kinetiq-support.owner.workers.dev/")=="https://kinetiq-support.owner.workers.dev")
    listOf("http://kinetiq-support.owner.workers.dev","https://evil.com","https://owner.workers.dev","https://kinetiq-support.owner.workers.dev/path","https://kinetiq-support.owner.workers.dev?x=1","https://kinetiq-support.owner.workers.dev:1234","https://evil@kinetiq-support.owner.workers.dev","https://127.0.0.1").forEach{check(p.endpoint(it)==null)}
    check(p.validToken("a".repeat(32)));check(!p.validToken("short"));check(!p.validToken("a".repeat(32)+"\n"))
    check(p.result("No compatible direct media • Provider denied access (HTTP 403)")!=null)
    check(p.result("Playback failed • Media3 error 2004")!=null);check(p.result("Installer status -1")!=null)
    check(p.result("100 decoded media candidates")!=null);check(p.result("HTTP 403 https://secret.example")==null);check(p.result("cookie=session")==null)
    val rows=p.rows(mapOf("aniworld-v1" to mapOf("Media3" to "Playback failed • HTTP 403","extractEpisodes" to "20 decoded episodes","arbitrary" to "Handler returned","searchResults" to "https://secret.example"),"unapproved-id" to mapOf("Media3" to "Preparing media"),"updater" to mapOf("selection" to "Already current")),setOf("aniworld-v1"))
    check(rows.size==3);check(rows.first().source=="updater");check(rows.none{it.result.contains("https://")})
    println("21 developer report policy assertions passed")
}
