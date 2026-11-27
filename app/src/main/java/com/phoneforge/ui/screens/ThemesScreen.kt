package com.phoneforge.ui.screens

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
import com.phoneforge.data.ThemeRepository

private val profiles = listOf(
    "Material You",
    "Минимализм",
    "Пастель",
    "Неон",
    "Тёмный гейминг"
)

@Composable
fun ThemesScreen(
    repository: ThemeRepository,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Text("Профили оформления", style = MaterialTheme.typography.headlineSmall)

        profiles.forEach { profile ->
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Text(profile, style = MaterialTheme.typography.titleMedium)
                    Text(
                        "Нажми, чтобы применить профиль",
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }
        }
    }
}
