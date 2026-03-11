package com.example.wallpaperdemocompose.presentation.home

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.rememberNavController
import com.example.wallpaperdemocompose.presentation.home.components.HomeTopBar
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.wallpaperdemocompose.data.model.WallpaperUi
import com.example.wallpaperdemocompose.presentation.home.components.WallpaperGrid
import com.example.wallpaperdemocompose.presentation.home.pageritem.PopularWallpaperPage

import kotlinx.coroutines.launch

@Composable
fun HomeScreen(
    navController: NavHostController,
    uiState: HomeUiState,
    onEvent: (HomeIntent, WallpaperUi?) -> Unit
) {

    // State to show BottomSheet
    var selectedItem by remember { mutableStateOf<WallpaperUi?>(null) }
    var showDetail by remember { mutableStateOf(false) }
    val tabs = listOf("Popular", "Nature", "Animals", "Cars", "Abstract")

    val pagerState = rememberPagerState(pageCount = { tabs.size })
    val coroutineScope = rememberCoroutineScope()

    Column(modifier = Modifier.fillMaxSize()) {

        HomeTopBar()

        ScrollableTabRow(
            selectedTabIndex = pagerState.currentPage
        ) {

            tabs.forEachIndexed { index, title ->

                Tab(
                    selected = pagerState.currentPage == index,
                    onClick = {
                        coroutineScope.launch {
                            pagerState.animateScrollToPage(index)
                        }
                    },
                    text = {
                        Text(title)
                    }
                )
            }
        }

        HorizontalPager(
            state = pagerState,
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 5.dp)
        ) { page ->

            when (page) {
                0, 1, 3, 4 -> WallpaperGrid(
                    wallpapers = uiState.wallpapers,

                    onLoadMore = {
                        onEvent(HomeIntent.LoadMore, null)
                    },

                    onItemClick = { item ->
                        selectedItem = item
                        showDetail = true
                    }
                )

            }
        }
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

/*@Composable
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
}*/

@Preview(showBackground = true)
@Composable
fun WallpaperItemPreview() {
    HomeScreen(rememberNavController(), HomeUiState(), { _, _ -> })
}
