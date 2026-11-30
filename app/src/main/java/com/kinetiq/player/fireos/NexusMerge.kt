package com.kinetiq.player.fireos

/** Server-assigned monotonic revisions, never wall-clock last-write or max playback position.
 * Pure shared contract prototype; not wired to live profiles until authenticated cloud sync exists. */
object NexusMerge {
    enum class Kind { FAVORITE, PROGRESS, HISTORY_RESET }
    data class Event(val profile:String,val revision:Long,val mutation:String,val kind:Kind,val key:String="",val favorite:Boolean=false,val position:Long=0,val duration:Long=0,val completed:Boolean=false)
    data class Snapshot(val profile:String,val revision:Long=0,val favorites:Map<String,Boolean> = emptyMap(),val progress:Map<String,Event> = emptyMap())
    fun apply(state:Snapshot,event:Event):Snapshot {
        require(state.profile==event.profile&&event.profile.isNotBlank()&&event.mutation.isNotBlank())
        if(event.revision<=state.revision)return state
        require(event.revision==state.revision+1){"Missing server revision"}
        return when(event.kind){
            Kind.FAVORITE->{val media=requireNotNull(NexusIdentity.parse(event.key));require(media.episode.isEmpty());state.copy(revision=event.revision,favorites=state.favorites+(event.key to event.favorite))}
            Kind.PROGRESS->{val media=requireNotNull(NexusIdentity.parse(event.key));require(media.episode.isNotBlank()&&event.duration>0&&event.position in 0..event.duration);state.copy(revision=event.revision,progress=state.progress+(event.key to event))}
            Kind.HISTORY_RESET->state.copy(revision=event.revision,progress=emptyMap())
        }
    }
}
