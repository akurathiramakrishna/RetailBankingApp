package com.rk.retailbankingapp.feature.auth.login.data.repository

import com.rk.retailbankingapp.feature.auth.login.data.datasource.MockDataSource
import com.rk.retailbankingapp.feature.auth.login.domain.model.AuthResult
import com.rk.retailbankingapp.feature.auth.login.domain.model.LoginCredentials
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class AuthRepositoryImplTest {

    private val dataSource = mockk<MockDataSource>()
    private lateinit var sut: AuthRepositoryImpl

    @Before
    fun setUp() {
        sut = AuthRepositoryImpl(dataSource)
    }

    @Test
    fun `login returns success for valid credentials`() = runTest {

        val credentials = LoginCredentials(
            username = "testuser",
            password = "Password123"
        )

        coEvery { dataSource.login(credentials) } returns AuthResult.Success

        val result = sut.login(credentials)

        assertEquals(AuthResult.Success, result)
        coVerify(exactly = 1) { dataSource.login(credentials) }
    }

    @Test
    fun `login returns invalid credentials response for invalid credentials`() = runTest {

        val credentials = LoginCredentials(
            username = "test",
            password = "Password"
        )

        coEvery { dataSource.login(credentials) } returns AuthResult.InvalidCredentials

        val result = sut.login(credentials)

        assertEquals(AuthResult.InvalidCredentials, result)
        coVerify(exactly = 1) { dataSource.login(credentials) }
    }
}