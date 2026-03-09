package com.example.wallpaperdemocompose.navigation

sealed class Screen(val route: String) {
    object Home : Screen("home_screen")
    object Details : Screen("details_screen")
    object Login : Screen("login_screen")
    object SignUp : Screen("signup_screen")
    object Favorites : Screen("favorites_screen")
    object Profile : Screen("profile_screen")
}