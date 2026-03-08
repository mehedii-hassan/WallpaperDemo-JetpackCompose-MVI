package com.example.wallpaperdemocompose.presentation.details

sealed class DetailIntent {
    object DownloadClicked : DetailIntent()
    object ShareClicked : DetailIntent()
}