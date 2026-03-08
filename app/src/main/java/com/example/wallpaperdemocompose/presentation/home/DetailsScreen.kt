package com.example.wallpaperdemocompose.presentation.home

import android.net.Uri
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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import coil.compose.rememberAsyncImagePainter
import com.example.wallpaperdemocompose.presentation.model.WallpaperUi
import com.example.wallpaperdemocompose.util.downloadImageToCache
import com.example.wallpaperdemocompose.util.saveFileToGallery
import com.example.wallpaperdemocompose.util.shareFile
import kotlinx.coroutines.launch
import java.io.File


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(
    item: WallpaperUi?,
    navController: NavHostController
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var cachedFile by remember { mutableStateOf<File?>(null) }
    var isLoading by remember { mutableStateOf(false) }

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

                Button(onClick = {
                    scope.launch {
                        isLoading = true
                        try {
                            val file = cachedFile ?: downloadImageToCache(
                                context,
                                item?.imageUrl ?: "",
                                "wallpaper_${System.currentTimeMillis()}.jpg"
                            )
                            if (file != null) {
                                cachedFile = file
                                saveFileToGallery(context, file, "${10}_${System.currentTimeMillis()}.jpg")
                            }
                        } finally {
                            isLoading = false
                        }
                    }
                }) {
                    Text("Download")
                }


                Button(onClick = {
                    scope.launch {
                        isLoading = true
                        try {
                            val file = cachedFile ?: downloadImageToCache(
                                context,
                                item?.imageUrl ?: "",
                                "wallpaper_${System.currentTimeMillis()}.jpg"
                            )
                            if (file != null) {
                                cachedFile = file
                                // Here we call the share function
                                shareFile(context, file)
                            }
                        } finally {
                            isLoading = false
                        }
                    }
                }) {
                    Text("Share")
                }
            }

            // Loading indicator
            if (isLoading) {
                Spacer(modifier = Modifier.height(16.dp))
                LinearProgressIndicator(modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp))
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DetailScreenPreview() {

    DetailScreen(
        WallpaperUi(),
        navController = rememberNavController()
    )
}

