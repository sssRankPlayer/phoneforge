package com.phoneforge.data

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = "phoneforge_settings")

class ThemeRepository(private val context: Context) {

    val defaultSettings = ThemeSettings()

    val settingsFlow: Flow<ThemeSettings> = context.dataStore.data.map { prefs ->
        ThemeSettings(
            useDarkTheme = prefs[USE_DARK] ?: false,
            useDynamicColor = prefs[USE_DYNAMIC] ?: true,
            accentColor = prefs[ACCENT] ?: 0xFF6750A4,
            profile = prefs[PROFILE] ?: "Material You",
            wallpaperUri = prefs[WALLPAPER]
        )
    }

    suspend fun save(settings: ThemeSettings) {
        context.dataStore.edit { prefs ->
            prefs[USE_DARK] = settings.useDarkTheme
            prefs[USE_DYNAMIC] = settings.useDynamicColor
            prefs[ACCENT] = settings.accentColor
            prefs[PROFILE] = settings.profile
            settings.wallpaperUri?.let { prefs[WALLPAPER] = it }
        }
    }

    private companion object {
        val USE_DARK = booleanPreferencesKey("use_dark")
        val USE_DYNAMIC = booleanPreferencesKey("use_dynamic")
        val ACCENT = longPreferencesKey("accent_color")
        val PROFILE = stringPreferencesKey("profile")
        val WALLPAPER = stringPreferencesKey("wallpaper_uri")
    }
}
