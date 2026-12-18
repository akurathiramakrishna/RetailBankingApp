package com.rk.retailbankingapp.feature.main.home.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import com.rk.retailbankingapp.core.ui.theme.RetailBankingAppTheme
import com.rk.retailbankingapp.feature.main.home.domain.model.Account
import com.rk.retailbankingapp.feature.main.home.domain.model.AccountType
import com.rk.retailbankingapp.feature.main.home.domain.model.Customer
import com.rk.retailbankingapp.feature.main.home.presentation.HomeUiState

@Composable
fun HomeContent(state: HomeUiState.Content) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text(
                "Welcome back,", style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onBackground
            )
            Text(
                state.customer.name, style = MaterialTheme.typography.displayMedium,
                color = MaterialTheme.colorScheme.onBackground
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    "@${state.customer.username}", style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    state.customer.email,
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }
        }

        items(state.accounts, key = { it.accountType }) {
            Spacer(modifier = Modifier.height(24.dp))
            AccountCard(it)
        }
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
    Account("Current Account", "**** 1234", 525_000),
    Account("Savings Account", "**** 5678", 1_275_000),
    Account("Credit Card", "**** 9012", 120_000)
)

private val previewState = HomeUiState.Content(previewCustomer, previewAccounts)

@PreviewLightDark()
@Composable
fun HomeScreenPreview() {
    RetailBankingAppTheme {
        HomeContent(previewState)
    }
}