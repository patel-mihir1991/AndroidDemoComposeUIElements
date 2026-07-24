package com.example.demo.di

import com.example.demo.data.repository.UserRepositoryImpl
import org.junit.Assert.*
import org.junit.Test

class NetworkModuleTest{

    @Test
    fun testRetrofit(){
        val retrofit = NetworkModule.provideRetrofit()
        assertNotNull(retrofit)
        assertEquals(
            "https://jsonplaceholder.typicode.com/",
            retrofit.baseUrl().toString()
        )
    }

    @Test
    fun testUserAPI(){
        val retrofit = NetworkModule.provideRetrofit()
        val userAPI = NetworkModule.provideUserAPI(retrofit)
        assertNotNull(userAPI)
    }

    @Test
    fun testUserRepository(){
        val retrofit = NetworkModule.provideRetrofit()
        val userAPI = NetworkModule.provideUserAPI(retrofit)
        val userRepository = NetworkModule.provideUserRepository(userAPI)
        assertNotNull(userRepository)
        assertTrue(userRepository is UserRepositoryImpl)
    }
}