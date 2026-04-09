package com.example.newsapp.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "news_articles")
data class NewsArticleEntity(
    @PrimaryKey
    val articleUrl: String,
    val title: String,
    val description: String,
    val content: String,
    val imageUrl: String,
    val sourceName: String,
    val publishedAt: String,
    val category: String,
    val isTrending: Boolean
)