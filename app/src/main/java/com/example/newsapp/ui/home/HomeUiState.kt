package com.example.newsapp.ui.home

import com.example.newsapp.domain.model.NewsArticle

data class HomeUiState(
    val isLoading: Boolean = false,
    val trendingNews: List<NewsArticle> = emptyList(),
    val latestNews: List<NewsArticle> = emptyList(),
    val selectedCategory: String = "general",
    val error: String? = null,
    val infoMessage: String? = null
)