package com.pfn.automedia

import org.junit.Assert.*
import org.junit.Test

class DiagnosticLabelsTest {
    @Test fun backendIsExplicit() {
        assertEquals("Root (UID 0)", DiagnosticLabels.backend(0))
        assertEquals("ADB / shell (UID 2000)", DiagnosticLabels.backend(2000))
        assertEquals("Bilinmiyor", DiagnosticLabels.backend(null))
        assertEquals("Bilinmiyor", DiagnosticLabels.backend(-1))
    }
    @Test fun rootHeuristicDoesNotClaimPrivilege() {
        assertTrue(DiagnosticLabels.rootIndicator(true).contains("yetki doğrulanmadı"))
        assertTrue(DiagnosticLabels.rootIndicator(false).contains("kanıtlanmadı"))
    }
}
