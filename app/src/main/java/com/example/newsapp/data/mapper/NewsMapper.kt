package com.example.newsapp.data.mapper

import com.example.newsapp.data.local.entity.NewsArticleEntity
import com.example.newsapp.data.remote.dto.ArticleDto
import com.example.newsapp.domain.model.NewsArticle

fun ArticleDto.toEntity(category: String, isTrending: Boolean): NewsArticleEntity {
    return NewsArticleEntity(
        articleUrl = url ?: title.orEmpty(),
        title = title ?: "",
        description = description ?: "",
        content = content ?: "",
        imageUrl = urlToImage ?: "",
        sourceName = source?.name ?: "Unknown",
        publishedAt = publishedAt ?: "",
        category = category,
        isTrending = isTrending
    )
}

fun NewsArticleEntity.toDomain(): NewsArticle {
    return NewsArticle(
        title = title,
        description = description,
        content = content,
        imageUrl = imageUrl,
        sourceName = sourceName,
        publishedAt = publishedAt,
        articleUrl = articleUrl,
        category = category
    )
}