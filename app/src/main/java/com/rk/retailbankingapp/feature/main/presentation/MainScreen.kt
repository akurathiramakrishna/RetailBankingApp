package com.rk.retailbankingapp.feature.main.presentation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.rk.retailbankingapp.feature.main.navigation.navgraphs.mainNavGraph
import com.rk.retailbankingapp.feature.main.navigation.navroutes.MainNavRoute

@Composable
fun MainScreen(
    onLogout: () -> Unit
) {

    val navController = rememberNavController()

    Scaffold(
        bottomBar = {
            MainBottomBar(navController)
        }
    ) { paddingValues ->

        NavHost(
            navController = navController,
            startDestination = MainNavRoute.MainGraph,
            modifier = Modifier.padding(paddingValues)
        ) {
            mainNavGraph(onLogout = onLogout)
        }
    }

}


