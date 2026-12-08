package com.samsung.uni6_3.presentation.user_detail

import com.samsung.uni6_3.domain.model.User

data class UserDetailState(
    val isLoading: Boolean = false,
    val user: User? = null,
    val error: String? = null
)
