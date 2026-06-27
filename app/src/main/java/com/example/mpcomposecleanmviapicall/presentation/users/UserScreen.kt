package com.example.mpcomposecleanmviapicall.presentation.users

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.mpcomposecleanmviapicall.domain.model.User
import com.example.mpcomposecleanmviapicall.presentation.navigation.Routes


@Composable
fun UserScreen(
    navController: NavController,
    viewModel: UserViewModel = hiltViewModel(),
){
    val state  by viewModel.state.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.processIntent(UserIntent.LoadUsers)
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 20.dp)
    ){
        when{
            state.isLoading ->{
                CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
            }

            state.error != null ->{
                Text(
                    text = state.error!!
                )
            }

            else ->{
                LazyColumn {
                    items(state.users) {user->
                        UserItem(user,
                            onClick = {
                                navController.navigate(Routes.userDetail(user.id.toString()))
                            })
                    }
                }
            }
        }
    }
}

@Composable
fun UserItem(
    user: User,
    onClick: (User) -> Unit
){
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
            .clickable {
                onClick(user)
            }
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = user.name,
                style = MaterialTheme.typography.titleMedium
            )
            Text(
                text = user.email,
                style = MaterialTheme.typography.labelMedium
            )
        }
    }
}