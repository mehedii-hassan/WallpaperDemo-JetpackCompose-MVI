package com.example.wallpaperdemocompose.presentation.home

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.wallpaperdemocompose.presentation.home.components.HomeTopBar
import com.example.wallpaperdemocompose.presentation.home.components.WallpaperGrid
import com.example.wallpaperdemocompose.data.model.WallpaperUi

@Composable
fun HomeScreen(
    navController: NavHostController,
    uiState: HomeUiState,
    onEvent: (HomeIntent, WallpaperUi?) -> Unit
) {
    // State to show BottomSheet
    var selectedItem by remember { mutableStateOf<WallpaperUi?>(null) }
    var showDetail by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier.fillMaxSize()
    ) {

        HomeTopBar()

        WallpaperGrid(
            wallpapers = uiState.wallpapers,

            onLoadMore = {
                onEvent(HomeIntent.LoadMore, null)
            },

            onItemClick = { item ->
                selectedItem = item
                showDetail = true
                /*navController.currentBackStackEntry
                    ?.savedStateHandle
                    ?.set("wallpaper", item)

                navController.navigate(Screen.Details.route)*/
            }
        )
    }


    // Show BottomSheet when an item is selected
    if (showDetail) {
        ImageViewBottomSheet(
            item = selectedItem,
            uiState = HomeUiState(),
            onEvent = { intent, item ->
                onEvent(intent, item)
            },
            onDismiss = {
                showDetail = false
                selectedItem = null
            })

    }
}

@Preview(showBackground = true)
@Composable
fun WallpaperItemPreview() {
    HomeScreen(rememberNavController(), HomeUiState(), { _, _ -> })
}
