package com.example.wallpaperdemocompose.presentation.home

import com.example.wallpaperdemocompose.presentation.details.DetailIntent

sealed class HomeIntent {

    data object LoadWallpapers : HomeIntent()

    data object LoadMore : HomeIntent()
    object DownloadClicked : HomeIntent()
    object ShareClicked : HomeIntent()

}