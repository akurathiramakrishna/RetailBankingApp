package com.rk.retailbankingapp.feature.main.profile.domain

import com.rk.retailbankingapp.core.session.SessionManager
import com.rk.retailbankingapp.feature.main.home.domain.repository.CustomerRepository
import javax.inject.Inject

class LogoutUseCase @Inject constructor(
    private val sessionManager: SessionManager,
    private val customerRepository: CustomerRepository
) {

    operator fun invoke() {
        sessionManager.clearSession()
        customerRepository.clearCustomer()
    }
}