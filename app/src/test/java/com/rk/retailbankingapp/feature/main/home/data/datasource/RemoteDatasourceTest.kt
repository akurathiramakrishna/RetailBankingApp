package com.rk.retailbankingapp.feature.main.home.data.datasource

import com.rk.retailbankingapp.feature.main.home.data.model.CustomerDto
import com.rk.retailbankingapp.feature.main.home.data.remote.CustomerApi
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import junit.framework.TestCase.assertEquals
import junit.framework.TestCase.assertTrue
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test
import java.io.IOException

class RemoteDatasourceTest {

    private val customerApi = mockk<CustomerApi>()
    private lateinit var sut: RemoteDatasource

    @Before
    fun setUp() {
        sut = RemoteDatasource(customerApi)
    }

    @Test
    fun `getCustomers returns customer list when API succeeds`() = runTest {
        val expectedCustomers = listOf(
            CustomerDto(1, "Leanne Graham", "Bret", "Sincere@april.biz"),
            CustomerDto(2, "Ervin Howell", "Antonette", "Shanna@melissa.tv")
        )
        coEvery { customerApi.getCustomers() } returns expectedCustomers

        val result = sut.getCustomers()
        assertEquals(expectedCustomers, result)
        coVerify(exactly = 1) { customerApi.getCustomers() }
    }

    @Test
    fun `getCustomers throws exception when API fails`() = runTest {
        val exception = IOException()
        coEvery { customerApi.getCustomers() } throws exception
        val result = runCatching { sut.getCustomers() }
        assertTrue(result.exceptionOrNull() is IOException)
        coVerify(exactly = 1) { customerApi.getCustomers() }
    }
}