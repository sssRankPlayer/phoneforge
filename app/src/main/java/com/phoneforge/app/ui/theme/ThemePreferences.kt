package com.phoneforge.app.ui.theme

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = "phoneforge_settings")

data class ThemePreferences(
    val profile: ThemeProfile = ThemeProfile.MINIMAL,
    val palette: ColorPalette = ColorPalette.MATERIAL_YOU,
    val darkTheme: Boolean = false,
    val dynamicColors: Boolean = true,
    val cornerRadius: Float = 16f
)

enum class ThemeProfile(val displayName: String) {
    MINIMAL("Минимализм"),
    PASTEL("Пастель"),
    NEON("Неон"),
    GAMING("Тёмный гейминг")
}

enum class ColorPalette(val displayName: String, val primary: Long, val secondary: Long, val tertiary: Long) {
    MATERIAL_YOU("Material You", 0xFF6750A4, 0xFF625B71, 0xFF7D5260),
    OCEAN("Океан", 0xFF006A6A, 0xFF4A6363, 0xFF00696C),
    SUNSET("Закат", 0xFF8F4C38, 0xFF765848, 0xFF815512),
    FOREST("Лес", 0xFF2E6B34, 0xFF516341, 0xFF396960),
    CYBER("Кибер", 0xFF6C56F7, 0xFF625B71, 0xFF7D5260)
}

object ThemePreferences {

    private val profileKey = stringPreferencesKey("profile")
    private val paletteKey = stringPreferencesKey("palette")
    private val darkKey = booleanPreferencesKey("dark_theme")
    private val dynamicKey = booleanPreferencesKey("dynamic_colors")
    private val cornerKey = floatPreferencesKey("corner_radius")

    fun load(context: Context): Flow<ThemePreferences> {
        return context.dataStore.data.map { prefs ->
            ThemePreferences(
                profile = prefs[profileKey]?.let { stored ->
                    ThemeProfile.entries.firstOrNull { it.name == stored }
                } ?: ThemeProfile.MINIMAL,
                palette = prefs[paletteKey]?.let { stored ->
                    ColorPalette.entries.firstOrNull { it.name == stored }
                } ?: ColorPalette.MATERIAL_YOU,
                darkTheme = prefs[darkKey] ?: false,
                dynamicColors = prefs[dynamicKey] ?: true,
                cornerRadius = prefs[cornerKey] ?: 16f
            )
        }
    }

    suspend fun save(context: Context, preferences: ThemePreferences) {
        context.dataStore.edit { prefs ->
            prefs[profileKey] = preferences.profile.name
            prefs[paletteKey] = preferences.palette.name
            prefs[darkKey] = preferences.darkTheme
            prefs[dynamicKey] = preferences.dynamicColors
            prefs[cornerKey] = preferences.cornerRadius
        }
    }
}
