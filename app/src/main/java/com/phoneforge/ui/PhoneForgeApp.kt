package com.phoneforge.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.Wallpaper
import androidx.compose.material.icons.filled.Widgets
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.phoneforge.data.ThemeRepository
import com.phoneforge.ui.screens.HomeScreen
import com.phoneforge.ui.screens.ThemesScreen
import com.phoneforge.ui.screens.WallpaperScreen

@Composable
fun PhoneForgeApp(repository: ThemeRepository) {
    var selectedTab by rememberSaveable { mutableStateOf(0) }

    val tabs = listOf(
        "Главная" to Icons.Filled.Palette,
        "Темы" to Icons.Filled.Widgets,
        "Обои" to Icons.Filled.Wallpaper
    )

    Scaffold(
        bottomBar = {
            NavigationBar {
                tabs.forEachIndexed { index, (label, icon) ->
                    NavigationBarItem(
                        selected = selectedTab == index,
                        onClick = { selectedTab = index },
                        icon = { Icon(icon, contentDescription = label) },
                        label = { Text(label) }
                    )
                }
            }
        }
    ) { padding ->
        when (selectedTab) {
            0 -> HomeScreen(repository, Modifier.padding(padding))
            1 -> ThemesScreen(repository, Modifier.padding(padding))
            else -> WallpaperScreen(repository, Modifier.padding(padding))
        }
    }
}
