package com.example.newsapp.utils

import retrofit2.HttpException
import java.io.IOException
import java.net.SocketTimeoutException
import java.net.UnknownHostException

object NetworkErrorHandler {

    fun getErrorMessage(exception: Throwable): String {
        return when (exception) {
            is UnknownHostException -> "No internet connection. Showing offline data if available."
            is SocketTimeoutException -> "Request timed out. Please try again."
            is IOException -> "Network error occurred. Please check your connection."
            is HttpException -> {
                when (exception.code()) {
                    401 -> "Unauthorized request."
                    403 -> "Access forbidden."
                    404 -> "Requested data not found."
                    429 -> "Too many requests. Please try again later."
                    in 500..599 -> "Server error. Please try again later."
                    else -> "Unexpected server error: ${exception.code()}"
                }
            }
            else -> exception.message ?: "Something went wrong."
        }
    }
}