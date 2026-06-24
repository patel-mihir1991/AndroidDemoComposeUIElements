package com.example.mpcomposecleanmviapicall.presentation.users


sealed class UserIntent{
    data object LoadUsers: UserIntent()
}