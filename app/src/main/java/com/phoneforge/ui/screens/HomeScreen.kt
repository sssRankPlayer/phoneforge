package com.phoneforge.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.phoneforge.data.ThemeRepository
import com.phoneforge.data.ThemeSettings
import kotlinx.coroutines.launch

@Composable
fun HomeScreen(
    repository: ThemeRepository,
    modifier: Modifier = Modifier
) {
    var darkTheme by rememberSaveable { mutableStateOf(false) }
    var dynamicColor by rememberSaveable { mutableStateOf(true) }
    val scope = rememberCoroutineScope()

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "PhoneForge",
            style = MaterialTheme.typography.headlineLarge
        )

        Text(
            text = "Кастомизируй телефон без root в стиле Material You",
            style = MaterialTheme.typography.bodyLarge
        )

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text("Тёмная тема")
                Switch(
                    checked = darkTheme,
                    onCheckedChange = {
                        darkTheme = it
                        scope.launch {
                            repository.save(ThemeSettings(useDarkTheme = it, useDynamicColor = dynamicColor))
                        }
                    }
                )

                Text("Динамические цвета Material You")
                Switch(
                    checked = dynamicColor,
                    onCheckedChange = {
                        dynamicColor = it
                        scope.launch {
                            repository.save(ThemeSettings(useDarkTheme = darkTheme, useDynamicColor = it))
                        }
                    }
                )
            }
        }
    }
}
