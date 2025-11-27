// UserDto.kt
package com.tuapp.data.remote.dto

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class UserDto(
    @Json(name = "idUser") val idUser: Int?,
    @Json(name = "userName") val userName: String,
    @Json(name = "email") val email: String,
    @Json(name = "password") val password: String? = null
)

// LoginRequestDto.kt
@JsonClass(generateAdapter = true)
data class LoginRequestDto(
    @Json(name = "email") val email: String,
    @Json(name = "password") val password: String
)
