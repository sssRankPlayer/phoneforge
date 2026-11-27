package com.phoneforge

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.phoneforge.ui.PhoneForgeApp
import com.phoneforge.ui.theme.PhoneForgeTheme
import com.phoneforge.data.ThemeRepository

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val repository = ThemeRepository(applicationContext)

        setContent {
            val settings by repository.settingsFlow.collectAsStateWithLifecycle(
                initialValue = repository.defaultSettings
            )

            PhoneForgeTheme(
                darkTheme = settings.useDarkTheme,
                dynamicColor = settings.useDynamicColor
            ) {
                PhoneForgeApp(repository = repository)
            }
        }
    }
}
