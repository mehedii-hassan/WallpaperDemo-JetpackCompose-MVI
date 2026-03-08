package com.example.wallpaperdemocompose.navigation

import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.example.wallpaperdemocompose.presentation.details.DetailScreen
import com.example.wallpaperdemocompose.presentation.home.HomeScreen
import com.example.wallpaperdemocompose.data.model.WallpaperUi
import com.example.wallpaperdemocompose.presentation.details.DetailViewModel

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

        composable(route = Screen.Details.route) {

            val viewModel: DetailViewModel = viewModel()

            val uiState by viewModel.uiState.collectAsState()
            val item = navController.previousBackStackEntry
                ?.savedStateHandle
                ?.get<WallpaperUi>("wallpaper")

            DetailScreen(
                item = item,
                navController = navController,
                uiState = uiState,
                onEvent = { event, item ->
                    viewModel.onIntent(event, item)
                }
            )
        }

    }
}



