package com.rk.retailbankingapp.feature.auth.login.domain.usecase

import com.rk.retailbankingapp.feature.auth.login.domain.model.AuthResult
import com.rk.retailbankingapp.feature.auth.login.domain.model.LoginCredentials
import com.rk.retailbankingapp.feature.auth.login.domain.repository.AuthRepository
import javax.inject.Inject

class LoginUseCase @Inject constructor(
    private val authRepository: AuthRepository
) {

    suspend operator fun invoke(credentials: LoginCredentials): AuthResult =
        authRepository.login(credentials)
}