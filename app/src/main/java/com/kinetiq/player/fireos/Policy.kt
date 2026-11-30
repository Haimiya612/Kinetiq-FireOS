package com.kinetiq.player.fireos

import java.net.URI
import java.time.ZonedDateTime
import java.time.format.DateTimeFormatter
import java.util.Locale

object Policy {
    fun https(raw: String): String? = runCatching {
        val u = URI(raw.trim())
        require(u.scheme.equals("https", true) && !u.host.isNullOrBlank() && u.userInfo == null && u.fragment == null && raw.length <= 8192)
        u.toASCIIString()
    }.getOrNull()
    fun host(raw: String): String? = https(raw)?.let { URI(it).host.lowercase(Locale.ROOT).trimEnd('.') }
    fun key(source: String, title: String, episode: String): String = listOf(source, title, episode).joinToString("") { "${it.length}:$it" }
}

/** TITAN reactive host policy. No global delay. Access denied is not a retry signal. */
class RateGate(private val now: () -> Long = System::currentTimeMillis) {
    private val blocks = mutableMapOf<String, Long>()
    @Synchronized fun remaining(url: String): Long = ((blocks[Policy.host(url)] ?: 0L) - now()).coerceAtLeast(0L)
    @Synchronized fun observe(url: String, code: Int, retryAfter: String?) {
        val host = Policy.host(url) ?: return
        val at = now()
        val explicit = retryAfter?.trim()?.let { s ->
            s.toLongOrNull()?.takeIf { it >= 0 }?.let { at + it.coerceAtMost(315360000L)*1000 } ?: runCatching {
                ZonedDateTime.parse(s, DateTimeFormatter.RFC_1123_DATE_TIME).toInstant().toEpochMilli().coerceAtLeast(at)
            }.getOrNull()
        }
        if (code != 429 && !(code == 503 && explicit != null)) return
        blocks[host] = maxOf(blocks[host] ?: 0L, explicit ?: (at + 120000L))
    }
}
