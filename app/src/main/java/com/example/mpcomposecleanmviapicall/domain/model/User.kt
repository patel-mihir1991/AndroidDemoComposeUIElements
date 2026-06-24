package com.example.mpcomposecleanmviapicall.domain.model

import android.provider.ContactsContract.CommonDataKinds.Email

data class User(
    val id: Int,
    val name: String,
    val email: String
)
