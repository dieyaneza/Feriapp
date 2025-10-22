package com.example.feriapp.model

data class User(
    val email: String,
    val password: String,
    val firstName: String = "",
    val lastName: String = "",
    val birthDate: String = "",
    val gender: String = ""
)