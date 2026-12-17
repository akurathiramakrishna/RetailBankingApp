package com.rk.retailbankingapp.feature.main.home.presentation

import androidx.compose.runtime.Composable
import com.rk.retailbankingapp.feature.main.home.presentation.components.ErrorView
import com.rk.retailbankingapp.feature.main.home.presentation.components.HomeContent
import com.rk.retailbankingapp.feature.main.home.presentation.components.LoadingView

@Composable
fun HomeScreen(state: HomeUiState) {
    when (state) {
        is HomeUiState.Content -> HomeContent(state)
        is HomeUiState.Error -> ErrorView(state.message)
        HomeUiState.Loading -> LoadingView()
    }
}