package com.example.wallpaperdemocompose.network

import com.example.wallpaperdemocompose.data.remote.WallpaperApi
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitInstance {

    val api: WallpaperApi by lazy {

        Retrofit.Builder()
            .baseUrl("https://api.pexels.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(WallpaperApi::class.java)

    }

}