package com.rk.retailbankingapp.feature.main.home.domain.usecase

import com.rk.retailbankingapp.core.common.AppError
import com.rk.retailbankingapp.core.common.Outcome
import com.rk.retailbankingapp.feature.main.home.domain.model.Customer
import com.rk.retailbankingapp.feature.main.home.domain.repository.CustomerRepository
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class CustomerUseCaseTest {
    private val customerRepository = mockk<CustomerRepository>()
    private lateinit var sut: CustomerUseCase

    @Before
    fun setUp() {
        sut = CustomerUseCase(customerRepository)
    }

    @Test
    fun `getCustomer returns the customer with outcome success`() = runTest {
        val customer = Customer(
            1, "Leanne Graham",
            "Bret", "Sincere@april.biz", null
        )
        val expected = Outcome.Success(customer)
        coEvery { customerRepository.getCustomer() } returns expected

        val result = sut.invoke()
        assertEquals(expected, result)
        coVerify(exactly = 1) { customerRepository.getCustomer() }
    }

    @Test
    fun `getCustomer throws AppErrors with outcome failure`() = runTest {
        val errorsList = listOf(
            AppError.Network,
            AppError.InvalidData,
            AppError.ServerError(503, "Service not available"),
            AppError.UnKnown
        )
        errorsList.forEach { error ->

            val expected = Outcome.Failure(error)
            coEvery { customerRepository.getCustomer() } returns expected

            val result = sut.invoke()
            assertEquals(expected, result)
        }
        coVerify(exactly = 4) { customerRepository.getCustomer() }
    }

}