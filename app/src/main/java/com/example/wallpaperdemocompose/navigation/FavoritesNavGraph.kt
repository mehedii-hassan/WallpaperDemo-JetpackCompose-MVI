package com.example.wallpaperdemocompose.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.example.wallpaperdemocompose.presentation.favourite.FavoritesScreen

fun NavGraphBuilder.favoritesNavGraph(navController: NavHostController) {
    navigation(
        startDestination = Screen.Favorites.route,
        route = NavGraphRoutes.FAVORITES
    ) {
        composable(Screen.Favorites.route) {
            FavoritesScreen()
        }
    }
}