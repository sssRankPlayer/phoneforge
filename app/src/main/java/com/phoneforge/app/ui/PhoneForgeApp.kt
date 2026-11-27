package com.phoneforge.app.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.Wallpaper
import androidx.compose.material.icons.filled.Widgets
import androidx.compose.material.icons.outlined.Apps
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.phoneforge.app.ui.screens.HomeScreen
import com.phoneforge.app.ui.screens.IconPacksScreen
import com.phoneforge.app.ui.screens.ThemesScreen
import com.phoneforge.app.ui.screens.WallpapersScreen
import com.phoneforge.app.ui.screens.WidgetsScreen
import com.phoneforge.app.ui.theme.ThemePreferences

@Composable
fun PhoneForgeApp(
    preferences: ThemePreferences,
    onPreferencesChange: (ThemePreferences) -> Unit
) {
    val navController = rememberNavController()
    var selectedTab by remember { mutableStateOf("home") }

    Scaffold(
        bottomBar = {
            NavigationBar {
                BottomDestination.entries.forEach { destination ->
                    NavigationBarItem(
                        selected = selectedTab == destination.route,
                        onClick = {
                            selectedTab = destination.route
                            navController.navigate(destination.route) {
                                popUpTo("home")
                                launchSingleTop = true
                            }
                        },
                        icon = { Icon(destination.icon, contentDescription = destination.label) },
                        label = { Text(destination.label) }
                    )
                }
            }
        }
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = "home",
            modifier = Modifier.padding(padding)
        ) {
            composable("home") {
                HomeScreen(preferences = preferences)
            }
            composable("themes") {
                ThemesScreen(
                    preferences = preferences,
                    onPreferencesChange = onPreferencesChange
                )
            }
            composable("wallpapers") {
                WallpapersScreen(
                    onWallpaperColorsApplied = onPreferencesChange
                )
            }
            composable("icons") {
                IconPacksScreen()
            }
            composable("widgets") {
                WidgetsScreen()
            }
        }
    }
}

enum class BottomDestination(
    val route: String,
    val label: String,
    val icon: androidx.compose.ui.graphics.vector.ImageVector
) {
    Home("home", "Главная", Icons.Filled.Home),
    Themes("themes", "Темы", Icons.Filled.Palette),
    Wallpapers("wallpapers", "Обои", Icons.Filled.Wallpaper),
    Icons("icons", "Иконки", Icons.Outlined.Apps),
    Widgets("widgets", "Виджеты", Icons.Filled.Widgets)
}
