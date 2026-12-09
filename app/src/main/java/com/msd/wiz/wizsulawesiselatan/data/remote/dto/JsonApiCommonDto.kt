package com.msd.wiz.wizsulawesiselatan.data.remote.dto

import com.google.gson.annotations.SerializedName

data class JsonApiVersion(
    @SerializedName("version")
    val version: String
)

data class PaginationMetaDto(
    @SerializedName("total")
    val total: Int? = null
)

data class JsonApiErrorResponseDto(
    @SerializedName("errors")
    val errors: List<JsonApiErrorDto>? = null,
    @SerializedName("message")
    val message: String? = null
)

data class JsonApiErrorDto(
    @SerializedName("status")
    val status: String? = null,
    @SerializedName("code")
    val code: String? = null,
    @SerializedName("title")
    val title: String? = null,
    @SerializedName("detail")
    val detail: String? = null,
    @SerializedName("source")
    val source: JsonApiErrorSourceDto? = null
)

data class JsonApiErrorSourceDto(
    @SerializedName("pointer")
    val pointer: String? = null,
    @SerializedName("parameter")
    val parameter: String? = null
)
