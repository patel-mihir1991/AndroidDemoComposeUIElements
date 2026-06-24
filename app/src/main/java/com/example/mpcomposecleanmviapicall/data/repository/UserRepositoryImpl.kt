package com.example.mpcomposecleanmviapicall.data.repository

import com.example.mpcomposecleanmviapicall.domain.model.User
import com.example.mpcomposecleanmviapicall.domain.repository.UserRepository
import javax.inject.Inject

class UserRepositoryImpl @Inject constructor(
    private val userApi: UserApi
) : UserRepository{
    override suspend fun getUsers(): List<User> {
        return userApi.getUsers()
    }
}