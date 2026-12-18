package com.rk.retailbankingapp.core.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.rk.retailbankingapp.feature.auth.navigation.navgraphs.authNavGraph
import com.rk.retailbankingapp.feature.auth.navigation.navroutes.AuthNavRoute
import com.rk.retailbankingapp.feature.main.navigation.navroutes.MainNavRoute
import com.rk.retailbankingapp.feature.main.presentation.MainScreen

@Composable
fun AppNavigation(
    navHostController: NavHostController
) {

    NavHost(
        navController = navHostController,
        startDestination = AuthNavRoute.AuthNavGraph
    ) {

        authNavGraph(onLoginSuccess = {
            navHostController.navigate(MainNavRoute.MainGraph){
                popUpTo<AuthNavRoute.AuthNavGraph> {
                    inclusive = true
                }
                launchSingleTop = true
            }
        })

        composable<MainNavRoute.MainGraph> {
            MainScreen(onLogout = {
                navHostController.navigate(AuthNavRoute.AuthNavGraph) {
                    popUpTo<MainNavRoute.MainGraph> {
                        inclusive = true
                    }
                    launchSingleTop = true
                }
            })
        }
    }
}