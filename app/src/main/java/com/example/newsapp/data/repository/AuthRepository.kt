package com.example.newsapp.data.repository

import com.example.newsapp.data.local.dao.UserDao
import com.example.newsapp.data.local.entity.UserEntity
import com.example.newsapp.utils.SessionManager
import javax.inject.Inject

class AuthRepository @Inject constructor(
    private val userDao: UserDao,
    private val sessionManager: SessionManager
) {

    suspend fun signup(username: String, password: String): Result<String> {
        val existingUser = userDao.getUserByUsername(username)

        return if (existingUser != null) {
            Result.failure(Exception("Username already exists"))
        } else {
            userDao.insertUser(UserEntity(username = username, password = password))
            Result.success("Signup successful")
        }
    }

    suspend fun login(username: String, password: String): Result<UserEntity> {
        val user = userDao.loginUser(username, password)

        return if (user != null) {
            sessionManager.saveLogin(username)
            Result.success(user)
        } else {
            Result.failure(Exception("Invalid username or password"))
        }
    }

    fun isLoggedIn(): Boolean = sessionManager.isLoggedIn()

    fun logout() {
        sessionManager.logout()
    }
}