package com.kinetiq.player.fireos

import org.junit.Assert.*
import org.junit.Test

class InstallRecoveryTest {
    private fun state(pending:Long=20,installed:Long=10,session:Boolean=false,exists:Boolean=false,standard:Boolean=false,success:Boolean=false,started:Long=1000,now:Long=2000)=InstallRecovery.reconcile(pending,installed,session,exists,standard,success,started,now)
    @Test fun installedBuildIsAuthoritative(){assertEquals(InstallRecovery.State.INSTALLED,state(installed=20));assertEquals(InstallRecovery.State.IDLE,state(pending=-1));assertEquals(InstallRecovery.State.WAITING,state(success=true));assertEquals(InstallRecovery.State.RETRY,state(success=true,now=16000))}
    @Test fun sessionsAndProcessRestart(){assertEquals(InstallRecovery.State.WAITING,state(session=true,exists=true));assertEquals(InstallRecovery.State.RETRY,state(session=true,exists=false));assertEquals(InstallRecovery.State.WAITING,state(standard=true));assertEquals(InstallRecovery.State.RETRY,state())}
    @Test fun onlyExplicitForegroundContinuation(){assertTrue(InstallRecovery.mayContinue(true,true,true,false,false));assertFalse(InstallRecovery.mayContinue(false,true,true,false,false));assertFalse(InstallRecovery.mayContinue(true,true,false,false,false));assertFalse(InstallRecovery.mayContinue(true,true,true,true,false));assertFalse(InstallRecovery.mayContinue(true,true,true,false,true));assertFalse(InstallRecovery.mayContinue(true,false,true,false,false))}
    @Test fun clockAndStorage(){assertEquals(InstallRecovery.State.RETRY,state(success=true,started=0));assertEquals(InstallRecovery.State.RETRY,state(success=true,now=500));assertEquals(36_971_520L,UpdateVerification.minimumInstallSpace(16_000_000));assertTrue("APK signer mismatch" in UpdateVerification.integrityReasons);assertFalse("Insufficient storage" in UpdateVerification.integrityReasons)}
}
