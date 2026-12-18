package com.rk.retailbankingapp.core.session

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SessionManager @Inject constructor() {

    private val _session =
        MutableStateFlow<UserSession?>(null)

    val session: StateFlow<UserSession?> =
        _session.asStateFlow()

    val isLoggedIn: Boolean
        get() = _session.value != null

    fun createSession(username: String) {
        _session.value = UserSession(username)
    }

    fun clearSession() {
        _session.value = null
    }
}