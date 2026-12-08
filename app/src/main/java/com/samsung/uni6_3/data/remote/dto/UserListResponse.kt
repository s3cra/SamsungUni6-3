package com.samsung.uni6_3.data.remote.dto

data class UserListResponse(
    val users: List<UserDto>,
    val total: Int,
    val skip: Int,
    val limit: Int
)
