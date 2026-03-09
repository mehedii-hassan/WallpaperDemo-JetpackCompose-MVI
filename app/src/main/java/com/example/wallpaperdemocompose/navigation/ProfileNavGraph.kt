package com.example.wallpaperdemocompose.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.example.wallpaperdemocompose.presentation.profile.ProfileScreen

fun NavGraphBuilder.profileNavGraph(navController: NavHostController) {
    navigation(
        startDestination = Screen.Profile.route,
        route = NavGraphRoutes.PROFILE
    ) {
        composable(Screen.Profile.route) {
            ProfileScreen()
        }
    }
}