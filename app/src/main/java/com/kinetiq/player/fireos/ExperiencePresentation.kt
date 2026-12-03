package com.kinetiq.player.fireos

/** Shared TV shell, with distinct presentation tokens; no Android or network dependency. */
object ExperiencePresentation {
    data class Spec(val label:String,val radius:Int,val chipRadius:Int,val inset:Int,val darken:Float,val ambient:Float,
                    val heroTitle:Int,val compactTitle:Int,val heroFont:String,val sectionTitle:Int,val infoFraction:Float,
                    val posterScale:Float,val landscapeScale:Float)
    private val specs=linkedMapOf(
        "signature" to Spec("Cinematic signature",8,18,22,.45f,.035f,36,26,"sans-serif-black",23,.61f,1f,1f),
        "cinema" to Spec("Immersive cinema",4,7,22,.45f,.035f,38,27,"sans-serif-black",24,.61f,1f,1f),
        "anime" to Spec("Anime gallery",10,20,20,.22f,.13f,34,25,"sans-serif-medium",23,.63f,.90f,.92f),
        "aurora" to Spec("Ambient streaming",16,22,22,.32f,.11f,35,26,"sans-serif-light",23,.60f,1f,1.03f),
        "nocturne" to Spec("Wide-screen editorial",18,24,26,.42f,.035f,40,28,"sans-serif-light",22,.55f,1.10f,1.18f),
        "studio" to Spec("Streaming studio",8,8,20,.35f,.08f,35,25,"sans-serif-medium",22,.65f,.92f,1f),
        "prism" to Spec("Chromatic gallery",18,20,24,.23f,.16f,38,27,"sans-serif-black",25,.61f,1.05f,1.08f),
        "atelier" to Spec("Editorial cinema",2,2,26,.19f,.065f,37,26,"serif",23,.58f,1.03f,1.10f),
        "signal" to Spec("Video channels",5,12,18,.28f,.06f,32,24,"sans-serif-medium",22,.66f,.88f,1.06f),
        "ember" to Spec("Anime showcase",11,16,20,.27f,.10f,35,25,"sans-serif-condensed",23,.62f,.93f,1f),
        "vault" to Spec("Personal media vault",6,6,18,.25f,.04f,32,24,"sans-serif-medium",21,.66f,.86f,.90f),
        "zen" to Spec("Film archive",0,2,26,.20f,.035f,36,25,"serif",22,.59f,.93f,1f),
        "nebula" to Spec("Immersive worlds",20,24,24,.30f,.13f,39,28,"sans-serif-light",24,.57f,1.08f,1.15f),
        "synthetiq" to Spec("Compact media universe",7,9,18,.26f,.09f,33,24,"sans-serif-medium",22,.65f,.88f,.94f)
    )
    fun supported(id:String)=id in specs
    fun spec(id:String)=specs[id]?:specs.getValue("signature")
    fun infoWidth(id:String,width:Int):Int {
        val safe=width.coerceAtLeast(1)
        return (safe*spec(id).infoFraction).toInt().coerceIn(minOf(190,safe),safe)
    }
    /** Explicit layout overrides use common geometry. Sticky mode never grows past its viewport budget. */
    fun railWidth(id:String,baseline:Int,available:Int,lowMemory:Boolean,sticky:Boolean,themeNative:Boolean,wide:Boolean):Int {
        if(!themeNative)return baseline.coerceAtLeast(1)
        val scale=if(wide)spec(id).landscapeScale else spec(id).posterScale
        val floor=if(wide)140 else 96
        val cap=if(wide){if(lowMemory)184 else 260}else{if(lowMemory)144 else 200}
        val max=minOf(cap,available.coerceAtLeast(1),if(sticky)baseline.coerceAtLeast(1) else cap)
        return (baseline*scale).toInt().coerceIn(minOf(floor,max),max)
    }
    fun wallColumns(id:String,width:Int,baseline:Int,wide:Boolean):Int {
        val scale=if(wide)spec(id).landscapeScale else spec(id).posterScale
        val max=minOf(if(wide)6 else 10,(width.coerceAtLeast(200)/92).coerceAtLeast(1))
        return kotlin.math.round(baseline/scale).toInt().coerceIn(1,max)
    }
    fun galleryColumns(width:Int)=(width.coerceAtLeast(1)/200).coerceIn(1,5)
    fun nearestColumn(index:Int,count:Int)=index.coerceIn(0,(count-1).coerceAtLeast(0))
}
