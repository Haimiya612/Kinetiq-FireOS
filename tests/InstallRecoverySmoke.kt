package com.kinetiq.player.fireos

fun main(){
    val p=InstallRecovery;var checks=0
    fun verify(v:Boolean){check(v){"INSTALL RECOVERY assertion ${checks+1}"};checks++}
    val times=listOf(0L,1L,999L,1000L,15999L,16000L,16001L,Long.MAX_VALUE)
    for(pending in listOf(-1L,0L,10L,20L))for(installed in listOf(0L,9L,10L,20L,21L))
        for(hasSession in listOf(false,true))for(exists in listOf(false,true))for(standard in listOf(false,true))for(success in listOf(false,true))for(now in times){
            val state=p.reconcile(pending,installed,hasSession,exists,standard,success,1000L,now)
            val expected=when{
                pending<=0->InstallRecovery.State.IDLE
                installed>=pending->InstallRecovery.State.INSTALLED
                hasSession&&exists||standard->InstallRecovery.State.WAITING
                success&&now in 1000L until 16000L->InstallRecovery.State.WAITING
                else->InstallRecovery.State.RETRY
            }
            verify(state==expected)
            verify((state==InstallRecovery.State.INSTALLED)==(pending>0&&installed>=pending))
        }
    for(explicit in listOf(false,true))for(verified in listOf(false,true))for(foreground in listOf(false,true))for(busy in listOf(false,true))for(pending in listOf(false,true))
        verify(p.mayContinue(explicit,verified,foreground,busy,pending)==(explicit&&verified&&foreground&&!busy&&!pending))
    verify(p.reconcile(20,10,false,false,false,true,0,500)==InstallRecovery.State.RETRY)
    verify(p.reconcile(20,10,false,false,false,true,2000,1000)==InstallRecovery.State.RETRY)
    verify(UpdateVerification.minimumInstallSpace(16_000_000)==36_971_520L)
    verify(runCatching{UpdateVerification.minimumInstallSpace(0)}.isFailure)
    verify(runCatching{UpdateVerification.minimumInstallSpace(81L*1024*1024)}.isFailure)
    verify("APK signer mismatch" in UpdateVerification.integrityReasons)
    verify("Insufficient storage" !in UpdateVerification.integrityReasons)
    println("$checks install recovery policy assertions passed")
}
