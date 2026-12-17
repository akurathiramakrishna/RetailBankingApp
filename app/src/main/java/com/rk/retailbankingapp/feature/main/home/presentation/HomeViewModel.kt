package com.rk.retailbankingapp.feature.main.home.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rk.retailbankingapp.core.common.Outcome
import com.rk.retailbankingapp.feature.main.home.domain.repository.AccountRepository
import com.rk.retailbankingapp.feature.main.home.domain.usecase.CustomerUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val customerUseCase: CustomerUseCase,
    private val accountRepository: AccountRepository
) : ViewModel() {

    private val _state = MutableStateFlow<HomeUiState>(HomeUiState.Loading)
    val state: StateFlow<HomeUiState> = _state.asStateFlow()

    init {
        load()
    }

    fun load() {
        viewModelScope.launch {
            _state.value = HomeUiState.Loading
            _state.value = when (val result = customerUseCase()) {
                is Outcome.Failure -> HomeUiState.Error(result.error.toUserMessage())
                is Outcome.Success -> HomeUiState.Content(
                    result.data, accountRepository.getAccounts()
                )
            }
        }
    }
}