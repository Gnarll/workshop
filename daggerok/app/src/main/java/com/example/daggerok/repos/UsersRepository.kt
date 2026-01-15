package com.example.daggerok.repos

import com.example.daggerok.models.User

interface UsersRepository {
    fun getUsers(): List<User>
}

class UsersRepositoryImpl : UsersRepository {
    override fun getUsers(): List<User> = listOf(
        User("Pepe", 54),
        User("Labubu", 24)
    )
}