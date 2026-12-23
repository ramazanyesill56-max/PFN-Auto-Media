package com.pfn.automedia

import java.net.URI

object VideoId {
    private val valid = Regex("[A-Za-z0-9_-]{11}")
    fun isValid(id: String) = valid.matches(id)
    fun parse(input: String): String? {
        val s = input.trim()
        if (isValid(s)) return s
        val uri = try { URI(s) } catch (_: Exception) { return null }
        if (uri.scheme != "https" && uri.scheme != "http") return null
        val host = uri.host?.lowercase(java.util.Locale.ROOT) ?: return null
        val parts = uri.path.orEmpty().split('/').filter { it.isNotEmpty() }
        val id = when (host) {
            "youtu.be" -> parts.firstOrNull()
            "youtube.com", "www.youtube.com", "m.youtube.com" -> when (parts.firstOrNull()) {
                "watch" -> uri.rawQuery.orEmpty().split('&').firstOrNull { it.startsWith("v=") }?.substring(2)
                "shorts", "live", "embed" -> parts.getOrNull(1)
                else -> null
            }
            else -> null
        }
        return id?.takeIf(::isValid)
    }
}
