package com.rk.retailbankingapp.feature.main.home.data.model

data class CustomerDto (
    val id: Int? = null,
    val name: String? = null,
    val username: String? = null,
    val email: String? = null,
    val address: AddressDto? = null,
    val phone: String? = null,
    val website: String? = null,
    val company: CompanyDto? = null
)

data class AddressDto (
    val street: String? = null,
    val suite: String? = null,
    val city: String? = null,
    val zipcode: String? = null,
    val geo: GeoDto? = null
)

data class GeoDto (
    val lat: String? = null,
    val lng: String? = null
)

data class CompanyDto (
    val name: String? = null,
    val catchPhrase: String? = null,
    val bs: String? = null
)