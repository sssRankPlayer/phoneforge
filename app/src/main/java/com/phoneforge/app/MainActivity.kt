package com.phoneforge.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.lifecycleScope
import com.phoneforge.app.ui.PhoneForgeApp
import com.phoneforge.app.ui.theme.PhoneForgeTheme
import com.phoneforge.app.ui.theme.ThemePreferences
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {

    private var themePreferences by mutableStateOf(ThemePreferences())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        lifecycleScope.launch {
            ThemePreferences.load(this@MainActivity).collect { prefs ->
                themePreferences = prefs
            }
        }

        setContent {
            PhoneForgeTheme(preferences = themePreferences) {
                PhoneForgeApp(
                    preferences = themePreferences,
                    onPreferencesChange = { updated ->
                        lifecycleScope.launch {
                            ThemePreferences.save(this@MainActivity, updated)
                        }
                    }
                )
            }
        }
    }
}
