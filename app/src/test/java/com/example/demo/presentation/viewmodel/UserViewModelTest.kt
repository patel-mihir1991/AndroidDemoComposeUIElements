package com.example.demo.presentation.viewmodel

import com.example.demo.MainDispatcherRules
import com.example.demo.domain.model.User
import com.example.demo.domain.usecase.GetUserUseCase
import com.example.demo.presentation.ui.user.UserState
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.confirmVerified
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Rule
import org.junit.Test

class UserViewModelTest{

    @get:Rule
    val dispatcherRules = MainDispatcherRules()

    private lateinit var viewModel: UserViewModel
    private val mockGetUserUseCase: GetUserUseCase = mockk()

    @OptIn(ExperimentalCoroutinesApi::class)
    @Test
    fun test_state_load() = runTest{
        val list = listOf(
            User(
                id = 1,
                name = "Mihir",
                email = "mihir@gmail.com"
            )
        )

        coEvery {
            mockGetUserUseCase.getUsers()
        } returns list

        viewModel = UserViewModel(mockGetUserUseCase)
        advanceUntilIdle()

        val resultState = viewModel.state.value

        assertTrue(resultState is UserState.Success)
        assertEquals(list,(resultState as UserState.Success).userList)
        coVerify {
            mockGetUserUseCase.getUsers()
        }
        confirmVerified(mockGetUserUseCase)
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    @Test
    fun test_state_error() = runTest{
        coEvery {
            mockGetUserUseCase.getUsers()
        }throws RuntimeException("Network Error")

        viewModel = UserViewModel(mockGetUserUseCase)
        advanceUntilIdle()

        val resultState = viewModel.state.value

        assertTrue(resultState is UserState.Error)
        assertEquals("Network Error", (resultState as UserState.Error).message)
        coVerify {
            mockGetUserUseCase.getUsers()
        }
        confirmVerified(mockGetUserUseCase)
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    @Test
    fun test_state_emptyList() = runTest{
        coEvery {
            mockGetUserUseCase.getUsers()
        } returns emptyList()

        viewModel = UserViewModel(mockGetUserUseCase)
        advanceUntilIdle()

        val resultState = viewModel.state.value

        assertTrue(resultState is UserState.Success)
        assertTrue((resultState as UserState.Success).userList.isEmpty())

        coVerify {
            mockGetUserUseCase.getUsers()
        }
        confirmVerified(mockGetUserUseCase)
    }
}