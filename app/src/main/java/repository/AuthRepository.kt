package com.example.shoelutionist.repository

import com.example.shoelutionist.model.User

object AuthRepository {

    private val dummyUsername = "Steven Wijaya"
    private val dummyPassword = "123456"

    private var currentUser: User? = null

    fun login(username: String, password: String): Boolean {
        return if (username == dummyUsername && password == dummyPassword) {
            currentUser = User(
                id          = "USR001",
                name        = username,
                email       = "steven@shoelutionist.com",
                memberLevel = "Gold Member",
                totalOrder  = 0
            )
            true
        } else {
            false
        }
    }

    fun getCurrentUser(): User? = currentUser

    fun logout() {
        currentUser = null
    }

    fun isLoggedIn(): Boolean = currentUser != null
}