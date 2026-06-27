package com.example.mpcomposecleanmviapicall.presentation.navigation

object Routes {
    const val USER_LIST = "userList"
    const val USER_DETAIL = "userDetail"

    fun userDetail(userId : String): String{
        return "$USER_DETAIL/$userId"
    }
}