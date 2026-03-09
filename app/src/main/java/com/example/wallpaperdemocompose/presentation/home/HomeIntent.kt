package com.example.wallpaperdemocompose.presentation.home

sealed class HomeIntent {

    data object LoadWallpapers : HomeIntent()

    data object LoadMore : HomeIntent()

}