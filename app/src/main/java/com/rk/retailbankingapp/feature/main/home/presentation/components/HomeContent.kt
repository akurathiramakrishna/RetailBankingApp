package com.rk.retailbankingapp.feature.main.home.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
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
            Text("Welcome back,", style = MaterialTheme.typography.titleMedium)
            Text(state.customer.name, style = MaterialTheme.typography.headlineMedium)
            Text("@${state.customer.username}", style = MaterialTheme.typography.labelMedium)
            Text(state.customer.email)
        }

        items(state.accounts, key = { it.type }) {
            AccountCard(it)
        }
    }
}