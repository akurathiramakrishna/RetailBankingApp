package com.rk.retailbankingapp.feature.main.home.domain.usecase

import com.rk.retailbankingapp.core.common.Outcome
import com.rk.retailbankingapp.feature.main.home.domain.model.Customer
import com.rk.retailbankingapp.feature.main.home.domain.repository.CustomerRepository
import javax.inject.Inject

class CustomerUseCase @Inject constructor(
    private val customerRepository: CustomerRepository
) {
    suspend operator fun invoke(): Outcome<List<Customer>> =
        customerRepository.getCustomers()
}