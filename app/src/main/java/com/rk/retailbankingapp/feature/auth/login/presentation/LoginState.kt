package com.rk.retailbankingapp.feature.auth.login.presentation

data class LoginState(
    val userName: String = "",
    val password: String = "",
    val userNameError: String? = null,
    val passwordError: String? = null,
    val formError: String? = null,
    val isLoading: Boolean = false
)