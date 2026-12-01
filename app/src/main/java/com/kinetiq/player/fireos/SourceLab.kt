package com.kinetiq.player.fireos

/** Session-only stage ledger. Callers supply counts or fixed categories, never raw URLs/results. */
object SourceLab {
    private val rows=linkedMapOf<String,LinkedHashMap<String,String>>()
    private val resolutions=linkedMapOf<String,Pair<Int,Int>>()
    @Synchronized fun recordResolution(source:String,success:Boolean){
        if(source !in resolutions&&resolutions.size>=80)resolutions.remove(resolutions.keys.first())
        val (yes,no)=resolutions[source]?: (0 to 0)
        resolutions[source]=if(success)(yes+1).coerceAtMost(10000) to no else yes to (no+1).coerceAtMost(10000)
    }
    @Synchronized fun resolutionSummary(source:String):String? {
        val (yes,no)=resolutions[source]?:return null
        val percent=ResolutionEvidence.percent(yes,no)?:return null
        return "Session stream resolution: $percent% ($yes/${yes+no}); not playback success"
    }
    @Synchronized fun record(source:String,stage:String,result:String){
        if(source !in rows && rows.size>=80)rows.remove(rows.keys.first())
        val entry=rows.getOrPut(source){linkedMapOf()};entry[stage]=result
    }
    @Synchronized fun snapshot():Map<String,Map<String,String>> = rows.mapValues{it.value.toMap()}
    @Synchronized fun clear(){rows.clear();resolutions.clear()}
    fun failure(raw:String,network:String):String {
        val combined="$raw $network"
        val http=Regex("(?i)\\bHTTP (\\d{3})\\b").findAll(combined).lastOrNull()?.groupValues?.get(1)?.toIntOrNull()
        return when {
            http in listOf(401,403)->"Provider denied access (HTTP $http)"
            http in listOf(429,503)->"Provider unavailable or rate limited (HTTP $http)"
            combined.contains("cooldown",true)->"Provider cooldown or request budget"
            combined.contains("handler missing",true)->"Handler missing"
            combined.contains("timed out",true)||combined.contains("timeout",true)->"Runtime or network timeout"
            combined.contains("DNS",true)||combined.contains("public address",true)->"DNS or destination validation"
            combined.contains("TLS",true)->"TLS verification failed"
            combined.contains("size",true)||combined.contains("limit exceeded",true)->"Runtime or response size limit"
            combined.contains("unsafe destination",true)||combined.contains("non-https",true)->"Destination rejected"
            combined.contains("syntax",true)->"JavaScript syntax failure"
            combined.contains("unsupported",true)->"Unsupported runtime capability or request"
            http!=null->"Last network response HTTP $http"
            combined.contains("No network request",true)->"No network request issued"
            else->"Handler or response decoding failed"
        }
    }
    fun playback(code:Int?,errorCode:Int):String=if(code!=null&&code in 100..599)"Playback failed • HTTP $code" else "Playback failed • Media3 error $errorCode"
}
