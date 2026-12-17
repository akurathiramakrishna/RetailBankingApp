package com.rk.retailbankingapp.feature.main.navigation.navroutes

import kotlinx.serialization.Serializable

sealed interface MainNavRoute {

    @Serializable
    data object MainGraph : MainNavRoute

    @Serializable
    data object Home : MainNavRoute

    @Serializable
    data object Payments : MainNavRoute

    @Serializable
    data object Cards : MainNavRoute

    @Serializable
    data object Profile : MainNavRoute
}