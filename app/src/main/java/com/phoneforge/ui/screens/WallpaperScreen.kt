package com.phoneforge.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.phoneforge.data.ThemeRepository

@Composable
fun WallpaperScreen(
    repository: ThemeRepository,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("Обои", style = MaterialTheme.typography.headlineSmall)
        Text("Выбери изображение из галереи и примени его как обои устройства.")

        Button(onClick = { /* Открытие системного выбора изображения будет добавлено далее */ }) {
            Text("Выбрать обои")
        }
    }
}
