package com.rk.retailbankingapp.feature.auth.login.domain.repository

import com.rk.retailbankingapp.feature.auth.login.domain.model.AuthResult
import com.rk.retailbankingapp.feature.auth.login.domain.model.LoginCredentials

interface AuthRepository {
    suspend fun login(
        credentials: LoginCredentials
    ): AuthResult
}