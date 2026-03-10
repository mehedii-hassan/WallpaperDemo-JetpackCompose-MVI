package com.example.wallpaperdemocompose.presentation.main

import androidx.compose.runtime.*
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.example.wallpaperdemocompose.navigation.MainBottomNavigation
import com.example.wallpaperdemocompose.navigation.MainNavHost
import com.example.wallpaperdemocompose.presentation.splash.SplashScreen

@Composable
fun MainScreen() {


    val navController = rememberNavController()
    val scope = rememberCoroutineScope()

    var showSplash by remember { mutableStateOf(true) }

    if (showSplash) {
        SplashScreen() {
            showSplash = false
        }
    } else {
        Scaffold(
            bottomBar = { MainBottomNavigation(navController) }
        ) { innerPadding ->
            MainNavHost(
                navController = navController,
                modifier = Modifier.padding(innerPadding)
            )
        }
    }
}