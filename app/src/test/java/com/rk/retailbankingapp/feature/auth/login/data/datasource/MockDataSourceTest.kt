package com.rk.retailbankingapp.feature.auth.login.data.datasource

import com.rk.retailbankingapp.feature.auth.login.domain.model.AuthResult
import com.rk.retailbankingapp.feature.auth.login.domain.model.LoginCredentials
import junit.framework.TestCase.assertEquals
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test

class MockDataSourceTest {

    private lateinit var sut: MockDataSource

    @Before
    fun setUp() {
        sut = MockDataSource()
    }

    @Test
    fun `login with valid credentials return success`() = runTest {

        val expected = AuthResult.Success
        val credentials = LoginCredentials(
            username = "testuser",
            password = "Password123"
        )

        val result = sut.login(credentials)

        assertEquals(expected, result)
    }

    @Test
    fun `login with invalid credentials return invalid credentials`() = runTest {

        val expected = AuthResult.InvalidCredentials
        val credentials = LoginCredentials(
            username = "test",
            password = "Password"
        )

        val result = sut.login(credentials)

        assertEquals(expected, result)
    }

    @Test
    fun `login with incorrect password return invalid credentials`() = runTest {

        val expected = AuthResult.InvalidCredentials
        val credentials = LoginCredentials(
            username = "testuser",
            password = "Password"
        )

        val result = sut.login(credentials)

        assertEquals(expected, result)
    }
}