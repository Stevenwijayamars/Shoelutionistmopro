package com.example.shoelutionist.model

data class User(
    val id: String = "",
    val name: String = "Steven Wijaya",
    val email: String = "steven@shoelutionist.com",
    val memberLevel: String = "Gold Member",
    val totalOrder: Int = 0
)