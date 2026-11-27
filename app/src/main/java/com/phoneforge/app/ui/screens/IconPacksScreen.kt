package com.phoneforge.app.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

@Composable
fun IconPacksScreen() {
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("Иконки", style = MaterialTheme.typography.headlineMedium)

        Text(
            text = "PhoneForge открывает системный выбор иконок. Доступные наборы зависят от установленного лаунчера и Android-версии.",
            style = MaterialTheme.typography.bodyLarge
        )

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Системные значки", style = MaterialTheme.typography.titleMedium)
                Text("Адаптивные иконки, поддерживаемые твоим лаунчером")
            }
        }

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Material You", style = MaterialTheme.typography.titleMedium)
                Text("Иконки автоматически подстраиваются под цветовую тему")
            }
        }

        Button(onClick = {
            val intent = Intent(Intent.ACTION_VIEW)
            intent.data = Uri.parse("market://search?q=icon%20pack%20material%20you")
            runCatching { context.startActivity(intent) }
        }) {
            Text("Найти икон-паки")
        }
    }
}
