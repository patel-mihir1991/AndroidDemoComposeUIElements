package com.example.mpcomposecleanmviapicall.presentation.users

import com.example.mpcomposecleanmviapicall.domain.model.User

data class UserState(
    val isLoading : Boolean = false,
    val users: List<User> = emptyList(),
    val error: String? = null
)
