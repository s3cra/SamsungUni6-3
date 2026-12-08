package com.samsung.uni6_3.presentation.user_detail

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
import kotlinx.coroutines.launch

class UserDetailViewModel(
    private val userRepository: UserRepository,
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _state = MutableStateFlow(UserDetailState())
    val state: StateFlow<UserDetailState> = _state.asStateFlow()

    fun getUser(id: Int) {
        userRepository.getUserById(id).onEach { result ->
            when (result) {
                is Resource.Loading -> {
                    _state.value = UserDetailState(isLoading = true)
                }
                is Resource.Success -> {
                    _state.value = UserDetailState(user = result.data)
                }
                is Resource.Error -> {
                    _state.value = UserDetailState(error = result.message)
                }
            }
        }.launchIn(viewModelScope)
    }
}
