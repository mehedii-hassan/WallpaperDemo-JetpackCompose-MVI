package com.example.wallpaperdemocompose.data.model.dto

data class WallpaperDto(
    val id: Int,
    val photographer: String,
    val src: Src
)

data class Src(
    val portrait: String
)