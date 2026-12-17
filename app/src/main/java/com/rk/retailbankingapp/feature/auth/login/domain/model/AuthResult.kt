package com.rk.retailbankingapp.feature.auth.login.domain.model

sealed interface AuthResult {
    data object Success : AuthResult
    data object InvalidCredentials : AuthResult
}