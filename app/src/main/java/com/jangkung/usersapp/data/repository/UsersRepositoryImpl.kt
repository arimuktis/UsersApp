package com.jangkung.usersapp.data.repository

import com.jangkung.usersapp.data.mapper.toDomain
import com.jangkung.usersapp.data.remote.ApiService
import com.jangkung.usersapp.domain.model.User
import com.jangkung.usersapp.domain.repository.UsersRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject


class UsersRepositoryImpl @Inject constructor(
    private val apiService: ApiService
) : UsersRepository {

    override fun getUsers(): Flow<List<User>> = flow {
        val response = apiService.getUsers()
        emit(response.map { it.toDomain() })
    }
}