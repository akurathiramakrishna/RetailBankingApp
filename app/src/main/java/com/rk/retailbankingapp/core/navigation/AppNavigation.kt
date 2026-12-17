package com.rk.retailbankingapp.core.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import com.rk.retailbankingapp.feature.auth.navigation.navgraphs.authNavGraph
import com.rk.retailbankingapp.feature.auth.navigation.navroutes.AuthNavRoute

@Composable
fun AppNavigation(
    navHostController: NavHostController
) {

    NavHost(
        navController = navHostController,
        startDestination = AuthNavRoute.AuthNavGraph
    ) {

        authNavGraph(onLoginSuccess = {
            // to home screen
        })
    }
}