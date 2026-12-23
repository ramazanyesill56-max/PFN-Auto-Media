package com.pfn.automedia

import android.net.Uri
import android.text.Html
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL

data class VideoResult(val id: String, val title: String, val channel: String)

object YouTubeSearch {
    fun search(query: String, key: String): List<VideoResult> {
        val url = Uri.parse("https://www.googleapis.com/youtube/v3/search").buildUpon()
            .appendQueryParameter("part", "snippet")
            .appendQueryParameter("type", "video")
            .appendQueryParameter("videoEmbeddable", "true")
            .appendQueryParameter("maxResults", "20")
            .appendQueryParameter("q", query)
            .appendQueryParameter("key", key)
            .build().toString()
        val conn = URL(url).openConnection() as HttpURLConnection
        conn.connectTimeout = 12000
        conn.readTimeout = 15000
        conn.instanceFollowRedirects = false
        try {
            val code = conn.responseCode
            if (code != 200) {
                val msg = when (code) {
                    400, 401 -> "API anahtarı geçersiz olabilir."
                    403 -> "API erişimi reddedildi. Anahtarı, YouTube Data API v3 erişimini ve kotayı kontrol et."
                    429 -> "API istek sınırına ulaşıldı."
                    else -> "YouTube API yanıtı: HTTP $code"
                }
                throw IllegalStateException(msg)
            }
            val data = conn.inputStream.bufferedReader(Charsets.UTF_8).use { it.readText() }
            val items = JSONObject(data).getJSONArray("items")
            return buildList {
                for (i in 0 until items.length()) {
                    val item = items.getJSONObject(i)
                    val id = item.optJSONObject("id")?.optString("videoId").orEmpty()
                    if (!VideoId.isValid(id)) continue
                    val snippet = item.getJSONObject("snippet")
                    fun decode(s: String) = Html.fromHtml(s, Html.FROM_HTML_MODE_LEGACY).toString()
                    add(VideoResult(id, decode(snippet.optString("title")), decode(snippet.optString("channelTitle"))))
                }
            }
        } finally { conn.disconnect() }
    }
}
