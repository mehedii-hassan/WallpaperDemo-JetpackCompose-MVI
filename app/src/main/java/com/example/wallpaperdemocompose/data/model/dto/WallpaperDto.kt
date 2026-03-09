package com.example.wallpaperdemocompose.data.model.dto

data class WallpaperDto(
    val id: Int,
    val photographer: String,
    val src: SrcDto
)

data class SrcDto(
    val portrait: String
)