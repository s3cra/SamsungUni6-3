package com.samsung.uni6_3.data.repository

import com.samsung.uni6_3.data.local.AuthDataStore
import com.samsung.uni6_3.data.remote.DummyJsonApi
import com.samsung.uni6_3.data.remote.dto.LoginRequest
import com.samsung.uni6_3.domain.repository.AuthRepository
import com.samsung.uni6_3.domain.util.Resource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import retrofit2.HttpException
import java.io.IOException

class AuthRepositoryImpl(
    private val api: DummyJsonApi,
    private val authDataStore: AuthDataStore
) : AuthRepository {

    override fun login(username: String, password: String): Flow<Resource<Unit>> = flow {
        emit(Resource.Loading())
        try {
            val response = api.login(LoginRequest(username, password))
            authDataStore.saveToken(response.token)
            emit(Resource.Success(Unit))
        } catch (e: HttpException) {
            if (e.code() == 400 || e.code() == 401) {
                emit(Resource.Error("Invalid credentials"))
            } else {
                emit(Resource.Error(e.message ?: "An unexpected error occurred"))
            }
        } catch (e: IOException) {
            emit(Resource.Error("Couldn't reach server. Check your internet connection."))
        } catch (e: Exception) {
            emit(Resource.Error(e.message ?: "An unexpected error occurred"))
        }
    }

    override fun logout(): Flow<Resource<Unit>> = flow {
        emit(Resource.Loading())
        try {
            authDataStore.clearToken()
            emit(Resource.Success(Unit))
        } catch (e: Exception) {
            emit(Resource.Error(e.message ?: "An error occurred while logging out"))
        }
    }

    override fun getAuthToken(): Flow<String?> {
        return authDataStore.authToken
    }
}
