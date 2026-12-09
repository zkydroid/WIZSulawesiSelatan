package com.msd.wiz.wizsulawesiselatan.data.remote.dto

import com.google.gson.annotations.SerializedName

data class LoginRequestDto(
    @SerializedName("data")
    val data: LoginData
)

data class LoginData(
    @SerializedName("type")
    val type: String = "logins",
    @SerializedName("attributes")
    val attributes: LoginAttributes
)

data class LoginAttributes(
    @SerializedName("email")
    val email: String,
    @SerializedName("password")
    val password: String,
    @SerializedName("device_name")
    val deviceName: String = "android"
)
