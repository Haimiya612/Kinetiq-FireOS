package com.kinetiq.player.fireos

/** Pure invariants shared by download and installer verification. */
object UpdateVerification {
    val localReasons=setOf("Insufficient storage","APK size mismatch","APK size mismatch or missing file","APK SHA-256 mismatch","Could not save verified APK","Fire OS could not parse APK","Missing or ambiguous signing identity","APK package mismatch","APK build mismatch","APK version mismatch","APK signer mismatch","APK is not newer")
    val integrityReasons=localReasons-"Insufficient storage"-"Could not save verified APK"
    fun minimumInstallSpace(bytes:Long):Long {require(bytes in 1..80L*1024*1024);return bytes+20L*1024*1024}
    fun minimumSpace(bytes:Long):Long {require(bytes in 1..80L*1024*1024);return bytes*2+20L*1024*1024}
    fun progressBucket(received:Long,expected:Long):Int {require(expected>0&&expected<=80L*1024*1024);return ((received.coerceIn(0L,expected)*10)/expected).toInt()}
    fun installedTarget(pending:Long,installed:Long)=pending>0&&installed>=pending
    fun identityFailure(offer:UpdateOffer,packageName:String,installedBuild:Long,installedCertificate:String,archivePackage:String,archiveBuild:Long,archiveVersion:String?,archiveCertificate:String):String?=when{
        archivePackage!=packageName->"APK package mismatch"
        archiveBuild!=offer.build->"APK build mismatch"
        archiveVersion!=offer.version->"APK version mismatch"
        archiveBuild<=installedBuild->"APK is not newer"
        !archiveCertificate.equals(offer.certificate,true)||!archiveCertificate.equals(installedCertificate,true)->"APK signer mismatch"
        else->null
    }
}
