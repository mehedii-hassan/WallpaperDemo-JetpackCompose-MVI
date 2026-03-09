package com.example.wallpaperdemocompose.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost

@Composable
fun MainNavHost(
    navController: NavHostController
) {
    NavHost(
        navController = navController,
        startDestination = NavGraphRoutes.HOME,
        route = NavGraphRoutes.ROOT
    ) {
        homeNavGraph(navController = navController)
        //homeNavGraph(navController = navController)
    }
}