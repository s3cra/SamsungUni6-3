package com.samsung.uni6_3.data.remote.dto

import com.samsung.uni6_3.domain.model.User

data class UserDto(
    val id: Int,
    val firstName: String,
    val lastName: String,
    val username: String,
    val email: String,
    val image: String
) {
    fun toUser(): User {
        return User(
            id = id,
            firstName = firstName,
            lastName = lastName,
            username = username,
            email = email,
            image = image
        )
    }
}
