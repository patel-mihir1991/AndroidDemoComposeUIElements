package com.example.demo.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.demo.domain.usecase.GetUserUseCase
import com.example.demo.presentation.ui.user.UserState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class UserViewModel@Inject constructor(
    private val getUserUseCase: GetUserUseCase
):ViewModel() {

    private val _state = MutableStateFlow<UserState>(UserState.Loading)
    val state: StateFlow<UserState> = _state.asStateFlow()

    init {
        loadUser()
    }

    private fun loadUser(){
        viewModelScope.launch {
            _state.value = UserState.Loading
            try {
                _state.value = UserState.Success(userList = getUserUseCase.getUsers())
            }catch (e: Exception){
                _state.value = UserState.Error(message = e.message ?: "Unknown Error")
            }
        }
    }
}