package com.jangkung.usersapp.data.mapper

import com.jangkung.usersapp.data.remote.dto.UserDto
import com.jangkung.usersapp.domain.model.User

fun UserDto.toDomain(): User {
    return User(
        id = id,
        name = name,
        email = email
    )
}