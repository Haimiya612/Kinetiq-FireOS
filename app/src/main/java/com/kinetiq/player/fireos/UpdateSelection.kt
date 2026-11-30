package com.kinetiq.player.fireos

/** Pure release selection. No network, Android, or signing secrets. */
data class UpdateOffer(val version:String,val build:Long,val url:String,val bytes:Long,val sha:String,val certificate:String,val notes:String,val test:Boolean=false)
data class UpdateDecision(val compatible:UpdateOffer?,val newest:UpdateOffer?)
object UpdateSelection {
    private fun parts(v:String):List<Int> = v.split('.').map { it.toIntOrNull()?.takeIf { n -> n>=0 } ?: return emptyList() }
    private fun compare(a:String,b:String):Int {
        val x=parts(a);val y=parts(b)
        require(x.size==3&&y.size==3)
        for(i in 0..2) if(x[i]!=y[i]) return x[i].compareTo(y[i])
        return 0
    }
    fun newer(offer:UpdateOffer,version:String,build:Long):Boolean =
        offer.build>build && runCatching { compare(offer.version,version)>=0 }.getOrDefault(false)
    fun choose(offers:List<UpdateOffer>,version:String,build:Long,certificate:String):UpdateDecision {
        val candidates=offers.filter { newer(it,version,build) }
        val order=Comparator<UpdateOffer> { a,b -> compare(a.version,b.version).takeIf { it!=0 } ?: a.build.compareTo(b.build) }
        val same=candidates.filter { it.certificate.equals(certificate,ignoreCase=true) }
        // Prefer stable channel when it can update this installation; same-signer test offers remain explicit.
        val compatible=same.filterNot { it.test }.maxWithOrNull(order) ?: same.maxWithOrNull(order)
        return UpdateDecision(compatible,candidates.maxWithOrNull(order))
    }
}
