package com.rk.retailbankingapp.feature.auth.login.domain.usecase

import com.rk.retailbankingapp.feature.auth.login.domain.model.AuthResult
import com.rk.retailbankingapp.feature.auth.login.domain.model.LoginCredentials
import com.rk.retailbankingapp.feature.auth.login.domain.repository.AuthRepository
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import junit.framework.TestCase.assertEquals
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test

class LoginUseCaseTest {
    private val repository = mockk<AuthRepository>()
    private lateinit var sut: LoginUseCase

    @Before
    fun setUp() {
        sut = LoginUseCase(repository)
    }

    @Test
    fun `invoke return success for valid credentials`() = runTest {
        val credentials = LoginCredentials(
            username = "testuser",
            password = "Password123"
        )
        coEvery { repository.login(credentials) } returns AuthResult.Success

        val result = sut.invoke(credentials)

        assertEquals(AuthResult.Success, result)
        coVerify (exactly = 1){ repository.login(credentials) }
    }

    @Test
    fun `invoke return invalid credentials for incorrect credentials`() = runTest {
        val credentials = LoginCredentials(
            username = "test",
            password = "Password"
        )
        coEvery { repository.login(credentials) } returns AuthResult.InvalidCredentials

        val result = sut.invoke(credentials)

        assertEquals(AuthResult.InvalidCredentials, result)
        coVerify (exactly = 1){ repository.login(credentials) }
    }
}