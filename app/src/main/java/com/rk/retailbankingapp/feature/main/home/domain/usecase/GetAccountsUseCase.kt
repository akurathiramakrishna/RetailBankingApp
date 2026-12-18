package com.rk.retailbankingapp.feature.main.home.domain.usecase

import com.rk.retailbankingapp.feature.main.home.domain.repository.CustomerRepository
import javax.inject.Inject

class GetAccountsUseCase @Inject constructor(
    private val customerRepository: CustomerRepository
) {
    suspend operator fun invoke() =
        customerRepository.getAccounts()
}