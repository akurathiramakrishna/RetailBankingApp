package com.rk.retailbankingapp.feature.main.profile.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rk.retailbankingapp.feature.main.home.domain.model.Customer
import com.rk.retailbankingapp.feature.main.home.domain.repository.CustomerRepository
import com.rk.retailbankingapp.feature.main.profile.domain.LogoutUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProfileViewModel @Inject constructor(
    private val customerRepository: CustomerRepository,
    private val logoutUseCase: LogoutUseCase
) : ViewModel() {

    private val _events = Channel<ProfileEvent>()
    val events = _events.receiveAsFlow()

    fun getCustomer(): StateFlow<Customer?> =
        customerRepository.customer

    fun logout() {
        logoutUseCase()
        viewModelScope.launch {
            _events.send(ProfileEvent.Logout)
        }
    }
}