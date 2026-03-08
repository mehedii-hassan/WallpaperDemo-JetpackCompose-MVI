package com.example.wallpaperdemocompose.presentation.details

data class DetailUiState(
    val isLoading: Boolean = false,
    val isDownloaded: Boolean = false,
    val errorMessage: String? = null
)