package com.rk.retailbankingapp.feature.main.home.data.remote

import com.rk.retailbankingapp.feature.main.home.data.model.CustomerDto
import retrofit2.http.GET

interface CustomerApi {

    @GET("users")
    suspend fun getCustomers(): List<CustomerDto>
}