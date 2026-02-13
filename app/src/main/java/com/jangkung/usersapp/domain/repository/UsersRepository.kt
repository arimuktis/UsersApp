package com.jangkung.usersapp.domain.repository

import com.jangkung.usersapp.domain.model.User
import kotlinx.coroutines.flow.Flow

interface UsersRepository {
    fun getUsers(): Flow<List<User>>
}