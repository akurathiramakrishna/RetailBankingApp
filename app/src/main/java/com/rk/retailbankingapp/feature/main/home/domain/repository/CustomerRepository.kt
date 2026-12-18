package com.rk.retailbankingapp.feature.main.home.domain.repository

import com.rk.retailbankingapp.core.common.Outcome
import com.rk.retailbankingapp.feature.main.home.domain.model.Account
import com.rk.retailbankingapp.feature.main.home.domain.model.Customer

interface CustomerRepository {
    suspend fun getCustomer(): Outcome<Customer>

    suspend fun getAccounts(): List<Account>
}