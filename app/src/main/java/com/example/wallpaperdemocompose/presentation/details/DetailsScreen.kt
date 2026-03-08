package com.example.wallpaperdemocompose.presentation.details

import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.rememberNavController
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import coil.compose.rememberAsyncImagePainter
import com.example.wallpaperdemocompose.data.model.WallpaperUi


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(
    item: WallpaperUi?,
    navController: NavHostController,
    uiState: DetailUiState,
    onEvent: (DetailIntent, item: WallpaperUi) -> Unit
) {

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = item?.photographer ?: "img", style = MaterialTheme.typography.titleMedium) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary
                )
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
        ) {

            // Wallpaper Image
            Image(
                painter = rememberAsyncImagePainter(item?.imageUrl),
                contentDescription = item?.photographer,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(400.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Buttons
            Row(
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier.padding(horizontal = 16.dp)
            ) {

                Button(onClick = { item?.let { onEvent(DetailIntent.DownloadClicked, it) } }) {
                    Text("Download")
                }


                Button(onClick = { item?.let { onEvent(DetailIntent.ShareClicked, it) } }) {
                    Text("Share")
                }
            }

            // Loading indicator
            if (uiState.isLoading) {
                Spacer(modifier = Modifier.height(16.dp))
                LinearProgressIndicator(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                )
            }

            uiState.errorMessage?.let { msg ->
                //  Text(text = message, color = Color.Red, modifier = Modifier.padding(16.dp))
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DetailScreenPreview() {

    DetailScreen(
        WallpaperUi(),
        navController = rememberNavController(),
        DetailUiState(),
        onEvent = { _, _ -> }
    )
}

