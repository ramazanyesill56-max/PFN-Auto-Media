package com.pfn.automedia

object DiagnosticLabels {
    fun backend(uid: Int?): String = when (uid) {
        0 -> "Root (UID 0)"
        2000 -> "ADB / shell (UID 2000)"
        else -> "Bilinmiyor"
    }
    fun rootIndicator(found: Boolean): String =
        if (found) "su dosyası belirtisi var; yetki doğrulanmadı"
        else "su belirtisi bulunamadı; root yokluğu kanıtlanmadı"
}
