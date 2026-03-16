package com.aps.sipsenseai.core.result

sealed class AppResult<out T> {
    data class Success<T>(val data: T) : AppResult<T>()
    data class Error<T>(val message: String, val errorCode: String? = null) : AppResult<Nothing>()
}