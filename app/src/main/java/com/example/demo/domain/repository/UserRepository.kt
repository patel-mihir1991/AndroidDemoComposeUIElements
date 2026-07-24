package com.example.demo.domain.repository

import com.example.demo.domain.model.User

interface UserRepository {
    suspend fun getUsers(): List<User>
}