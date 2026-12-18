package com.rk.retailbankingapp.feature.main.profile.presentation

sealed interface ProfileEvent{
    data object Logout: ProfileEvent
}