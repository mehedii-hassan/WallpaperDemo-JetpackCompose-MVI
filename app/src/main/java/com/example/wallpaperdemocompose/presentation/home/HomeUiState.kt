package com.example.wallpaperdemocompose.presentation.home

import com.example.wallpaperdemocompose.data.model.WallpaperUi

data class HomeUiState(

    val wallpapers: List<WallpaperUi> = emptyList(),

    val isLoading: Boolean = false,

    val isLoadingMore: Boolean = false,

    val error: String? = null,
    val isDownloaded: Boolean = false,
    val errorMessage: String? = null
   // val page: Int = 1


)