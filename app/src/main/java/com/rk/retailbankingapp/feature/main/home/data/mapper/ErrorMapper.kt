package com.rk.retailbankingapp.feature.main.home.data.mapper

import com.rk.retailbankingapp.core.common.AppError
import retrofit2.HttpException
import java.io.IOException

fun Throwable.toAppError(): AppError = when (this) {
    is HttpException -> AppError.ServerError(code(), message())
    is IOException -> AppError.Network
    else -> AppError.UnKnown
}