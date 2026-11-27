package com.phoneforge.data

data class ThemeSettings(
    val useDarkTheme: Boolean = false,
    val useDynamicColor: Boolean = true,
    val accentColor: Long = 0xFF6750A4,
    val profile: String = "Material You",
    val wallpaperUri: String? = null
)
