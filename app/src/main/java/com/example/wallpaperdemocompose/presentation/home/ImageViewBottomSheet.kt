package com.example.wallpaperdemocompose.presentation.home

import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.rememberAsyncImagePainter
import com.example.wallpaperdemocompose.data.model.WallpaperUi

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ImageViewBottomSheet(
    item: WallpaperUi? = null,
    uiState: HomeUiState,
    onEvent: (HomeIntent, item: WallpaperUi) -> Unit,
    onDismiss: () -> Unit
) {
    val scope = rememberCoroutineScope()
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    ModalBottomSheet(
        onDismissRequest = { onDismiss() },
        sheetState = sheetState,
        dragHandle = { /* optional drag handle */ }
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            // Top row with photographer name + close button
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = item?.photographer ?: "Unknown",
                    style = MaterialTheme.typography.titleMedium
                )
                IconButton(onClick = { onDismiss() }) {
                    Icon(Icons.Default.Close, contentDescription = "Close")
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Wallpaper Image
            Image(
                painter = rememberAsyncImagePainter(item?.imageUrl),
                contentDescription = item?.photographer,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(500.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Buttons row
            Row(
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Button(onClick = {
                    Log.d("TAG", "download btn clicked")

                    item?.let { onEvent(HomeIntent.DownloadClicked, it) }
                }) {
                    Text("Download")
                }
                Button(onClick = {
                    Log.d("TAG", "share btn clicked")

                    item?.let { onEvent(HomeIntent.ShareClicked, it) }
                }) {
                    Text("Share")
                }
            }

            // Loading indicator
            if (uiState.isLoading) {
                Spacer(modifier = Modifier.height(16.dp))
                LinearProgressIndicator(modifier = Modifier.fillMaxWidth())
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DetailBottomSheetPreview(
) {
    ImageViewBottomSheet(uiState = HomeUiState(), onEvent = { _, _ -> }, onDismiss = {})

}