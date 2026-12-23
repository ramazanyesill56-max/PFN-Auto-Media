package com.pfn.automedia
import org.junit.Assert.*
import org.junit.Test
class VideoIdTest {
    private val id = "M7lc1UVf-VE"
    @Test fun validInputs() {
        listOf(id,"https://www.youtube.com/watch?v=$id&t=5","https://youtu.be/$id?si=abc","https://m.youtube.com/shorts/$id","https://www.youtube.com/live/$id","https://www.youtube.com/embed/$id").forEach { assertEquals(id,VideoId.parse(it)) }
    }
    @Test fun rejectsInvalidInputs() {
        listOf("", "music", "https://evil.example/watch?v=$id", "https://youtube.com.evil.example/watch?v=$id", "https://www.youtube.com/watch?v=bad", "javascript:$id", "https://youtu.be/abc<script>").forEach { assertNull(VideoId.parse(it)) }
    }
}
