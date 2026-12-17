package com.rk.retailbankingapp.feature.main.home.presentation

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.PreviewLightDark
import com.rk.retailbankingapp.core.ui.theme.RetailBankingAppTheme
import com.rk.retailbankingapp.feature.main.home.domain.model.Account
import com.rk.retailbankingapp.feature.main.home.domain.model.AccountType
import com.rk.retailbankingapp.feature.main.home.domain.model.Customer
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


// Preview data

private val previewCustomer = Customer(
    id = 1,
    name = "Leanne Graham",
    username = "Bret",
    email = "Sincere@april.biz",
    address = null // HomeContent doesn't show the address
)

private val previewAccounts = listOf(
    Account(AccountType.CURRENT, "**** 1234", 525_000),
    Account(AccountType.SAVINGS, "**** 5678", 1_275_000),
    Account(AccountType.CREDIT_CARD, "**** 9012", 120_000)
)

private val previewState = HomeUiState.Content(previewCustomer, previewAccounts)

@PreviewLightDark()
@Composable
fun HomeScreenPreview() {
    RetailBankingAppTheme {
        HomeScreen(previewState)
    }
}