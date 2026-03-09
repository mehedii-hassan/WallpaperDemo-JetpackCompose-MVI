package com.example.wallpaperdemocompose.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.ui.graphics.vector.ImageVector

sealed class BottomNavItem(val route: String, val label: String, val icon: ImageVector) {
    object Home : BottomNavItem(Screen.Home.route, "Home", Icons.Default.Home)
    object Favorites : BottomNavItem(Screen.Favorites.route, "Favorites", Icons.Default.Favorite)
    object Profile : BottomNavItem(Screen.Profile.route, "Profile", Icons.Default.Person)
}