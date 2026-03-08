package com.example.wallpaperdemocompose.presentation.home.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.rememberNavController
import coil.compose.AsyncImage
import com.example.wallpaperdemocompose.navigation.Screen
import com.example.wallpaperdemocompose.presentation.model.WallpaperUi

@Composable
fun WallpaperItem(
    item: WallpaperUi,
    onItemClick: (item: WallpaperUi) -> Unit,

    ) {
    Card(
        modifier = Modifier
            .padding(8.dp)
            .fillMaxWidth()
            .clickable {
                onItemClick(item)
            },
        shape = RoundedCornerShape(12.dp)
    ) {

        AsyncImage(
            model = item.imageUrl,
            contentDescription = null,
            modifier = Modifier
                .height(220.dp)
                .fillMaxWidth(),
            contentScale = ContentScale.Crop
        )
    }

}

@Preview(showBackground = true)
@Composable
fun WallpaperItemPreview() {
    WallpaperItem(WallpaperUi(), {})
}