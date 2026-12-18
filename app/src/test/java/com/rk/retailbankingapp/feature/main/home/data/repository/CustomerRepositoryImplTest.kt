package com.rk.retailbankingapp.feature.main.home.data.repository

import com.rk.retailbankingapp.core.common.AppError
import com.rk.retailbankingapp.core.common.Outcome
import com.rk.retailbankingapp.feature.main.home.data.datasource.RemoteDatasource
import com.rk.retailbankingapp.feature.main.home.data.model.CustomerDto
import com.rk.retailbankingapp.feature.main.home.domain.model.Customer
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import java.io.IOException

class CustomerRepositoryImplTest {

    private val remoteDatasource = mockk<RemoteDatasource>()
    private lateinit var sut: CustomerRepositoryImpl

    @Before
    fun setUp() {
        sut = CustomerRepositoryImpl(remoteDatasource)
    }

    @Test
    fun `getCustomer returns the first user mapped to domain model`() = runTest {

        val expectedCustomers = listOf(
            CustomerDto(1, "Leanne Graham", "Bret", "Sincere@april.biz"),
            CustomerDto(2, "Ervin Howell", "Antonette", "Shanna@melissa.tv")
        )

        val firstCustomer = Customer(
            1, "Leanne Graham",
            "Bret", "Sincere@april.biz", null
        )

        coEvery { remoteDatasource.getCustomers() } returns expectedCustomers

        val result = sut.getCustomer()
        assertEquals(Outcome.Success(firstCustomer), result)
        coVerify(exactly = 1) { remoteDatasource.getCustomers() }
    }

    @Test
    fun `getCustomer throws exception`()=runTest {
        val exception = IOException()

        coEvery { remoteDatasource.getCustomers() } throws exception

        val result = sut.getCustomer()

        assertEquals(Outcome.Failure(AppError.Network), result)
        coVerify(exactly = 1) { remoteDatasource.getCustomers() }
    }

}