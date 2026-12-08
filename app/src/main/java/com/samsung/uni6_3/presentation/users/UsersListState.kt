package com.samsung.uni6_3.presentation.users

import com.samsung.uni6_3.domain.model.User

data class UsersListState(
    val isLoading: Boolean = false,
    val users: List<User> = emptyList(),
    val error: String? = null
)
