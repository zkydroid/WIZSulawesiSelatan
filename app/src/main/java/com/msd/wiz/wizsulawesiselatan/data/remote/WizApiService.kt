package com.msd.wiz.wizsulawesiselatan.data.remote

import com.msd.wiz.wizsulawesiselatan.data.remote.dto.AmilListResponseDto
import com.msd.wiz.wizsulawesiselatan.data.remote.dto.AmilProfileResponseDto
import com.msd.wiz.wizsulawesiselatan.data.remote.dto.AuthMeResponseDto
import com.msd.wiz.wizsulawesiselatan.data.remote.dto.LoginRequestDto
import com.msd.wiz.wizsulawesiselatan.data.remote.dto.LoginResponseDto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST
import retrofit2.http.Path

interface WizApiService {

    @POST("api/v1/auth/login")
    suspend fun login(
        @Body request: LoginRequestDto
    ): Response<LoginResponseDto>

    @GET("api/v1/auth/me")
    suspend fun getCurrentUser(
        @Header("Authorization") authorization: String? = null
    ): Response<AuthMeResponseDto>

    @DELETE("api/v1/auth/logout")
    suspend fun logout(
        @Header("Authorization") authorization: String? = null
    ): Response<Unit>

    @GET("api/v1/amils")
    suspend fun getAmils(
        @Header("Authorization") authorization: String? = null
    ): Response<AmilListResponseDto>

    @GET("api/v1/amils/{id}")
    suspend fun getAmilProfile(
        @Path("id") amilId: String,
        @Header("Authorization") authorization: String? = null
    ): Response<AmilProfileResponseDto>

    companion object {
        const val BASE_URL = "http://103.155.224.225:26076/"
        const val JSON_API_MEDIA_TYPE = "application/vnd.api+json"
    }
}
