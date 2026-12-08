package com.samsung.uni6_3.data.repository

import com.samsung.uni6_3.data.local.AuthDataStore
import com.samsung.uni6_3.data.remote.DummyJsonApi
import com.samsung.uni6_3.domain.model.User
import com.samsung.uni6_3.domain.repository.UserRepository
import com.samsung.uni6_3.domain.util.Resource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.flow
import retrofit2.HttpException
import java.io.IOException

class UserRepositoryImpl(
    private val api: DummyJsonApi,
    private val authDataStore: AuthDataStore
) : UserRepository {

    override fun getUsers(): Flow<Resource<List<User>>> = flow {
        emit(Resource.Loading())
        try {
            val token = authDataStore.authToken.firstOrNull()
            if (token == null) {
                emit(Resource.Error("Token is missing"))
                return@flow
            }
            val response = api.getUsers("Bearer $token")
            emit(Resource.Success(response.users.map { it.toUser() }))
        } catch (e: HttpException) {
            emit(Resource.Error(e.message ?: "An unexpected error occurred"))
        } catch (e: IOException) {
            emit(Resource.Error("Couldn't reach server. Check your internet connection."))
        } catch (e: Exception) {
            emit(Resource.Error(e.message ?: "An unexpected error occurred"))
        }
    }

    override fun getUserById(id: Int): Flow<Resource<User>> = flow {
        emit(Resource.Loading())
        try {
            val token = authDataStore.authToken.firstOrNull()
            if (token == null) {
                emit(Resource.Error("Token is missing"))
                return@flow
            }
            val response = api.getUserById("Bearer $token", id)
            emit(Resource.Success(response.toUser()))
        } catch (e: HttpException) {
            emit(Resource.Error(e.message ?: "An unexpected error occurred"))
        } catch (e: IOException) {
            emit(Resource.Error("Couldn't reach server. Check your internet connection."))
        } catch (e: Exception) {
            emit(Resource.Error(e.message ?: "An unexpected error occurred"))
        }
    }
}
