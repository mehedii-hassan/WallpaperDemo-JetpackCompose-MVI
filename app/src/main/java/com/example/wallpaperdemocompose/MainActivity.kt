package com.example.wallpaperdemocompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.wallpaperdemocompose.navigation.MainNavHost
import com.example.wallpaperdemocompose.ui.theme.WallpaperDemoComposeTheme

class MainActivity : ComponentActivity() {
    private lateinit var navController: NavHostController
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            WallpaperDemoComposeTheme {
                // Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                navController = rememberNavController()
                MainNavHost(navController)
                //  }
            }
        }
    }
}
