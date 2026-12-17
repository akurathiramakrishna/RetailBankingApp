package com.rk.retailbankingapp.feature.auth.navigation.navgraphs

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.rk.retailbankingapp.feature.auth.navigation.navroutes.AuthNavRoute
import com.rk.retailbankingapp.feature.auth.login.presentation.LoginRoute

fun NavGraphBuilder.authNavGraph(
    onLoginSuccess: () -> Unit
) {

    navigation<AuthNavRoute.AuthNavGraph>(
        startDestination = AuthNavRoute.LoginNavRoute
    ){
        composable<AuthNavRoute.LoginNavRoute>{
            LoginRoute(onNavigateToHome = onLoginSuccess)
        }
    }
}