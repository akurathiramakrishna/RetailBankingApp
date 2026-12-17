package com.rk.retailbankingapp.feature.main.presentation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Payments
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.rk.retailbankingapp.feature.main.navigation.navroutes.MainNavRoute

@Composable
fun MainBottomBar(
    navController: NavHostController
) {
    val backStackEntry by navController.currentBackStackEntryAsState()

    val currentDestination = backStackEntry?.destination
    val items = listOf(
        MainBottomNavItem(
            label = "Home",
            route = MainNavRoute.Home,
            icon = Icons.Default.Home
        ),
        MainBottomNavItem(
            label = "Payments",
            route = MainNavRoute.Payments,
            icon = Icons.Default.Payments
        ),
        MainBottomNavItem(
            label = "Cards",
            route = MainNavRoute.Cards,
            icon = Icons.Default.CreditCard
        ),
        MainBottomNavItem(
            label = "Profile",
            route = MainNavRoute.Profile,
            icon = Icons.Default.Person
        )
    )

    NavigationBar {
        items.forEach { item ->
            val selected = currentDestination
                ?.hierarchy
                ?.any { it.hasRoute(item.route::class) } == true

            NavigationBarItem(
                selected = selected,
                onClick = {
                    navController.navigate((item.route)){
                        popUpTo<MainNavRoute.Home>{
                            saveState = true
                        }
                        launchSingleTop = true
                        restoreState = true
                    }
                },
                icon = {
                    Icon(imageVector = item.icon, contentDescription = item.label)
                },
                label = {
                    Text(item.label)
                }
            )
        }
    }
}

data class MainBottomNavItem(
    val label: String,
    val route: MainNavRoute,
    val icon: ImageVector,
)
