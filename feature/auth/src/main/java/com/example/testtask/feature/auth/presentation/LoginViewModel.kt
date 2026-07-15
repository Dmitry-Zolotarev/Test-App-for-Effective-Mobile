package com.example.testtask.feature.auth.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.testtask.domain.repository.UserRepository
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch

class LoginViewModel(
    private val userRepository: UserRepository
) : ViewModel() {

    private val _loginSuccess = MutableSharedFlow<Unit>()
    val loginSuccess = _loginSuccess.asSharedFlow()

    fun login(email: String, pass: String) {
        // Mock login: email not empty and password at least 8 chars
        viewModelScope.launch {
            if (email.isNotEmpty() && pass.length >= 8) {
                userRepository.saveEmail(email)
                _loginSuccess.emit(Unit)
            }
        }
    }
}
