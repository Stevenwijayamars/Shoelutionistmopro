package com.example.shoelutionist.viewmodel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.shoelutionist.model.User
import com.example.shoelutionist.repository.AuthRepository

class AuthViewModel : ViewModel() {

    val currentUser  = MutableLiveData<User?>()
    val loginSuccess = MutableLiveData<Boolean>()
    val loginError   = MutableLiveData<String>()

    fun login(username: String, password: String) {
        if (username.isBlank() || password.isBlank()) {
            loginError.value = "Username dan password wajib diisi"
            return
        }
        val success = AuthRepository.login(username, password)
        if (success) {
            currentUser.value  = AuthRepository.getCurrentUser()
            loginSuccess.value = true
        } else {
            loginError.value = "Username atau password salah"
        }
    }

    fun logout() {
        AuthRepository.logout()
        currentUser.value  = null
        loginSuccess.value = false
    }

    fun loadCurrentUser() {
        currentUser.value = AuthRepository.getCurrentUser()
    }
}