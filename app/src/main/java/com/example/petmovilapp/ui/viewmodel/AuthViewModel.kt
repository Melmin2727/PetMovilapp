package com.example.petmovilapp.ui.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel

class AuthViewModel : ViewModel() {

    var isLoggedIn = mutableStateOf(false)
        private set

    fun login(email: String, password: String) {
        // 👀 Por ahora validamos estático
        if (email.isNotEmpty() && password.isNotEmpty()) {
            isLoggedIn.value = true
        }
    }

    fun logout() {
        isLoggedIn.value = false
    }
}
