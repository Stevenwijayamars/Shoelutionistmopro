package com.example.shoelutionist

data class Order(
    val id: String,
    val shoeName: String,
    val service: String,
    val status: String,
    val price: Int,
    val date: String = "",
    val notes: String = ""
)