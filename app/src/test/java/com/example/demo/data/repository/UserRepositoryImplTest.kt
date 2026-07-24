package com.example.demo.data.repository

import com.example.demo.data.remote.api.UserAPI
import com.example.demo.data.remote.dto.UserDto
import com.example.demo.domain.model.User
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.confirmVerified
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test

class UserRepositoryImplTest{
    private lateinit var userRepositoryImpl: UserRepositoryImpl
    private val mockkUserAPI: UserAPI = mockk()

    @Before
    fun setUp(){
        userRepositoryImpl = UserRepositoryImpl(mockkUserAPI)
    }


    @Test
    fun  test_success_shouldLoadList() = runTest {
        val userList = listOf(
            UserDto(
                id = 1,
                name = "Mihir",
                email = "mihir@gmail.com"
            )
        )

        coEvery {
            mockkUserAPI.getUsers()
        } returns userList

        val result = userRepositoryImpl.getUsers()
        assertNotNull(result)
        assertTrue(result.isNotEmpty())
        assertEquals(1, result.size)

        coVerify { mockkUserAPI.getUsers() }

        confirmVerified(mockkUserAPI)
    }

    @Test
    fun  test_success_shouldEmptyList() = runTest {
        coEvery {
            mockkUserAPI.getUsers()
        } returns emptyList()

        val result = userRepositoryImpl.getUsers()
        assertNotNull(result)
        assertTrue(result.isEmpty())
        assertEquals(0, result.size)

        coVerify { mockkUserAPI.getUsers() }

        confirmVerified(mockkUserAPI)
    }

    @Test
    fun  test_error_shouldReceiveException() = runTest {
        coEvery {
            mockkUserAPI.getUsers()
        } throws Exception("Server error")

        try {
            val result = userRepositoryImpl.getUsers()
            fail("Should receive exception")
        }catch (e: Exception){
            assertTrue(true)
            assertEquals("Server error", e.message)
        }



        coVerify { mockkUserAPI.getUsers() }

        confirmVerified(mockkUserAPI)
    }
}