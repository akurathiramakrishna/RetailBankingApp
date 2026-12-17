package com.rk.retailbankingapp.feature.main.home.domain.model

data class Customer(
    val id: Int,
    val name: String,
    val username: String,
    val email: String,
    val address: Address?
)

data class Address(
    val street: String,
    val suite: String,
    val city: String,
    val zipcode: String
)