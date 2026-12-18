package com.rk.retailbankingapp.feature.main.navigation.navgraphs

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.rk.retailbankingapp.feature.main.cards.presentation.CardsScreen
import com.rk.retailbankingapp.feature.main.home.presentation.HomeRoute
import com.rk.retailbankingapp.feature.main.home.presentation.HomeScreen
import com.rk.retailbankingapp.feature.main.navigation.navroutes.MainNavRoute
import com.rk.retailbankingapp.feature.main.payments.presentation.PaymentsScreen
import com.rk.retailbankingapp.feature.main.profile.presentation.ProfileRoute
import com.rk.retailbankingapp.feature.main.profile.presentation.ProfileScreen

fun NavGraphBuilder.mainNavGraph(
    onLogout:()-> Unit
) {
    navigation<MainNavRoute.MainGraph>(
        startDestination = MainNavRoute.Home
    ) {
        composable<MainNavRoute.Home>() {
            HomeRoute()
        }

        composable<MainNavRoute.Payments>() {
            PaymentsScreen()
        }

        composable<MainNavRoute.Cards>() {
            CardsScreen()
        }

        composable<MainNavRoute.Profile>() {
            ProfileRoute(onLogout = onLogout)
        }
    }
}