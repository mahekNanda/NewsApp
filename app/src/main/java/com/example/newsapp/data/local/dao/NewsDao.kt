package com.example.newsapp.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.newsapp.data.local.entity.NewsArticleEntity

@Dao
interface NewsDao {

    @Query("SELECT * FROM news_articles WHERE isTrending = 1")
    suspend fun getTrendingNews(): List<NewsArticleEntity>

    @Query("SELECT * FROM news_articles WHERE category = :category AND isTrending = 0")
    suspend fun getLatestNewsByCategory(category: String): List<NewsArticleEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertArticles(articles: List<NewsArticleEntity>)

    @Query("DELETE FROM news_articles WHERE isTrending = 1")
    suspend fun clearTrending()

    @Query("DELETE FROM news_articles WHERE category = :category AND isTrending = 0")
    suspend fun clearCategoryNews(category: String)
}