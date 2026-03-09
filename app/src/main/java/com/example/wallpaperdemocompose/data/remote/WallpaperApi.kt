package com.example.wallpaperdemocompose.data.remote


import com.example.wallpaperdemocompose.data.model.response.WallpaperResponse
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.Query

interface WallpaperApi {

    @GET("v1/curated")
    suspend fun getWallpapers(
        @Header("Authorization") apiKey: String,
        @Query("page") page: Int,
        @Query("per_page") perPage: Int
    ): WallpaperResponse
}