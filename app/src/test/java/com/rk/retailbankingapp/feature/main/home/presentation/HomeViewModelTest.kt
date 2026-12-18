package com.rk.retailbankingapp.feature.main.home.presentation

import app.cash.turbine.test
import com.rk.retailbankingapp.core.common.AppError
import com.rk.retailbankingapp.core.common.Outcome
import com.rk.retailbankingapp.feature.main.home.domain.model.Account
import com.rk.retailbankingapp.feature.main.home.domain.model.AccountType
import com.rk.retailbankingapp.feature.main.home.domain.model.Customer
import com.rk.retailbankingapp.feature.main.home.domain.repository.AccountRepository
import com.rk.retailbankingapp.feature.main.home.domain.usecase.CustomerUseCase
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class HomeViewModelTest {

    private val customerUseCase = mockk<CustomerUseCase>()
    private val accountRepository = mockk<AccountRepository>()
    private val testDispatcher = StandardTestDispatcher()
    private lateinit var sut: HomeViewModel

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `initial load emits loading then content on success`() = runTest(testDispatcher) {
        val customer = Customer(
            1, "Leanne Graham",
            "Bret", "Sincere@april.biz", null
        )
        val accounts = listOf(
            Account(AccountType.CURRENT, "**** 1234", 525_000),
            Account(AccountType.SAVINGS, "**** 5678", 1_275_000),
            Account(AccountType.CREDIT_CARD, "**** 9012", 120_000)
        )
        val expected = Outcome.Success(customer)
        coEvery { customerUseCase.invoke() } returns expected
        coEvery { accountRepository.getAccounts() } returns accounts
        sut = HomeViewModel(customerUseCase, accountRepository)

        sut.state.test {

            assertEquals(HomeUiState.Loading, awaitItem())
            testDispatcher.scheduler.advanceUntilIdle()
            assertEquals(HomeUiState.Content(customer, accounts), awaitItem())
            cancelAndIgnoreRemainingEvents()

            coVerify (exactly = 1){ customerUseCase() }
            coVerify (exactly = 1){ accountRepository.getAccounts() }
        }
    }

    @Test
    fun `initial load emits loading then error on failure`() = runTest(testDispatcher) {
        val networkError = Outcome.Failure(AppError.Network)

        coEvery { customerUseCase.invoke() } returns  networkError
        sut = HomeViewModel(customerUseCase, accountRepository)

        sut.state.test {
            assertEquals(HomeUiState.Loading, awaitItem())
            testDispatcher.scheduler.advanceUntilIdle()
            assertEquals(HomeUiState.Error("Please check your internet connection."),
                awaitItem())
            cancelAndIgnoreRemainingEvents()

            coVerify (exactly = 1){ customerUseCase() }
        }
    }


}