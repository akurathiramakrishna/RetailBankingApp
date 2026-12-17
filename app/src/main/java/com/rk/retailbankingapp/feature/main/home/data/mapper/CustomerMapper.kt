package com.rk.retailbankingapp.feature.main.home.data.mapper

import com.rk.retailbankingapp.feature.main.home.data.model.AddressDto
import com.rk.retailbankingapp.feature.main.home.data.model.CustomerDto
import com.rk.retailbankingapp.feature.main.home.domain.model.Address
import com.rk.retailbankingapp.feature.main.home.domain.model.Customer

fun CustomerDto.toDomain(): Customer? {
    val validId = id ?: return null
    val validName = name?.takeIf { it.isNotBlank() } ?: return null

    return Customer(
        id = validId,
        name = validName,
        username = username.orEmpty(),
        email = email.orEmpty(),
        address = address?.toDomain()
    )
}

private fun AddressDto.toDomain(): Address =
    Address(
        street = street.orEmpty(),
        suite = suite.orEmpty(),
        city = city.orEmpty(),
        zipcode = zipcode.orEmpty()
    )