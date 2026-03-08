package com.example.wallpaperdemocompose.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.example.wallpaperdemocompose.presentation.home.DetailScreen
import com.example.wallpaperdemocompose.presentation.home.HomeScreen
import com.example.wallpaperdemocompose.presentation.model.WallpaperUi

fun NavGraphBuilder.homeNavGraph(
    navController: NavHostController
) {
    navigation(
        startDestination = Screen.Home.route,
        route = NavGraph.HOME
    ) {
        composable(
            route = Screen.Home.route
        ) {
            HomeScreen(navController)
        }

        composable(
            route = Screen.Details.route
        ) {
            val item =
                navController.previousBackStackEntry
                    ?.savedStateHandle
                    ?.get<WallpaperUi>("wallpaper")
            DetailScreen(item,navController)
        }


    }
}