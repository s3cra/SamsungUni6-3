package com.samsung.uni6_3.di

import android.content.Context
import com.samsung.uni6_3.data.local.AuthDataStore
import com.samsung.uni6_3.data.remote.DummyJsonApi
import com.samsung.uni6_3.data.repository.AuthRepositoryImpl
import com.samsung.uni6_3.data.repository.UserRepositoryImpl
import com.samsung.uni6_3.domain.repository.AuthRepository
import com.samsung.uni6_3.domain.repository.UserRepository
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class AppContainer(private val context: Context) {

    private val authDataStore: AuthDataStore by lazy {
        AuthDataStore(context)
    }

    private val loggingInterceptor = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }

    private val okHttpClient = OkHttpClient.Builder()
        .addInterceptor(loggingInterceptor)
        .build()

    private val retrofit = Retrofit.Builder()
        .baseUrl(DummyJsonApi.BASE_URL)
        .client(okHttpClient)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    private val api: DummyJsonApi by lazy {
        retrofit.create(DummyJsonApi::class.java)
    }

    val authRepository: AuthRepository by lazy {
        AuthRepositoryImpl(api, authDataStore)
    }

    val userRepository: UserRepository by lazy {
        UserRepositoryImpl(api, authDataStore)
    }
}
