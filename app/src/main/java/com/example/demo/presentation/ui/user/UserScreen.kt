package com.example.demo.presentation.ui.user

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.demo.domain.model.User
import com.example.demo.presentation.viewmodel.UserViewModel

@Composable
fun UserScreen(
    userViewModel: UserViewModel = hiltViewModel()
){
    val state by userViewModel.state.collectAsState()

    UserScreenContent(
        state = state
    )
}

@Composable
fun UserScreenContent(state: UserState) {
    Scaffold { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ){
            when(state){
                is UserState.Error -> {
                    Text(
                        text = state.message,
                        Modifier.testTag("error_text")
                    )
                }
                UserState.Loading -> {
                    CircularProgressIndicator(
                        modifier = Modifier.testTag("progress_bar").align(Alignment.Center)
                    )
                }
                is UserState.Success ->{
                    LazyColumn(
                        modifier = Modifier.testTag("user_list")
                    ) {
                        items(state.userList){user->
                            UserItem(
                                user = user
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun UserItem(user: User) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(8.dp).testTag("user_card")
    ) {
        Column(
            modifier = Modifier.padding(8.dp)
        ) {
            Text(
                text = user.name
            )

            Text(
                text = user.email
            )
        }
    }
}
