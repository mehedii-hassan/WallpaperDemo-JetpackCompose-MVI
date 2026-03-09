package com.example.wallpaperdemocompose.presentation.home

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.wallpaperdemocompose.navigation.Screen
import com.example.wallpaperdemocompose.presentation.home.components.HomeTopBar
import com.example.wallpaperdemocompose.presentation.home.components.WallpaperGrid
import com.example.wallpaperdemocompose.data.model.WallpaperUi

@Composable
fun HomeScreen(
    navController: NavHostController,
    uiState: HomeUiState,
    onEvent: (HomeIntent) -> Unit
) {

    Column(
        modifier = Modifier.fillMaxSize()
    ) {

        HomeTopBar()

        WallpaperGrid(
            wallpapers = uiState.wallpapers,

            onLoadMore = {
                onEvent(HomeIntent.LoadMore)
            },

            onItemClick = { item ->
                navController.currentBackStackEntry
                    ?.savedStateHandle
                    ?.set("wallpaper", item)

                navController.navigate(Screen.Details.route)
            }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun WallpaperItemPreview() {
    HomeScreen(rememberNavController(), HomeUiState(), {})
}
