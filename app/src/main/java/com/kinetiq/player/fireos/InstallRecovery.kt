package com.kinetiq.player.fireos

/** Persisted installer attempt reconciliation. Callback success is not installed-build evidence. */
object InstallRecovery {
    enum class Route { SESSION, STANDARD }
    enum class State { IDLE, WAITING, RETRY, INSTALLED }
    const val SUCCESS_GRACE_MS=15_000L
    fun mayContinue(explicit:Boolean,verified:Boolean,foreground:Boolean,busy:Boolean,pending:Boolean)=explicit&&verified&&foreground&&!busy&&!pending
    fun reconcile(pending:Long,installed:Long,hasSession:Boolean,sessionExists:Boolean,standardActive:Boolean,reportedSuccess:Boolean,startedAt:Long,now:Long):State {
        if(pending<=0)return State.IDLE
        if(installed>=pending)return State.INSTALLED
        if(hasSession&&sessionExists||standardActive)return State.WAITING
        if(reportedSuccess&&startedAt>0&&now>=startedAt&&now-startedAt<SUCCESS_GRACE_MS)return State.WAITING
        return State.RETRY
    }
}
