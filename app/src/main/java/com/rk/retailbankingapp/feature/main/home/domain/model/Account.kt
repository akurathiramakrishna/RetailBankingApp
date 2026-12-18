package com.rk.retailbankingapp.feature.main.home.domain.model

enum class AccountType { CURRENT, SAVINGS, CREDIT_CARD }

data class Account(val accountType: String, val maskedNumber: String, val balance: Long)
