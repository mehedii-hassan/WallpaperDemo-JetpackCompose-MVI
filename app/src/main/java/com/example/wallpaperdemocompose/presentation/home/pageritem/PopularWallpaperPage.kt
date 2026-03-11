package com.example.wallpaperdemocompose.presentation.home.pageritem

import androidx.compose.runtime.Composable
import com.example.wallpaperdemocompose.data.model.WallpaperUi
import com.example.wallpaperdemocompose.presentation.home.HomeIntent
import com.example.wallpaperdemocompose.presentation.home.HomeUiState
import com.example.wallpaperdemocompose.presentation.home.components.WallpaperGrid

@Composable
fun PopularWallpaperPage(
    uiState: HomeUiState,
    onEvent: (HomeIntent, WallpaperUi?) -> Unit
) {

    WallpaperGrid(
        wallpapers = uiState.wallpapers,
        onLoadMore = {
            onEvent(HomeIntent.LoadMore, null)
        },
        onItemClick = {
            // open bottomsheet
        }
    )
}