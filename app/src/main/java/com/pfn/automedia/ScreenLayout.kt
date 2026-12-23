package com.pfn.automedia

/** Layout only: never used to infer seat, motion or video authorization. */
object ScreenLayout {
    fun useTwoColumns(widthDp: Int, heightDp: Int): Boolean =
        widthDp >= 720 && heightDp >= 320 && widthDp > heightDp
}
