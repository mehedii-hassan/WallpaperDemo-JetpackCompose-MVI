package com.example.wallpaperdemocompose.presentation.home

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.wallpaperdemocompose.navigation.Screen
import com.example.wallpaperdemocompose.presentation.home.components.HomeTopBar
import com.example.wallpaperdemocompose.presentation.home.components.WallpaperGrid
import com.example.wallpaperdemocompose.presentation.home.components.WallpaperItem
import com.example.wallpaperdemocompose.presentation.model.WallpaperUi

@Composable
fun HomeScreen(
    navController: NavHostController
) {

    val wallpapers = listOf(
        WallpaperUi("1", "https://picsum.photos/500/800", "John"),
        WallpaperUi("2", "https://picsum.photos/500/801", "Alex"),
        WallpaperUi("3", "https://picsum.photos/500/802", "David"),
        WallpaperUi("4", "https://picsum.photos/500/803", "Sam"),
        WallpaperUi("5", "https://picsum.photos/500/804", "Rock"),

        WallpaperUi("1", "https://picsum.photos/500/800", "John"),
        WallpaperUi("2", "https://picsum.photos/500/801", "Alex"),
        WallpaperUi("3", "https://picsum.photos/500/802", "David"),
        WallpaperUi("4", "https://picsum.photos/500/803", "Sam"),
        WallpaperUi("5", "https://picsum.photos/500/804", "Rock"),

        WallpaperUi("1", "https://picsum.photos/500/800", "John"),
        WallpaperUi("2", "https://picsum.photos/500/801", "Alex"),
        WallpaperUi("3", "https://picsum.photos/500/802", "David"),
        WallpaperUi("4", "https://picsum.photos/500/803", "Sam"),
        WallpaperUi("5", "https://picsum.photos/500/804", "Rock"),


        )

    Column(
        modifier = Modifier.fillMaxSize()
    ) {

        HomeTopBar()
        WallpaperGrid(wallpapers, onItemClick = { item ->
            //navController.navigate(Screen.Details.route)
            navController.currentBackStackEntry
                ?.savedStateHandle
                ?.set("wallpaper", item)

            navController.navigate(Screen.Details.route)
        })

        /*        SearchBar()

                CategoryRow()

                WallpaperGrid(wallpapers)*/
    }
}

@Preview(showBackground = true)
@Composable
fun WallpaperItemPreview() {
    HomeScreen(rememberNavController())
}
