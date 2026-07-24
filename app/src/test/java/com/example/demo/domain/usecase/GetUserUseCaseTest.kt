package com.example.demo.domain.usecase

import com.example.demo.domain.model.User
import com.example.demo.domain.repository.UserRepository
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.confirmVerified
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test

class GetUserUseCaseTest{
    private lateinit var getUserUseCase: GetUserUseCase
    private val mockkUserRepository: UserRepository = mockk()

    @Before
    fun setUp(){
        getUserUseCase = GetUserUseCase(mockkUserRepository)
    }

    @Test
    fun  test_success_shouldLoadList() = runTest {
        val userList = listOf(
            User(
                id = 1,
                name = "Mihir",
                email = "mihir@gmail.com"
            )
        )

        coEvery {
            mockkUserRepository.getUsers()
        } returns userList

        val result = getUserUseCase.getUsers()
        assertNotNull(result)
        assertTrue(result.isNotEmpty())
        assertEquals(1, result.size)

        coVerify { mockkUserRepository.getUsers() }

        confirmVerified(mockkUserRepository)
    }

    @Test
    fun  test_success_shouldEmptyList() = runTest {
        coEvery {
            mockkUserRepository.getUsers()
        } returns emptyList()

        val result = getUserUseCase.getUsers()
        assertNotNull(result)
        assertTrue(result.isEmpty())
        assertEquals(0, result.size)

        coVerify { mockkUserRepository.getUsers() }

        confirmVerified(mockkUserRepository)
    }

    @Test
    fun  test_error_shouldReceiveException() = runTest {
        coEvery {
            mockkUserRepository.getUsers()
        } throws Exception("Server error")

        try {
            val result = getUserUseCase.getUsers()
            fail("Should receive exception")
        }catch (e: Exception){
            assertTrue(true)
            assertEquals("Server error", e.message)
        }



        coVerify { mockkUserRepository.getUsers() }

        confirmVerified(mockkUserRepository)
    }
}