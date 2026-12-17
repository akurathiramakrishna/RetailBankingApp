package com.rk.retailbankingapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.navigation.compose.rememberNavController
import com.rk.retailbankingapp.core.navigation.AppNavigation
import com.rk.retailbankingapp.core.ui.theme.RetailBankingAppTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        val splashScreen = installSplashScreen()
        super.onCreate(savedInstanceState)

        splashScreen.setOnExitAnimationListener { provider ->
            provider.view.animate()
                .alpha(0f)
                .setDuration(300L)
                .withEndAction { provider.remove() }
                .start()

        }
        enableEdgeToEdge()
        setContent {
            RetailBankingAppTheme {
                val rememberNavController = rememberNavController()
                AppNavigation(rememberNavController)
            }
        }
    }
}