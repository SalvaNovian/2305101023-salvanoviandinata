package com.example.mywebserviceapp

data class ApiResponse(
    val message: String,
    val data: List<String>? = null,
    val error: String? = null
)
