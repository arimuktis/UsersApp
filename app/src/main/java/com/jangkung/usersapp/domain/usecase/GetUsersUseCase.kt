package com.jangkung.usersapp.domain.usecase

import com.jangkung.usersapp.domain.model.User
import com.jangkung.usersapp.domain.repository.UsersRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetUsersUseCase @Inject constructor(
    private val repository: UsersRepository
) {

    operator fun invoke(): Flow<List<User>> {
        return repository.getUsers()
    }
}