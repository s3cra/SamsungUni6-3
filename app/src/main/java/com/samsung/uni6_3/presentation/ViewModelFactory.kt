package com.samsung.uni6_3.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.samsung.uni6_3.domain.repository.AuthRepository
import com.samsung.uni6_3.domain.repository.UserRepository
import com.samsung.uni6_3.presentation.login.LoginViewModel
import com.samsung.uni6_3.presentation.user_detail.UserDetailViewModel
import com.samsung.uni6_3.presentation.users.UsersListViewModel

class ViewModelFactory(
    private val authRepository: AuthRepository,
    private val userRepository: UserRepository
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(LoginViewModel::class.java)) {
            return LoginViewModel(authRepository) as T
        }
        if (modelClass.isAssignableFrom(UsersListViewModel::class.java)) {
            return UsersListViewModel(userRepository, authRepository) as T
        }
        if (modelClass.isAssignableFrom(UserDetailViewModel::class.java)) {
            return UserDetailViewModel(userRepository, authRepository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
