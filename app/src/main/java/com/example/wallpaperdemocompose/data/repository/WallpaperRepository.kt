package com.example.wallpaperdemocompose.data.repository

import com.example.wallpaperdemocompose.data.mapper.toUi
import com.example.wallpaperdemocompose.data.model.WallpaperUi
import com.example.wallpaperdemocompose.data.remote.WallpaperApi


class WallpaperRepository(
    private val api: WallpaperApi,
    private val apiKey: String
) {

    suspend fun getWallpapers(page: Int): List<WallpaperUi> {

        val response = api.getWallpapers(
            apiKey = apiKey,
            page = page,
            perPage = 20
        )

        return response.photos.map { it.toUi() }

    }
}