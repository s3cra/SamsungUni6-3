package com.samsung.uni6_3.data.remote

import com.samsung.uni6_3.data.remote.dto.LoginRequest
import com.samsung.uni6_3.data.remote.dto.LoginResponse
import com.samsung.uni6_3.data.remote.dto.UserDto
import com.samsung.uni6_3.data.remote.dto.UserListResponse
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST
import retrofit2.http.Path

interface DummyJsonApi {

    @POST("auth/login")
    suspend fun login(@Body request: LoginRequest): LoginResponse

    @GET("users")
    suspend fun getUsers(@Header("Authorization") token: String): UserListResponse

    @GET("users/{id}")
    suspend fun getUserById(
        @Header("Authorization") token: String,
        @Path("id") id: Int
    ): UserDto

    companion object {
        const val BASE_URL = "https://dummyjson.com/"
    }
}
