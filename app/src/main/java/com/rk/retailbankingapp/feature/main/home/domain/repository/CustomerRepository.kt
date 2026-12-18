package com.rk.retailbankingapp.feature.main.home.domain.repository

import com.rk.retailbankingapp.core.common.Outcome
import com.rk.retailbankingapp.feature.main.home.domain.model.Account
import com.rk.retailbankingapp.feature.main.home.domain.model.Customer
import kotlinx.coroutines.flow.StateFlow

interface CustomerRepository {
    suspend fun getCustomer(): Outcome<Customer>

    val customer: StateFlow<Customer?>

    fun clearCustomer()

    suspend fun getAccounts(): List<Account>
}