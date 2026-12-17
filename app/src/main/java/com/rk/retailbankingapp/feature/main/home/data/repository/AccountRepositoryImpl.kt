package com.rk.retailbankingapp.feature.main.home.data.repository

import com.rk.retailbankingapp.feature.main.home.domain.model.Account
import com.rk.retailbankingapp.feature.main.home.domain.model.AccountType
import com.rk.retailbankingapp.feature.main.home.domain.repository.AccountRepository
import javax.inject.Inject

class AccountRepositoryImpl @Inject constructor() : AccountRepository {
    override suspend fun getAccounts() = listOf(
        Account(AccountType.CURRENT, "**** 1234", 525_000),
        Account(AccountType.SAVINGS, "**** 5678", 1_275_000),
        Account(AccountType.CREDIT_CARD, "**** 9012", 120_000)
    )
}