package com.example.testtask.domain.repository

import kotlinx.coroutines.flow.StateFlow

interface UserRepository {
    val userEmail: StateFlow<String?>
    fun saveEmail(email: String)
}
