package com.phoneforge.app.ui.theme

import android.content.Context
import java.io.File
import kotlinx.serialization.Serializable
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

@Serializable
data class ExportedTheme(
    val profile: String,
    val darkTheme: Boolean,
    val dynamicColors: Boolean,
    val cornerRadius: Float
)

object ThemeIO {

    private val json = Json { prettyPrint = true }

    fun exportTheme(context: Context, preferences: ThemePreferences) {
        val theme = ExportedTheme(
            profile = preferences.profile.name,
            darkTheme = preferences.darkTheme,
            dynamicColors = preferences.dynamicColors,
            cornerRadius = preferences.cornerRadius
        )

        val directory = context.getExternalFilesDir(null) ?: context.filesDir
        val file = File(directory, "phoneforge-theme.json")
        file.writeText(json.encodeToString(theme))
    }

    fun importTheme(
        context: Context,
        onImported: (ThemePreferences) -> Unit
    ) {
        val directory = context.getExternalFilesDir(null) ?: context.filesDir
        val file = File(directory, "phoneforge-theme.json")

        if (!file.exists()) return

        runCatching {
            val theme = json.decodeFromString<ExportedTheme>(file.readText())
            val profile = ThemeProfile.entries.firstOrNull { it.name == theme.profile }

            onImported(
                ThemePreferences(
                    profile = profile ?: ThemeProfile.MINIMAL,
                    darkTheme = theme.darkTheme,
                    dynamicColors = theme.dynamicColors,
                    cornerRadius = theme.cornerRadius
                )
            )
        }
    }
}
