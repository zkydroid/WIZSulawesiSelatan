package com.msd.wiz.wizsulawesiselatan.data.remote

import com.msd.wiz.wizsulawesiselatan.data.remote.dto.AmilProfileResponseDto
import com.msd.wiz.wizsulawesiselatan.data.remote.dto.LoginRequestDto
import com.msd.wiz.wizsulawesiselatan.data.remote.dto.LoginResponseDto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST

interface WizApiService {

    @POST("api/logins")
    suspend fun login(
        @Body request: LoginRequestDto
    ): Response<LoginResponseDto>

    @GET("api/amils/profile")
    suspend fun getAmilProfile(
        @Header("Authorization") token: String
    ): Response<AmilProfileResponseDto>

    companion object {
        const val BASE_URL = "http://103.155.224.225:26076/"
    }
}
