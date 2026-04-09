package com.example.newsapp.utils

sealed class UiState<out T> {
    object Loading : UiState<Nothing>()
    data class Success<T>(
        val data: T,
        val message: String? = null
    ) : UiState<T>()
    data class Error(
        val message: String
    ) : UiState<Nothing>()
}