package com.example.demo.presentation.ui.user

import androidx.compose.ui.test.assertCountEquals
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onAllNodesWithTag
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performScrollToNode
import com.example.demo.domain.model.User
import org.junit.Rule
import org.junit.Test

class UserScreenKtTest{

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun test_loadState_shouldDisplayProgress(){
        composeTestRule.setContent {
            UserScreenContent(
                state = UserState.Loading
            )
        }

        composeTestRule
            .onNodeWithTag("progress_bar")
            .assertExists()
            .assertIsDisplayed()
    }

    @Test
    fun test_errorState_shouldDisplayError(){
        composeTestRule.setContent {

            UserScreenContent(
                state = UserState.Error("Something went wrong")
            )

        }

        composeTestRule
            .onNodeWithTag("error_text")
            .assertExists()

        composeTestRule
            .onNodeWithText("Something went wrong")
            .assertExists()
    }

    @Test
    fun test_successState(){
        val userList = listOf(
            User(
                id = 1,
                name = "Mihir",
                email = "mihir@gmail.com"
            )
        )
        composeTestRule.setContent {
            UserScreenContent(
                state = UserState.Success(userList)
            )
        }

        composeTestRule.onNodeWithTag("user_list").assertExists()

        composeTestRule
            .onNodeWithText("Mihir")
            .assertExists()

        composeTestRule
            .onNodeWithText("mihir@gmail.com")
            .assertExists()
    }

    @Test
    fun test_successStateCount(){
        val userList = listOf(
            User(
                id = 1,
                name = "Mihir",
                email = "mihir@gmail.com"
            ),
            User(
                id = 2,
                name = "Mihir2",
                email = "mihir2@gmail.com"
            ),
            User(
                id = 1,
                name = "Mihi3",
                email = "mihir3@gmail.com"
            )
        )
        composeTestRule.setContent {
            UserScreenContent(
                state = UserState.Success(userList)
            )
        }

        composeTestRule
            .onAllNodesWithTag("user_card")
            .assertCountEquals(3)
    }

    @Test
    fun test_successStateScroll(){
        val userList = (1..100).map {
            User(
                id = it,
                name = "User $it",
                email = "user$it@gmail.com"
            )
        }
        composeTestRule.setContent {
            UserScreenContent(
                state = UserState.Success(userList)
            )
        }

        composeTestRule
            .onNodeWithTag("user_list")
            .performScrollToNode(
                hasText("User 70")
            )
        composeTestRule
            .onNodeWithText("User 70")
            .assertIsDisplayed()
    }
}