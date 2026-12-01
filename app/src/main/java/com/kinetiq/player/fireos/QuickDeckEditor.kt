package com.kinetiq.player.fireos

import android.app.Activity

/** TV-friendly add/remove/reorder using D-pad dialogs, rather than touch drag. */
object QuickDeckEditor {
    fun show(activity:Activity,store:Store,profile:String,onChange:()->Unit){
        val pins=store.quickDeck(profile)
        fun update(next:List<QuickDeckPolicy.Action>){store.setQuickDeck(profile,next);onChange();show(activity,store,profile,onChange)}
        val choices=mutableListOf<SignatureDialog.Choice>()
        pins.forEachIndexed{index,action->choices+=SignatureDialog.Choice("${index+1}. ${action.label}"){
            val edits=mutableListOf<SignatureDialog.Choice>()
            if(index>0)edits+=SignatureDialog.Choice("Move earlier"){update(QuickDeckPolicy.move(pins,action,-1))}
            if(index+1<pins.size)edits+=SignatureDialog.Choice("Move later"){update(QuickDeckPolicy.move(pins,action,1))}
            edits+=SignatureDialog.Choice("Remove pin"){update(pins-action)}
            edits+=SignatureDialog.Choice("Back to Quick Deck"){show(activity,store,profile,onChange)}
            SignatureDialog.show(activity,action.label,choices=edits)
        }}
        if(pins.size<QuickDeckPolicy.maximumPins)choices+=SignatureDialog.Choice("+ Add action"){
            SignatureDialog.show(activity,"Available actions",choices=QuickDeckPolicy.Action.entries.filterNot{it in pins}.map{a->SignatureDialog.Choice(a.label){update(QuickDeckPolicy.add(pins,a))}})
        }
        choices+=SignatureDialog.Choice("Restore defaults"){update(QuickDeckPolicy.defaults)}
        SignatureDialog.show(activity,"Quick Deck editor","${pins.size}/${QuickDeckPolicy.maximumPins} pins • Saved for this profile • Standard controls remain available.",choices)
    }
}
