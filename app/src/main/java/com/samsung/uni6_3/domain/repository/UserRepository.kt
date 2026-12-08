package com.samsung.uni6_3.domain.repository

import com.samsung.uni6_3.domain.model.User
import com.samsung.uni6_3.domain.util.Resource
import kotlinx.coroutines.flow.Flow

interface UserRepository {
    fun getUsers(): Flow<Resource<List<User>>>
    fun getUserById(id: Int): Flow<Resource<User>>
}
