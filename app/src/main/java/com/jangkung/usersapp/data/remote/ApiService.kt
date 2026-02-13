package com.jangkung.usersapp.data.remote

import com.jangkung.usersapp.data.remote.dto.UserDto
import retrofit2.http.GET

interface ApiService {

    @GET("users")
    suspend fun getUsers(): List<UserDto>
}
