package com.jangkung.usersapp.presentation.users

import com.jangkung.usersapp.domain.model.User

sealed class UsersUiState {

    object Loading : UsersUiState()

    data class Success(
        val users: List<User>
    ) : UsersUiState()

    data class Error(
        val message: String
    ) : UsersUiState()
}
