package com.rk.retailbankingapp.feature.main.home.data.repository

import com.rk.retailbankingapp.core.common.AppError
import com.rk.retailbankingapp.core.common.Outcome
import com.rk.retailbankingapp.feature.main.home.data.datasource.RemoteDatasource
import com.rk.retailbankingapp.feature.main.home.data.mapper.toAppError
import com.rk.retailbankingapp.feature.main.home.data.mapper.toDomain
import com.rk.retailbankingapp.feature.main.home.domain.model.Customer
import com.rk.retailbankingapp.feature.main.home.domain.repository.CustomerRepository
import kotlinx.coroutines.CancellationException
import javax.inject.Inject

class CustomerRepositoryImpl @Inject constructor(
    private val remoteDatasource: RemoteDatasource
) : CustomerRepository {
    override suspend fun getCustomers(): Outcome<List<Customer>> =
        try {
            val response = remoteDatasource.getCustomers()
            val customers = response.mapNotNull { customerDto ->
                customerDto.toDomain()
            }

            if (customers.isEmpty()) {
                Outcome.Failure(AppError.InvalidData)
            } else {
                Outcome.Success(customers)
            }
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Outcome.Failure(e.toAppError())
        }
}