package com.rk.retailbankingapp.feature.auth.login.data.datasource

import com.rk.retailbankingapp.feature.auth.login.domain.model.AuthResult
import com.rk.retailbankingapp.feature.auth.login.domain.model.LoginCredentials
import javax.inject.Inject

class MockDataSource @Inject constructor() {

    fun login(credentials: LoginCredentials): AuthResult {
        val isValid = credentials.username == MOCK_USERNAME &&
                credentials.password == MOCK_PASSWORD

        return if (isValid) {
            AuthResult.Success
        } else {
            AuthResult.InvalidCredentials
        }
    }

    private companion object {
        const val MOCK_USERNAME = "testuser"
        const val MOCK_PASSWORD = "Password123"
    }
}