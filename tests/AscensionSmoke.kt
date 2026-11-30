package com.kinetiq.player.fireos
fun main(){
    val key=Policy.key("source:1","Blue Box","episode:8")
    check(NexusIdentity.parse(key)==NexusIdentity.Media("source:1","Blue Box","episode:8"))
    check(NexusIdentity.parse(key+"x")==null)
    check(NexusIdentity.parse("99999:a")==null)
    check(RuntimeCore.execute("function searchResults(q){return Promise.resolve([{title:q}]);}","searchResults","Kinetiq").contains("Kinetiq"))
    check(RuntimeCore.execute("function searchResults(q){return typeof Packages;}","searchResults","")=="\"undefined\"")
    check(runCatching{RuntimeCore.execute("function searchResults(q){while(true){}}","searchResults","")}.isFailure)
    check(runCatching{RuntimeCore.execute("function searchResults(q){return fetch(q)}","searchResults","https://example.org")}.isFailure)
    check(runCatching{RuntimeCore.execute("function searchResults(q){return q}","evil","")}.isFailure)
    println("ASCENSION: 8 assertions passed")
}
