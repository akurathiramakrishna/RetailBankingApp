package com.rk.retailbankingapp.feature.main.home.data.repository

import com.rk.retailbankingapp.core.common.AppError
import com.rk.retailbankingapp.core.common.Outcome
import com.rk.retailbankingapp.feature.main.home.data.datasource.RemoteDatasource
import com.rk.retailbankingapp.feature.main.home.data.mapper.toAppError
import com.rk.retailbankingapp.feature.main.home.data.mapper.toDomain
import com.rk.retailbankingapp.feature.main.home.domain.model.Account
import com.rk.retailbankingapp.feature.main.home.domain.model.AccountType
import com.rk.retailbankingapp.feature.main.home.domain.model.Customer
import com.rk.retailbankingapp.feature.main.home.domain.repository.CustomerRepository
import kotlinx.coroutines.CancellationException
import javax.inject.Inject

class CustomerRepositoryImpl @Inject constructor(
    private val remoteDatasource: RemoteDatasource
) : CustomerRepository {
    override suspend fun getCustomer(): Outcome<Customer> =
        try {
            val response = remoteDatasource.getCustomers()
            val customer = response.firstOrNull()?.toDomain()
            if (customer != null) {
                Outcome.Success(customer)
            } else {
                Outcome.Failure(AppError.InvalidData)
            }
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Outcome.Failure(e.toAppError())
        }

    override suspend fun getAccounts() = listOf(
        Account("Current Account", "**** 1234", 525_000),
        Account("Savings Account", "**** 5678", 1_275_000),
        Account("Credit Card", "**** 9012", 120_000)
    )
}