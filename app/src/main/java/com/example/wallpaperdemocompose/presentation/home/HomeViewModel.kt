package com.example.wallpaperdemocompose.presentation.home

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.application
import androidx.lifecycle.viewModelScope
import com.example.wallpaperdemocompose.data.model.WallpaperUi
import com.example.wallpaperdemocompose.data.repository.WallpaperRepository
import com.example.wallpaperdemocompose.util.downloadImageToCache
import com.example.wallpaperdemocompose.util.saveFileToGallery
import com.example.wallpaperdemocompose.util.shareFile
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import java.io.File

class HomeViewModel(
    private val repository: WallpaperRepository,
    application: Application
) : AndroidViewModel(application) {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState

    private var page = 1
    private var isLoading = false
    private var cachedFile: File? = null


    init {
        loadWallpapers()
    }

    fun onIntent(intent: HomeIntent, item: WallpaperUi? = null) {

        when (intent) {

            HomeIntent.LoadWallpapers -> loadWallpapers()
            HomeIntent.LoadMore -> loadMore()
            HomeIntent.DownloadClicked -> downloadImage(item?.imageUrl.toString(), item?.photographer.toString())
            HomeIntent.ShareClicked -> shareImage(item?.imageUrl.toString(), item?.photographer.toString())

        }

    }

    private fun loadWallpapers() {

        viewModelScope.launch {

            _uiState.value = _uiState.value.copy(isLoading = true)

            try {

                val result = repository.getWallpapers(page)

                _uiState.value = _uiState.value.copy(
                    wallpapers = result,
                    isLoading = false
                )

            } catch (e: Exception) {

                _uiState.value = _uiState.value.copy(
                    error = e.message,
                    isLoading = false
                )
            }
        }
    }

    private fun loadMore() {

        if (isLoading) return

        viewModelScope.launch {

            isLoading = true
            page++

            _uiState.value = _uiState.value.copy(isLoadingMore = true)

            try {

                val result = repository.getWallpapers(page)

                _uiState.value = _uiState.value.copy(
                    wallpapers = _uiState.value.wallpapers + result,
                    isLoadingMore = false
                )

            } catch (e: Exception) {

                _uiState.value = _uiState.value.copy(
                    error = e.message,
                    isLoadingMore = false
                )
            }

            isLoading = false
        }
    }


    private fun downloadImage(imageUrl: String, imageName: String) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            try {
                val file = cachedFile ?: downloadImageToCache(application, imageUrl, "$imageName.jpg")
                if (file != null) {
                    cachedFile = file
                    saveFileToGallery(application, file, "$imageName.jpg")
                    _uiState.value = _uiState.value.copy(isDownloaded = true)
                }
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(errorMessage = e.message)
            } finally {
                _uiState.value = _uiState.value.copy(isLoading = false)
            }
        }
    }

    private fun shareImage(imageUrl: String, imageName: String) {
        Log.d("TAG", "share image called")
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            try {
                val file = cachedFile ?: downloadImageToCache(application, imageUrl, "$imageName.jpg")
                if (file != null) {
                    cachedFile = file
                    shareFile(application, file)
                }
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(errorMessage = e.message)
            } finally {
                _uiState.value = _uiState.value.copy(isLoading = false)
            }
        }
    }

}