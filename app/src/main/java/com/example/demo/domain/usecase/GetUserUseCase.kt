package com.example.demo.domain.usecase

import com.example.demo.domain.model.User
import com.example.demo.domain.repository.UserRepository
import javax.inject.Inject

class GetUserUseCase @Inject constructor(
    private val userRepository: UserRepository
) {
    suspend fun getUsers(): List<User>{
        return userRepository.getUsers()
    }
}