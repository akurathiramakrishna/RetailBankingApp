package com.rk.retailbankingapp.feature.main.profile.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import com.rk.retailbankingapp.core.ui.theme.RetailBankingAppTheme
import com.rk.retailbankingapp.feature.main.home.domain.model.Customer

@Composable
fun ProfileScreen(customer: Customer?, onLogoutAction: () -> Unit) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp, alignment = Alignment.CenterVertically)
    ) {
        customer?.let {
            item {
                ProfileListItem("Name", customer.name)
            }
            item {
                ProfileListItem("Username", customer.username)
            }
            item {
                ProfileListItem("Email", customer.email)
            }
        }

        item {
            Spacer(modifier = Modifier.height(24.dp))
            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                Button(
                    modifier = Modifier.wrapContentWidth(),
                    onClick = onLogoutAction
                ) {
                    Text("Logout")
                }
            }
        }
    }
}

@Composable
fun ProfileListItem(headLineText: String, supportText: String) {
    ListItem(
        modifier = Modifier.fillMaxWidth(),
        headlineContent = {
            Text(
                headLineText, style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.onBackground
            )
        },
        supportingContent = {
            Text(
                supportText, style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onBackground
            )
        }
    )
}

@PreviewLightDark
@Composable
fun ProfileScreenPreview() {
    RetailBankingAppTheme {
        val customer = Customer(
            1, "Leanne Graham",
            "Bret", "Sincere@april.biz", null
        )
        ProfileScreen(customer, {})
    }
}