package com.phoneforge.util

import com.phoneforge.data.ThemeSettings
import kotlinx.serialization.Serializable

@Serializable
data class ExportedTheme(
    val useDarkTheme: Boolean,
    val useDynamicColor: Boolean,
    val accentColor: Long,
    val profile: String
)

object ThemeExporter {
    fun toExportedTheme(settings: ThemeSettings): ExportedTheme {
        return ExportedTheme(
            useDarkTheme = settings.useDarkTheme,
            useDynamicColor = settings.useDynamicColor,
            accentColor = settings.accentColor,
            profile = settings.profile
        )
    }
}
