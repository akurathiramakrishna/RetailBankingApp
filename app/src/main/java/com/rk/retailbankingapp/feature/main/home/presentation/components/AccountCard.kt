package com.rk.retailbankingapp.feature.main.home.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import com.rk.retailbankingapp.core.common.formatGbp
import com.rk.retailbankingapp.core.ui.theme.RetailBankingAppTheme
import com.rk.retailbankingapp.feature.main.home.domain.model.Account
import com.rk.retailbankingapp.feature.main.home.domain.model.AccountType

@Composable
fun AccountCard(account: Account) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primary
        ),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            val title = when (account.type) {
                AccountType.CURRENT -> "Current Account"
                AccountType.SAVINGS -> "Savings Account"
                AccountType.CREDIT_CARD -> "Credit Card"
            }
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.inverseOnSurface,
                fontWeight = FontWeight.SemiBold
            )
            Text(
                text = account.maskedNumber,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.inverseOnSurface,
                fontWeight = FontWeight.Bold
            )

            HorizontalDivider()

            Text(
                text = "Available Balance",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.inverseOnSurface,
                fontWeight = FontWeight.SemiBold
            )
            Text(
                text = account.balance.formatGbp(),
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.inverseOnSurface,
                fontWeight = FontWeight.Bold
            )
        }
    }
}


@PreviewLightDark
@Composable
fun AccountCardPreview() {
    RetailBankingAppTheme {
        val account = Account(
            AccountType.SAVINGS,
            "**** 1234", 527_000
        )
        AccountCard(account)
    }
}