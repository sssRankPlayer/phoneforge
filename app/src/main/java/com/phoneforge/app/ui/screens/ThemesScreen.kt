package com.phoneforge.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Slider
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.phoneforge.app.ui.theme.ColorPalette
import com.phoneforge.app.ui.theme.ThemeIO
import com.phoneforge.app.ui.theme.ThemePreferences
import com.phoneforge.app.ui.theme.ThemeProfile

private data class PresetTheme(
    val name: String,
    val profile: ThemeProfile,
    val palette: ColorPalette,
    val darkTheme: Boolean,
    val cornerRadius: Float
)

private val presetThemes = listOf(
    PresetTheme("Чистый свет", ThemeProfile.MINIMAL, ColorPalette.MATERIAL_YOU, false, 24f),
    PresetTheme("Мягкая пастель", ThemeProfile.PASTEL, ColorPalette.SUNSET, false, 28f),
    PresetTheme("Ночной неон", ThemeProfile.NEON, ColorPalette.CYBER, true, 20f),
    PresetTheme("Лесной вечер", ThemeProfile.MINIMAL, ColorPalette.FOREST, true, 16f),
    PresetTheme("Геймерский тёмный", ThemeProfile.GAMING, ColorPalette.CYBER, true, 8f),
    PresetTheme("Океанский минимализм", ThemeProfile.MINIMAL, ColorPalette.OCEAN, false, 32f)
)

@Composable
fun ThemesScreen(
    preferences: ThemePreferences,
    onPreferencesChange: (ThemePreferences) -> Unit
) {
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("Оформление", style = MaterialTheme.typography.headlineMedium)

        Text("Готовые темы", style = MaterialTheme.typography.titleMedium)

        presetThemes.forEach { preset ->
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(preset.name, style = MaterialTheme.typography.titleMedium)
                    Text(
                        text = "${preset.palette.displayName} • ${if (preset.darkTheme) "Тёмная" else "Светлая"}",
                        style = MaterialTheme.typography.bodyMedium
                    )

                    Button(onClick = {
                        onPreferencesChange(
                            ThemePreferences(
                                profile = preset.profile,
                                palette = preset.palette,
                                darkTheme = preset.darkTheme,
                                dynamicColors = false,
                                cornerRadius = preset.cornerRadius
                            )
                        )
                    }) {
                        Text("Применить")
                    }
                }
            }
        }

        Text("Свои настройки", style = MaterialTheme.typography.titleMedium)

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            ThemeProfile.entries.forEach { profile ->
                FilterChip(
                    selected = preferences.profile == profile,
                    onClick = {
                        onPreferencesChange(preferences.copy(profile = profile))
                    },
                    label = { Text(profile.displayName) }
                )
            }
        }

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            ColorPalette.entries.forEach { palette ->
                FilterChip(
                    selected = preferences.palette == palette,
                    onClick = {
                        onPreferencesChange(preferences.copy(palette = palette))
                    },
                    label = { Text(palette.displayName) }
                )
            }
        }

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Предпросмотр темы", style = MaterialTheme.typography.titleMedium)

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(96.dp)
                        .clip(RoundedCornerShape(preferences.cornerRadius.dp))
                        .background(MaterialTheme.colorScheme.primary),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = preferences.palette.displayName,
                        color = MaterialTheme.colorScheme.onPrimary
                    )
                }
            }
        }

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Тёмная тема")
                Switch(
                    checked = preferences.darkTheme,
                    onCheckedChange = { dark ->
                        onPreferencesChange(preferences.copy(darkTheme = dark))
                    }
                )
            }
        }

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Динамические цвета Material You")
                Switch(
                    checked = preferences.dynamicColors,
                    onCheckedChange = { enabled ->
                        onPreferencesChange(preferences.copy(dynamicColors = enabled))
                    }
                )
            }
        }

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Скругление интерфейса: ${preferences.cornerRadius.toInt()} dp")
                Slider(
                    value = preferences.cornerRadius,
                    onValueChange = { value ->
                        onPreferencesChange(preferences.copy(cornerRadius = value))
                    },
                    valueRange = 0f..32f
                )
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Button(onClick = { ThemeIO.exportTheme(context, preferences) }) {
                Text("Экспорт")
            }

            OutlinedButton(onClick = { ThemeIO.importTheme(context, onPreferencesChange) }) {
                Text("Импорт")
            }
        }
    }
}
