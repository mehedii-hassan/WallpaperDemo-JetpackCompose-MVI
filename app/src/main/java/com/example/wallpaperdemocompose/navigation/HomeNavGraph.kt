package com.example.wallpaperdemocompose.navigation

import android.app.Application
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.example.wallpaperdemocompose.presentation.details.DetailScreen
import com.example.wallpaperdemocompose.presentation.home.HomeScreen
import com.example.wallpaperdemocompose.data.model.WallpaperUi
import com.example.wallpaperdemocompose.data.repository.WallpaperRepository
import com.example.wallpaperdemocompose.network.RetrofitInstance
import com.example.wallpaperdemocompose.presentation.details.DetailViewModel
import com.example.wallpaperdemocompose.presentation.home.HomeViewModel
import com.example.wallpaperdemocompose.presentation.home.HomeViewModelFactory

fun NavGraphBuilder.homeNavGraph(
    navController: NavHostController
) {
    navigation(
        startDestination = Screen.Home.route,
        route = NavGraphRoutes.HOME
    ) {
        composable(
            route = Screen.Home.route
        ) {
            val repository = WallpaperRepository(RetrofitInstance.api, "wYuRr6zO9ZIoD66zdiwivt1FaWnUPj8q7aqUfTyP0hOWpgJKmldKdS9m")

            val viewModel: HomeViewModel = viewModel(
                factory = HomeViewModelFactory(repository, LocalContext.current.applicationContext as Application)
            )
            val uiState by viewModel.uiState.collectAsStateWithLifecycle()

            HomeScreen(navController, uiState, onEvent = { it, item ->
                viewModel.onIntent(it, item)
            })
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



