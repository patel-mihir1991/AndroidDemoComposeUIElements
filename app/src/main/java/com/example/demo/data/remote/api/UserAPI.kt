package com.example.demo.data.remote.api

import com.example.demo.data.remote.dto.UserDto
import retrofit2.http.GET

interface UserAPI {

    @GET("users")
    suspend fun getUsers(): List<UserDto>
}