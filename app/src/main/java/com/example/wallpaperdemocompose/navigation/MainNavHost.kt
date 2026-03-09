package com.example.wallpaperdemocompose.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost

@Composable
fun MainNavHost(
    navController: NavHostController,
    modifier: Modifier
) {
    NavHost(
        navController = navController,
        startDestination = NavGraphRoutes.HOME,
        route = NavGraphRoutes.ROOT
    ) {
        homeNavGraph(navController = navController)
        favoritesNavGraph(navController = navController)
        profileNavGraph(navController = navController)
    }
}