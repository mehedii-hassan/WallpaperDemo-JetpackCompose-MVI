package com.example.wallpaperdemocompose.data.mapper

import com.example.wallpaperdemocompose.data.model.WallpaperUi
import com.example.wallpaperdemocompose.data.model.dto.WallpaperDto

fun WallpaperDto.toUi(): WallpaperUi {

    return WallpaperUi(
        id = id.toString(),
        imageUrl = src.portrait,
        photographer = photographer
    )

}