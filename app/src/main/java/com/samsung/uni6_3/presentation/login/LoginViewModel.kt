package com.samsung.uni6_3.presentation.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.samsung.uni6_3.domain.repository.AuthRepository
import com.samsung.uni6_3.domain.util.Resource
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach

class LoginViewModel(
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _state = MutableStateFlow(LoginState())
    val state: StateFlow<LoginState> = _state.asStateFlow()

    fun login(username: String, password: String) {
        authRepository.login(username, password).onEach { result ->
            when (result) {
                is Resource.Loading -> {
                    _state.value = LoginState(isLoading = true)
                }
                is Resource.Success -> {
                    _state.value = LoginState(isSuccess = true)
                }
                is Resource.Error -> {
                    _state.value = LoginState(error = result.message)
                }
            }
        }.launchIn(viewModelScope)
    }

    fun resetState() {
        _state.value = LoginState()
    }
}
