package com.example.newsapp.domain.model

data class NewsArticle(
    val title: String,
    val description: String,
    val content: String,
    val imageUrl: String,
    val sourceName: String,
    val publishedAt: String,
    val articleUrl: String,
    val category: String
)