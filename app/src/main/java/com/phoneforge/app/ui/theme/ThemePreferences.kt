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

object ThemePreferences {

    private val profileKey = stringPreferencesKey("profile")
    private val darkKey = booleanPreferencesKey("dark_theme")
    private val dynamicKey = booleanPreferencesKey("dynamic_colors")
    private val cornerKey = floatPreferencesKey("corner_radius")

    fun load(context: Context): Flow<ThemePreferences> {
        return context.dataStore.data.map { prefs ->
            ThemePreferences(
                profile = prefs[profileKey]?.let { stored ->
                    ThemeProfile.entries.firstOrNull { it.name == stored }
                } ?: ThemeProfile.MINIMAL,
                darkTheme = prefs[darkKey] ?: false,
                dynamicColors = prefs[dynamicKey] ?: true,
                cornerRadius = prefs[cornerKey] ?: 16f
            )
        }
    }

    suspend fun save(context: Context, preferences: ThemePreferences) {
        context.dataStore.edit { prefs ->
            prefs[profileKey] = preferences.profile.name
            prefs[darkKey] = preferences.darkTheme
            prefs[dynamicKey] = preferences.dynamicColors
            prefs[cornerKey] = preferences.cornerRadius
        }
    }
}
