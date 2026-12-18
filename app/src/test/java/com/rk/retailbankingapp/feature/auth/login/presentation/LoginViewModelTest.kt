package com.rk.retailbankingapp.feature.auth.login.presentation

import app.cash.turbine.test
import com.rk.retailbankingapp.core.session.SessionManager
import com.rk.retailbankingapp.feature.auth.login.domain.model.AuthResult
import com.rk.retailbankingapp.feature.auth.login.domain.model.LoginCredentials
import com.rk.retailbankingapp.feature.auth.login.domain.usecase.LoginUseCase
import io.mockk.Runs
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.just
import io.mockk.mockk
import junit.framework.TestCase.assertEquals
import junit.framework.TestCase.assertFalse
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class LoginViewModelTest {

    private val loginUseCase = mockk<LoginUseCase>()
    private val sessionManager = mockk<SessionManager>()
    private val testDispatcher = StandardTestDispatcher()
    private lateinit var sut: LoginViewModel

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `login with empty fields shows validation errors`() = runTest(testDispatcher) {
        sut = LoginViewModel(loginUseCase, sessionManager)

        sut.onAction(LoginAction.LoginClicked)

        val state = sut.state.value
        assertEquals("Username is required", state.userNameError)
        assertEquals("Password is required", state.passwordError)
        assertFalse(state.isLoading)
    }

    @Test
    fun `login with valid credentials emits NavigateHome`() = runTest(testDispatcher) {
        val credentials = LoginCredentials(
            username = "testuser",
            password = "Password123"
        )

        sut = LoginViewModel(loginUseCase, sessionManager)

        coEvery { loginUseCase.invoke(credentials) } returns AuthResult.Success
        coEvery { sessionManager.createSession("testuser") } just Runs

        sut.events.test {
            sut.onAction(LoginAction.UserNameChanged("testuser"))
            sut.onAction(LoginAction.PasswordChanged("Password123"))
            sut.onAction(LoginAction.LoginClicked)

            testDispatcher.scheduler.advanceUntilIdle()
            assertEquals(LoginEvent.NavigateHome, awaitItem())
            assertFalse(sut.state.value.isLoading)
            cancelAndIgnoreRemainingEvents()
            coVerify(exactly = 1) { loginUseCase.invoke(credentials) }
        }
    }

    @Test
    fun `login with invalid credentials emits error`() = runTest(testDispatcher) {
        val credentials = LoginCredentials(
            username = "test",
            password = "Password"
        )

        sut = LoginViewModel(loginUseCase, sessionManager)

        coEvery { loginUseCase.invoke(credentials) } returns AuthResult.InvalidCredentials
        coEvery { sessionManager.createSession("test") } just Runs

        sut.onAction(LoginAction.UserNameChanged("test"))
        sut.onAction(LoginAction.PasswordChanged("Password"))
        sut.onAction(LoginAction.LoginClicked)

        testDispatcher.scheduler.advanceUntilIdle()
        assertEquals("Invalid username or password", sut.state.value.formError)
        assertFalse(sut.state.value.isLoading)
        coVerify(exactly = 1) { loginUseCase.invoke(credentials) }
    }
}