package com.example.wallpaperdemocompose.presentation.details

import android.app.Application
import android.content.Context
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.application
import androidx.lifecycle.viewModelScope
import com.example.wallpaperdemocompose.data.model.WallpaperUi
import com.example.wallpaperdemocompose.util.downloadImageToCache
import com.example.wallpaperdemocompose.util.saveFileToGallery
import com.example.wallpaperdemocompose.util.shareFile
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.io.File

class DetailViewModel(application: Application) : AndroidViewModel(application) {

    private val _uiState = MutableStateFlow(DetailUiState())
    val uiState: StateFlow<DetailUiState> = _uiState.asStateFlow()

    private var cachedFile: File? = null

    fun onIntent(intent: DetailIntent, item: WallpaperUi) {
        when (intent) {
            DetailIntent.DownloadClicked -> downloadImage(item.imageUrl.toString(), item.photographer.toString())
            DetailIntent.ShareClicked -> shareImage(item.imageUrl.toString(), item.photographer.toString())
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
        Log.d("TAG","share image called")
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