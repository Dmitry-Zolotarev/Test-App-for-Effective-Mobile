package com.example.testtask.feature.courses.presentation

import androidx.lifecycle.ViewModel
import com.example.testtask.domain.repository.UserRepository
import kotlinx.coroutines.flow.StateFlow

class ProfileViewModel(
    userRepository: UserRepository
) : ViewModel() {
    val userEmail: StateFlow<String?> = userRepository.userEmail
}
