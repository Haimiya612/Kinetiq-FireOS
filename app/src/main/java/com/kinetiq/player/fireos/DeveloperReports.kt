package com.kinetiq.player.fireos

import android.content.Context
import android.os.Build
import android.security.keystore.KeyGenParameterSpec
import android.security.keystore.KeyProperties
import okhttp3.Request
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONObject
import org.json.JSONArray
import java.security.KeyStore
import javax.crypto.Cipher
import javax.crypto.KeyGenerator
import javax.crypto.SecretKey
import javax.crypto.spec.GCMParameterSpec
import java.util.Base64
import java.util.concurrent.TimeUnit

/** User-configured developer-only transport; no automatic reporting, no general device logs. */
class DeveloperReports(context:Context){
    private val prefs=context.getSharedPreferences("kinetiq_developer_reports",Context.MODE_PRIVATE)
    private val alias="kinetiq_report_upload_v1"
    private val client=Network.client.newBuilder().followRedirects(false).followSslRedirects(false).callTimeout(20,TimeUnit.SECONDS).build()
    val endpoint:String get()=prefs.getString("endpoint","").orEmpty()
    val lastId:String get()=prefs.getString("lastId","").orEmpty()
    fun configured()=DeveloperReportPolicy.endpoint(endpoint)!=null&&prefs.contains("token")
    private fun key():SecretKey {
        val ks=KeyStore.getInstance("AndroidKeyStore").apply{load(null)}
        (ks.getKey(alias,null) as? SecretKey)?.let{return it}
        return KeyGenerator.getInstance(KeyProperties.KEY_ALGORITHM_AES,"AndroidKeyStore").apply{init(KeyGenParameterSpec.Builder(alias,KeyProperties.PURPOSE_ENCRYPT or KeyProperties.PURPOSE_DECRYPT).setBlockModes(KeyProperties.BLOCK_MODE_GCM).setEncryptionPaddings(KeyProperties.ENCRYPTION_PADDING_NONE).setKeySize(256).build())}.generateKey()
    }
    fun configure(raw:String,token:String){val endpoint=DeveloperReportPolicy.endpoint(raw)?:error("Invalid endpoint");require(DeveloperReportPolicy.validToken(token));val cipher=Cipher.getInstance("AES/GCM/NoPadding");cipher.init(Cipher.ENCRYPT_MODE,key());val encrypted=cipher.doFinal(token.toByteArray(Charsets.UTF_8));check(prefs.edit().putString("endpoint",endpoint).putString("token",Base64.getEncoder().encodeToString(encrypted)).putString("iv",Base64.getEncoder().encodeToString(cipher.iv)).remove("lastId").commit())}
    fun clear(){prefs.edit().clear().apply()}
    private fun token():String {val cipher=Cipher.getInstance("AES/GCM/NoPadding");cipher.init(Cipher.DECRYPT_MODE,key(),GCMParameterSpec(128,Base64.getDecoder().decode(requireNotNull(prefs.getString("iv",null)))));return cipher.doFinal(Base64.getDecoder().decode(requireNotNull(prefs.getString("token",null)))).toString(Charsets.UTF_8)}
    fun preview(updates:UpdateCenter,known:Set<String>):String {
        val snapshot=SourceLab.snapshot().toMutableMap()
        updates.reportInstallerCode()?.let{code->val stages=snapshot["updater"].orEmpty().toMutableMap();stages["installerResult"]="Installer status $code";snapshot["updater"]=stages}
        val rows=DeveloperReportPolicy.rows(snapshot,known)
        val device=Build.MODEL.orEmpty().take(64).takeIf{it.matches(Regex("[A-Za-z0-9 ._()-]{1,64}"))}?:"Unknown"
        return JSONObject().put("schema",1).put("platform","FireOS").put("version",updates.version).put("build",updates.build).put("sdk",Build.VERSION.SDK_INT).put("model",device).put("signer",updates.signerPrefix.takeIf{it.matches(Regex("[0-9a-f]{16}"))}?:"unknown").put("rows",JSONArray().apply{rows.forEach{r->put(JSONObject().put("source",r.source).put("stage",r.stage).put("result",r.result))}}).toString(2)
    }
    @Synchronized fun upload(preview:String):String {
        val endpoint=DeveloperReportPolicy.endpoint(endpoint)?:error("Not configured")
        val credential=token();require(DeveloperReportPolicy.validToken(credential));require(preview.toByteArray().size<=24576)
        val request=Request.Builder().url("$endpoint/v1/reports").header("Authorization","Bearer $credential").post(preview.toRequestBody("application/json".toMediaType())).build()
        return client.newCall(request).execute().use{r->if(!r.isSuccessful)throw java.io.IOException("HTTP ${r.code}");val b=requireNotNull(r.body);val stream=b.byteStream();val buf=ByteArray(1025);var n=0;while(n<buf.size){val k=stream.read(buf,n,buf.size-n);if(k<0)break;n+=k};require(n<=1024);val id=JSONObject(String(buf,0,n,Charsets.UTF_8)).getString("id");require(id.matches(Regex("[a-f0-9]{32}")));prefs.edit().putString("lastId",id).apply();id}
    }
}
