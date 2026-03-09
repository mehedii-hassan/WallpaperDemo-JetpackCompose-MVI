package com.example.wallpaperdemocompose.presentation.home.components

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.wallpaperdemocompose.data.model.WallpaperUi

@Composable
fun WallpaperGrid(
    wallpapers: List<WallpaperUi>,
    onLoadMore: () -> Unit,
    onItemClick: (item: WallpaperUi) -> Unit
) {

    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(8.dp)
    ) {

        itemsIndexed(wallpapers) { index, wallpaper ->

            if (index >= wallpapers.size - 4) {
                onLoadMore()
            }

            WallpaperItem(
                item = wallpaper,
                onItemClick = onItemClick
            )
        }
    }
}


@Preview(showBackground = true)
@Composable
fun WallpaperGridPreview() {
    WallpaperGrid(listOf(WallpaperUi(), WallpaperUi(), WallpaperUi(), WallpaperUi(), WallpaperUi(), WallpaperUi()), {}, {})
}