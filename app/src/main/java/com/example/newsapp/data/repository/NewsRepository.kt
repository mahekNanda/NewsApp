package com.example.newsapp.data.repository

import com.example.newsapp.data.local.dao.NewsDao
import com.example.newsapp.data.mapper.toDomain
import com.example.newsapp.data.mapper.toEntity
import com.example.newsapp.data.remote.api.NewsApiService
import com.example.newsapp.domain.model.NewsArticle
import com.example.newsapp.utils.NetworkErrorHandler
import com.example.newsapp.utils.UiState
import javax.inject.Inject

class NewsRepository @Inject constructor(
    private val api: NewsApiService,
    private val dao: NewsDao
) {

    suspend fun fetchTrendingNews(): UiState<List<NewsArticle>> {
        return try {
            val response = api.getTrendingNews(
                country = "us",
                pageSize = 10
            )

            val articles = response.articles
                .filter { !it.title.isNullOrBlank() }
                .map { it.toEntity(category = "general", isTrending = true) }

            dao.clearTrending()
            dao.insertArticles(articles)

            UiState.Success(articles.map { it.toDomain() })

        } catch (e: Exception) {
            val cached = dao.getTrendingNews().map { it.toDomain() }

            if (cached.isNotEmpty()) {
                UiState.Success(
                    data = cached,
                    message = "Showing offline cached trending news"
                )
            } else {
                UiState.Error(NetworkErrorHandler.getErrorMessage(e))
            }
        }
    }

    suspend fun fetchLatestNews(category: String): UiState<List<NewsArticle>> {
        return try {
            val response = api.getTopHeadlines(
                country = "us",
                category = category,
                pageSize = 20
            )

            val articles = response.articles
                .filter { !it.title.isNullOrBlank() }
                .map { it.toEntity(category = category, isTrending = false) }

            dao.clearCategoryNews(category)
            dao.insertArticles(articles)

            UiState.Success(articles.map { it.toDomain() })

        } catch (e: Exception) {
            val cached = dao.getLatestNewsByCategory(category).map { it.toDomain() }

            if (cached.isNotEmpty()) {
                UiState.Success(
                    data = cached,
                    message = "Showing offline cached latest news"
                )
            } else {
                UiState.Error(NetworkErrorHandler.getErrorMessage(e))
            }
        }
    }
}