package com.msd.wiz.wizsulawesiselatan.data.remote.dto

data class LoginResponseDto(
    val jsonapi: JsonApiVersion?,
    val data: UserData
)

data class JsonApiVersion(
    val version: String
)

data class UserData(
    val type: String,
    val id: String,
    val attributes: UserAttributes,
    val meta: UserMeta
)

data class UserAttributes(
    val name: String,
    val email: String,
    val roles: List<String>?,
    val access_scope_codes: List<String>?
)

data class UserMeta(
    val token: String,
    val token_type: String
)
