package com.example.wallpaperdemocompose.data.model.response

import com.example.wallpaperdemocompose.data.model.dto.WallpaperDto

data class WallpaperResponse(
    val page: Int,
    val photos: List<WallpaperDto>
)