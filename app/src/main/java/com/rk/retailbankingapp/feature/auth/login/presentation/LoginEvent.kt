package com.rk.retailbankingapp.feature.auth.login.presentation

sealed interface LoginEvent{
    data object NavigateHome: LoginEvent
}