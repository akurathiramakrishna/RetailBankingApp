package com.rk.retailbankingapp.feature.main.home.presentation

import com.rk.retailbankingapp.core.common.AppError
import com.rk.retailbankingapp.feature.main.home.domain.model.Account
import com.rk.retailbankingapp.feature.main.home.domain.model.Customer

sealed interface HomeUiState {
    data object Loading : HomeUiState
    data class Content(val customer: Customer, val accounts: List<Account>) : HomeUiState
    data class Error(val message: String) : HomeUiState
}

fun AppError.toUserMessage(): String = when (this) {
    AppError.InvalidData -> "Unable to load customer information. Please try again."
    AppError.Network -> "Please check your internet connection."
    is AppError.ServerError -> message.ifBlank { "Our service is unavailable. Please try again shortly." }
    AppError.UnKnown -> "Something went wrong. Please try again."
}