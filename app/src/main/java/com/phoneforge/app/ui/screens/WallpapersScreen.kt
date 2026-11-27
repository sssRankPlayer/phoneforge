package com.phoneforge.app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import android.content.Intent
import android.provider.Settings

@Composable
fun WallpapersScreen() {
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("Обои", style = MaterialTheme.typography.headlineMedium)

        Text(
            text = "Выбери обои в системных настройках. Material You автоматически адаптирует цвета интерфейса под выбранное изображение на Android 12+.",
            style = MaterialTheme.typography.bodyLarge
        )

        Button(onClick = {
            context.startActivity(Intent(Settings.ACTION_DISPLAY_SETTINGS))
        }) {
            Text("Открыть настройки экрана")
        }
    }
}
