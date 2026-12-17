package com.rk.retailbankingapp.feature.auth.navigation.navroutes

import kotlinx.serialization.Serializable

sealed interface AuthNavRoute{

    @Serializable
    data object AuthNavGraph: AuthNavRoute

    @Serializable
    data object LoginNavRoute: AuthNavRoute
}