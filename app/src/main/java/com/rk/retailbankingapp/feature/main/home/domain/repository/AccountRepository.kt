package com.rk.retailbankingapp.feature.main.home.domain.repository

import com.rk.retailbankingapp.feature.main.home.domain.model.Account

interface AccountRepository {

    suspend fun getAccounts(): List<Account>
}