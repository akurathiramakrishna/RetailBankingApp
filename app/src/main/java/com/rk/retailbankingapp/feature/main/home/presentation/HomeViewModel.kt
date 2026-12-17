package com.rk.retailbankingapp.feature.main.home.presentation

import androidx.lifecycle.ViewModel
import com.rk.retailbankingapp.feature.main.home.domain.usecase.CustomerUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val customerUseCase: CustomerUseCase
) : ViewModel() {


}