package com.tuapp.data.remote

import com.tuapp.data.remote.dto.LoginRequestDto
import com.tuapp.data.remote.dto.UserDto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface AuthApiService {

    @POST("api/users/register")
    suspend fun register(
        @Body user: UserDto
    ): Response<UserDto>

    @POST("api/users/login")
    suspend fun login(
        @Body body: LoginRequestDto
    ): Response<UserDto>
}
