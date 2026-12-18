package com.rk.retailbankingapp.feature.auth.login.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rk.retailbankingapp.core.session.SessionManager
import com.rk.retailbankingapp.feature.auth.login.domain.model.AuthResult
import com.rk.retailbankingapp.feature.auth.login.domain.model.LoginCredentials
import com.rk.retailbankingapp.feature.auth.login.domain.usecase.LoginUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val loginUseCase: LoginUseCase,
    private val sessionManager: SessionManager
) : ViewModel() {

    private val _state = MutableStateFlow(LoginState())
    val state = _state.asStateFlow()

    private val _events = Channel<LoginEvent>(Channel.BUFFERED)
    val events = _events.receiveAsFlow()

    fun onAction(action: LoginAction) {
        when (action) {
            LoginAction.LoginClicked -> login()
            is LoginAction.PasswordChanged -> {
                _state.update {
                    it.copy(password = action.value, passwordError = null, formError = null)
                }
            }

            is LoginAction.UserNameChanged -> {
                _state.update {
                    it.copy(userName = action.value, userNameError = null, formError = null)
                }
            }
        }
    }

    fun login() {
        val currentState = _state.value

        val userNameError = "Username is required".takeIf { currentState.userName.isBlank() }
        val passwordError = "Password is required".takeIf { currentState.password.isBlank() }

        if (userNameError != null || passwordError != null) {
            _state.update {
                it.copy(
                    userNameError = userNameError,
                    passwordError = passwordError
                )
            }
            return
        }

        viewModelScope.launch {
            _state.update {
                it.copy(isLoading = true, formError = null)
            }

            try {
                val credentials = LoginCredentials(
                    username = currentState.userName.trim(),
                    password = currentState.password
                )
                when (loginUseCase(credentials)) {
                    AuthResult.InvalidCredentials -> {
                        _state.update {
                            it.copy(formError = "Invalid username or password")
                        }
                    }

                    AuthResult.Success -> {
                        sessionManager.createSession(username = currentState.userName)
                        _events.send(LoginEvent.NavigateHome)
                    }
                }
            } finally {
                _state.update {
                    it.copy(isLoading = false)
                }
            }
        }
    }
}

