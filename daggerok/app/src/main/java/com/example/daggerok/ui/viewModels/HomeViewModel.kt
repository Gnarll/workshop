package com.example.daggerok.ui.viewModels

import androidx.lifecycle.ViewModel
import com.example.daggerok.models.User
import com.example.daggerok.repos.UsersRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class HomeViewModel(private val usersRepository: UsersRepository) : ViewModel() {

    private val _users: MutableStateFlow<List<User>> = MutableStateFlow(listOf())
    val users: StateFlow<List<User>> = _users.asStateFlow()

    fun fetchUsers() {
        _users.value = usersRepository.getUsers()
    }
}