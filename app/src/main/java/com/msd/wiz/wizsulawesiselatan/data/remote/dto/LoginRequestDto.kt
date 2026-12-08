package com.msd.wiz.wizsulawesiselatan.data.remote.dto

data class LoginRequestDto(
    val data: LoginData
)

data class LoginData(
    val type: String = "logins",
    val attributes: LoginAttributes
)

data class LoginAttributes(
    val email: String,
    val password: String,
    val device_name: String = "postman"
)
