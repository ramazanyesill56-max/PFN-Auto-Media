package com.pfn.automedia

import java.io.File

internal object RootDiagnostics {
    // Read-only heuristic. Never executes su or requests root privileges.
    fun hasSuIndicator(): Boolean {
        val paths = (System.getenv("PATH").orEmpty().split(':').filter { it.isNotBlank() } +
            listOf("/system/bin", "/system/xbin", "/sbin", "/su/bin")).distinct()
        return paths.any { directory ->
            try { File(directory, "su").isFile } catch (_: SecurityException) { false }
        }
    }
}
