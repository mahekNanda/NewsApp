package com.example.newsapp.data.remote.api

import com.example.newsapp.data.remote.dto.NewsResponseDto
import retrofit2.http.GET
import retrofit2.http.Query

interface NewsApiService {

    companion object {
        const val API_KEY = "1b712f03e6314734a4091001b7c274cd"
    }

    @GET("v2/top-headlines")
    suspend fun getTrendingNews(
        @Query("country") country: String = "us",
        @Query("pageSize") pageSize: Int = 10,
        @Query("apiKey") apiKey: String = API_KEY
    ): NewsResponseDto

    @GET("v2/top-headlines")
    suspend fun getTopHeadlines(
        @Query("country") country: String = "us",
        @Query("category") category: String = "general",
        @Query("pageSize") pageSize: Int = 20,
        @Query("apiKey") apiKey: String = API_KEY
    ): NewsResponseDto
}