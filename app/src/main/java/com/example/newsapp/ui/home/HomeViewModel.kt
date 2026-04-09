package com.example.newsapp.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.newsapp.data.repository.NewsRepository
import com.example.newsapp.utils.UiState
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.async
import kotlinx.coroutines.launch

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val repository: NewsRepository
) : ViewModel() {

    private val _uiState = kotlinx.coroutines.flow.MutableStateFlow(HomeUiState(isLoading = true))
    val uiState = _uiState

    init {
        fetchNews("general")
    }

    fun fetchNews(category: String) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                isLoading = true,
                error = null,
                infoMessage = null
            )

            val trendingDeferred = async { repository.fetchTrendingNews() }
            val latestDeferred = async { repository.fetchLatestNews(category) }

            val trendingResult = trendingDeferred.await()
            val latestResult = latestDeferred.await()

            var trendingList = emptyList<com.example.newsapp.domain.model.NewsArticle>()
            var latestList = emptyList<com.example.newsapp.domain.model.NewsArticle>()
            var errorMessage: String? = null
            var infoMessage: String? = null

            when (trendingResult) {
                is UiState.Success -> {
                    trendingList = trendingResult.data
                    infoMessage = trendingResult.message
                }
                is UiState.Error -> {
                    errorMessage = trendingResult.message
                }
                UiState.Loading -> Unit
            }

            when (latestResult) {
                is UiState.Success -> {
                    latestList = latestResult.data
                    if (infoMessage == null) infoMessage = latestResult.message
                }
                is UiState.Error -> {
                    if (errorMessage == null) errorMessage = latestResult.message
                }
                UiState.Loading -> Unit
            }

            _uiState.value = HomeUiState(
                isLoading = false,
                trendingNews = trendingList,
                latestNews = latestList,
                selectedCategory = category,
                error = errorMessage,
                infoMessage = infoMessage
            )
        }
    }

    fun onCategorySelected(category: String) {
        fetchNews(category)
    }
}