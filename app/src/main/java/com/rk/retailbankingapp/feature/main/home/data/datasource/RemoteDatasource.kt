package com.rk.retailbankingapp.feature.main.home.data.datasource

import com.rk.retailbankingapp.feature.main.home.data.model.CustomerDto
import com.rk.retailbankingapp.feature.main.home.data.remote.CustomerApi
import javax.inject.Inject

class RemoteDatasource @Inject constructor(
    private val customerApi: CustomerApi
) {

    suspend fun getCustomers(): List<CustomerDto> =
        customerApi.getCustomers()
}