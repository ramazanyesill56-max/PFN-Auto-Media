package com.pfn.automedia

import org.junit.Assert.*
import org.junit.Test

class ScreenLayoutTest {
    @Test fun wideLandscape() {
        assertTrue(ScreenLayout.useTwoColumns(1024, 600))
        assertTrue(ScreenLayout.useTwoColumns(720, 320))
    }
    @Test fun compactAndPortrait() {
        assertFalse(ScreenLayout.useTwoColumns(719, 400))
        assertFalse(ScreenLayout.useTwoColumns(800, 1200))
        assertFalse(ScreenLayout.useTwoColumns(1024, 319))
        assertFalse(ScreenLayout.useTwoColumns(800, 800))
    }
}
