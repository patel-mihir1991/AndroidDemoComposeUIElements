package com.example.demo.presentation.ui.user

import com.example.demo.domain.model.User

sealed class UserState {
    data object Loading: UserState()
    data class Success(val userList: List<User>): UserState()
    data class Error(val message: String): UserState()
}