package com.msd.wiz.wizsulawesiselatan.data.remote.dto

import com.google.gson.annotations.SerializedName

data class LoginResponseDto(
    @SerializedName("jsonapi")
    val jsonapi: JsonApiVersion? = null,
    @SerializedName("data")
    val data: UserData
)

data class AuthMeResponseDto(
    @SerializedName("jsonapi")
    val jsonapi: JsonApiVersion? = null,
    @SerializedName("data")
    val data: UserData
)

data class UserData(
    @SerializedName("type")
    val type: String,
    @SerializedName("id")
    val id: String,
    @SerializedName("attributes")
    val attributes: UserAttributes,
    @SerializedName("meta")
    val meta: UserMeta? = null
)

data class UserAttributes(
    @SerializedName("name")
    val name: String,
    @SerializedName("email")
    val email: String,
    @SerializedName("roles")
    val roles: List<String>? = emptyList(),
    @SerializedName("access_scope_codes")
    val accessScopeCodes: List<String>? = emptyList()
)

data class UserMeta(
    @SerializedName("token")
    val token: String,
    @SerializedName("token_type")
    val tokenType: String
)
