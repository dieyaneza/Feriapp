package com.example.feriapp.repository

import com.example.feriapp.model.User

class UserRepository {
    private val users = mutableListOf<User>()

    fun addUser(user: User): Boolean {
        return if (users.any { it.email == user.email }) {
            false
        } else {
            users.add(user)
            true
        }
    }

    fun getUserByEmail(email: String): User? {
        return users.find { it.email == email }
    }

    fun validateUser(email: String, password: String): Boolean {
        val user = getUserByEmail(email)
        return user?.password == password
    }

    fun emailExists(email: String): Boolean {
        return users.any { it.email == email }
    }
}