package com.rk.retailbankingapp.core.common

sealed interface AppError {
    data object Network : AppError
    data class ServerError(val code: Int, val message: String) : AppError
    data object InvalidData : AppError
    data object UnKnown : AppError
}

sealed interface Outcome<out T> {
    data class Success<T>(val data: T) : Outcome<T>
    data class Failure(val error: AppError) : Outcome<Nothing>
}