package com.example.demo.data.repository

import com.example.demo.data.remote.api.UserAPI
import com.example.demo.data.remote.mapper.toDomain
import com.example.demo.domain.model.User
import com.example.demo.domain.repository.UserRepository
import javax.inject.Inject

class UserRepositoryImpl@Inject constructor(
    private val userAPI: UserAPI,
): UserRepository {
    override suspend fun getUsers(): List<User> {
        return userAPI.getUsers().map {
            it.toDomain()
        }
    }
}