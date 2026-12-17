package com.rk.retailbankingapp.feature.auth.login.presentation

sealed interface LoginAction {
    data class UserNameChanged(val value: String) : LoginAction
    data class PasswordChanged(val value: String) : LoginAction
    data object LoginClicked : LoginAction
}