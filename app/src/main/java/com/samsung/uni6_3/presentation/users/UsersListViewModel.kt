package com.samsung.uni6_3.presentation.users

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.samsung.uni6_3.domain.repository.AuthRepository
import com.samsung.uni6_3.domain.repository.UserRepository
import com.samsung.uni6_3.domain.util.Resource
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach

class UsersListViewModel(
    private val userRepository: UserRepository,
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _state = MutableStateFlow(UsersListState())
    val state: StateFlow<UsersListState> = _state.asStateFlow()

    private val _logoutState = MutableStateFlow<Boolean>(false)
    val logoutState: StateFlow<Boolean> = _logoutState.asStateFlow()

    init {
        getUsers()
    }

    fun getUsers() {
        userRepository.getUsers().onEach { result ->
            when (result) {
                is Resource.Loading -> {
                    _state.value = UsersListState(isLoading = true)
                }
                is Resource.Success -> {
                    _state.value = UsersListState(users = result.data ?: emptyList())
                }
                is Resource.Error -> {
                    _state.value = UsersListState(error = result.message)
                }
            }
        }.launchIn(viewModelScope)
    }

    fun logout() {
        authRepository.logout().onEach { result ->
            if (result is Resource.Success) {
                _logoutState.value = true
            }
        }.launchIn(viewModelScope)
    }
}
