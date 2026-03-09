package com.example.wallpaperdemocompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.wallpaperdemocompose.navigation.MainBottomNavigation
import com.example.wallpaperdemocompose.navigation.MainNavHost
import com.example.wallpaperdemocompose.ui.theme.WallpaperDemoComposeTheme

class MainActivity : ComponentActivity() {
    private lateinit var navController: NavHostController
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            WallpaperDemoComposeTheme {

                navController = rememberNavController()
               // MainNavHost(navController)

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
    }
}
