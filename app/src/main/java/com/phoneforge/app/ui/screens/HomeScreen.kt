package com.phoneforge.app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.phoneforge.app.ui.theme.ThemePreferences

@Composable
fun HomeScreen(preferences: ThemePreferences) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "PhoneForge",
            style = MaterialTheme.typography.headlineLarge
        )

        Text(
            text = "Кастомизация телефона без root в стиле Material You",
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Текущий профиль", style = MaterialTheme.typography.titleMedium)
                Text(
                    text = preferences.profile.displayName,
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        }

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Активная палитра", style = MaterialTheme.typography.titleMedium)
                Text(
                    text = preferences.palette.displayName,
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        }

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Режим работы", style = MaterialTheme.typography.titleMedium)
                Text(
                    text = "No-Root — используются только безопасные системные настройки",
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}
