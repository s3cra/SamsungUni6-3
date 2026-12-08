package com.samsung.uni6_3.data.remote.dto

data class LoginRequest(
    val username: String,
    val password: String,
    val expiresInMins: Int = 60
)
