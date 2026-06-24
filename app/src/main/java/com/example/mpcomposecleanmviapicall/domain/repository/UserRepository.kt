package com.example.mpcomposecleanmviapicall.domain.repository

import com.example.mpcomposecleanmviapicall.domain.model.User

interface UserRepository {
    suspend fun getUsers(): List<User>
}