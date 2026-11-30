package com.kinetiq.player.fireos
fun main(){
    fun offer(v:String,b:Long,c:String="same",test:Boolean=false)=UpdateOffer(v,b,"",1,"",c,"",test)
    val a=offer("0.4.0",100601);val b=offer("0.4.1",100701,test=true);val wrong=offer("0.5.0",100801,"different")
    check(UpdateSelection.choose(listOf(b,a,wrong),"0.3.0",100501,"same").compatible==a)
    check(UpdateSelection.choose(listOf(b,wrong),"0.3.0",100501,"same").compatible==b)
    check(UpdateSelection.choose(listOf(wrong),"0.3.0",100501,"same").compatible==null)
    check(UpdateSelection.choose(listOf(wrong),"0.3.0",100501,"same").newest==wrong)
    check(!UpdateSelection.newer(offer("0.2.0",100901),"0.3.0",100501))
    check(!UpdateSelection.newer(offer("0.5.0",100401),"0.3.0",100501))
    check(UpdateSelection.newer(offer("0.3.0",100601),"0.3.0",100501))
    check(!UpdateSelection.newer(offer("bad",100901),"0.3.0",100501))
    check(UpdateSelection.choose(listOf(offer("0.4.0",100601),offer("0.4.0",100701)),"0.3.0",100501,"same").compatible?.build==100701L)
    println("9 update selection assertions passed")
}
