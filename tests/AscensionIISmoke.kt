package com.kinetiq.player.fireos
fun main(){
    var calls=0
    val reply="""{"ok":true,"status":200,"body":"hello","headers":{"content-type":"text/plain"}}"""
    val result=RuntimeCore.executeNetwork("function searchResults(q){return fetchv2('/search',{},'GET').then(function(r){return {q:q,body:r.body,type:r.headers.get('Content-Type')};});}","searchResults","[\"Kinetiq\"]"){url,headers,method,body,options->check(url=="/search"&&method=="GET"&&body.isEmpty());calls++;reply}
    check(calls==1&&result.contains("Kinetiq")&&result.contains("hello")&&result.contains("text/plain"))
    val args=RuntimeCore.executeNetwork("function extractStreamUrl(x,y){return [x,y];}","extractStreamUrl","[\"ep\",\"dub\"]"){_,_,_,_,_->error("Unexpected request")}
    check(args=="[\"ep\",\"dub\"]")
    check(runCatching{RuntimeCore.executeNetwork("function searchResults(q){return fetch(q)}","searchResults","[\"test\"]"){_,_,_,_,_->"{\"error\":\"Denied\"}"}}.isFailure)
    check(RuntimeCore.executeNetwork("function searchResults(q){return typeof Packages;}","searchResults","[]"){_,_,_,_,_->error("Unexpected request")}=="\"undefined\"")
    val missing=runCatching{RuntimeCore.execute("var x=1;","searchResults","x")}.exceptionOrNull()!!
    check(RuntimeCore.diagnostic(missing)=="Required JavaScript handler missing")
    val syntax=runCatching{RuntimeCore.execute("function searchResults( {","searchResults","x")}.exceptionOrNull()!!
    check(RuntimeCore.diagnostic(syntax)=="QuickJS syntax, runtime or response error")
    val reject=runCatching{RuntimeCore.executeNetwork("function searchResults(q){return fetch(q)}","searchResults","[\"test\"]"){_,_,_,_,_->"{\"error\":\"Denied\"}"}}.exceptionOrNull()!!
    check(RuntimeCore.diagnostic(reject).startsWith("JavaScript handler failed:"))
    val has=RuntimeCore.executeNetwork("function searchResults(q){return fetch(q).then(function(r){return r.headers.has('CONTENT-TYPE');});}","searchResults","[\"x\"]"){_,_,_,_,_->reply}
    check(has=="true")
    println("ASCENSION II.1: 9 bridge assertions passed")
}
