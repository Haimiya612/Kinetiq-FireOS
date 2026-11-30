package com.kinetiq.player.fireos

import android.os.Bundle
import android.os.SharedMemory
import android.system.OsConstants

/** Read-only UTF-8 shared memory; large payloads never enter the Binder transaction buffer. */
object RuntimePayload {
    fun send(bundle:Bundle,key:String,value:String,max:Int,dispatch:()->Unit){
        val bytes=value.toByteArray(Charsets.UTF_8);require(bytes.size<=max){"Runtime payload exceeds limit"}
        if(bytes.size<=32*1024){bundle.putString(key,value);dispatch();return}
        val mem=SharedMemory.create("kinetiq-runtime",bytes.size)
        try{val buffer=mem.mapReadWrite();try{buffer.put(bytes)}finally{SharedMemory.unmap(buffer)}
            check(mem.setProtect(OsConstants.PROT_READ));bundle.putParcelable(key+"Memory",mem);dispatch()
        }finally{mem.close()}
    }
    @Suppress("DEPRECATION") fun read(bundle:Bundle,key:String,max:Int):String{
        val mem=bundle.getParcelable<SharedMemory>(key+"Memory")
        if(mem==null)return bundle.getString(key).orEmpty().also{require(it.toByteArray(Charsets.UTF_8).size<=max)}
        try{require(mem.size in 1..max);val buffer=mem.mapReadOnly();try{val bytes=ByteArray(mem.size);buffer.get(bytes);return bytes.toString(Charsets.UTF_8)}finally{SharedMemory.unmap(buffer)}}finally{mem.close()}
    }
}
