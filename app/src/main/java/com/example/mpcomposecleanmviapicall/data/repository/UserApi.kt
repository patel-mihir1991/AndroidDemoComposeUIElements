package com.example.mpcomposecleanmviapicall.data.repository

import com.example.mpcomposecleanmviapicall.domain.model.User
import retrofit2.http.GET

interface UserApi {

    @GET("users")
    suspend fun getUsers(): List<User>
}