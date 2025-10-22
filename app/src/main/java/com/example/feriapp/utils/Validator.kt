package com.example.feriapp.utils

import android.util.Patterns

object Validator {
    fun isValidEmail(email: String): Boolean {
        return Patterns.EMAIL_ADDRESS.matcher(email).matches()
    }

    fun isValidPassword(password: String): Boolean {
        return password.length >= 6
    }

    fun isValidName(name: String): Boolean {
        return name.isNotBlank() && name.length >= 2
    }

    fun isValidBirthDate(birthDate: String): Boolean {
        return birthDate.isNotBlank()
    }
}