package com.phoneforge.app.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private fun lightScheme(palette: ColorPalette) = lightColorScheme(
    primary = Color(palette.primary),
    secondary = Color(palette.secondary),
    tertiary = Color(palette.tertiary)
)

private fun darkScheme(palette: ColorPalette) = darkColorScheme(
    primary = Color(palette.primary),
    secondary = Color(palette.secondary),
    tertiary = Color(palette.tertiary)
)

@Composable
fun PhoneForgeTheme(
    preferences: ThemePreferences,
    content: @Composable () -> Unit
) {
    val darkTheme = preferences.darkTheme || isSystemInDarkTheme()
    val context = LocalContext.current

    val colorScheme = when {
        preferences.dynamicColors && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            if (darkTheme) dynamicDarkColorScheme(context)
            else dynamicLightColorScheme(context)
        }
        darkTheme -> darkScheme(preferences.palette)
        else -> lightScheme(preferences.palette)
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = MaterialTheme.typography,
        content = content
    )
}
