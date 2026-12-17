package com.rk.retailbankingapp.feature.auth.login.data.repository

import com.rk.retailbankingapp.feature.auth.login.data.datasource.MockDataSource
import com.rk.retailbankingapp.feature.auth.login.domain.model.AuthResult
import com.rk.retailbankingapp.feature.auth.login.domain.model.LoginCredentials
import com.rk.retailbankingapp.feature.auth.login.domain.repository.AuthRepository
import javax.inject.Inject

class AuthRepositoryImpl @Inject constructor(
    private val dataSource: MockDataSource
) : AuthRepository {
    override suspend fun login(credentials: LoginCredentials): AuthResult =
        dataSource.login(credentials)
}