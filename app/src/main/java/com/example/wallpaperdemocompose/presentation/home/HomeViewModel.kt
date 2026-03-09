package com.example.wallpaperdemocompose.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.wallpaperdemocompose.data.repository.WallpaperRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class HomeViewModel(
    private val repository: WallpaperRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState

    private var page = 1
    private var isLoading = false

    init {
        loadWallpapers()
    }

    fun onIntent(intent: HomeIntent) {

        when (intent) {

            HomeIntent.LoadWallpapers -> loadWallpapers()

            HomeIntent.LoadMore -> loadMore()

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
}