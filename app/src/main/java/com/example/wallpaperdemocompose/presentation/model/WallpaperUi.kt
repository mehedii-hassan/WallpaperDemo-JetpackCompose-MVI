package com.example.wallpaperdemocompose.presentation.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class WallpaperUi(
    val id: String? = null,
    val imageUrl: String? = null,
    val photographer: String? = null
) : Parcelable