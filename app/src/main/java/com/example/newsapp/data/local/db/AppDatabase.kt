package com.example.newsapp.data.local.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.newsapp.data.local.dao.NewsDao
import com.example.newsapp.data.local.dao.UserDao
import com.example.newsapp.data.local.entity.NewsArticleEntity
import com.example.newsapp.data.local.entity.UserEntity

@Database(
    entities = [UserEntity::class, NewsArticleEntity::class],
    version = 2,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun newsDao(): NewsDao
}