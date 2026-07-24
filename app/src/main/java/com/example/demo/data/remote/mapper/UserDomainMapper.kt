package com.example.demo.data.remote.mapper

import com.example.demo.data.remote.dto.UserDto
import com.example.demo.domain.model.User

fun UserDto.toDomain(): User {
    return User(
        id = id,
        name = name,
        email = email
    )
}