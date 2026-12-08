package com.samsung.uni6_3.domain.repository

import com.samsung.uni6_3.domain.util.Resource
import kotlinx.coroutines.flow.Flow

interface AuthRepository {
    fun login(username: String, password: String): Flow<Resource<Unit>>
    fun logout(): Flow<Resource<Unit>>
    fun getAuthToken(): Flow<String?>
}
