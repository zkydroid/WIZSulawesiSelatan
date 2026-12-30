package com.msd.wiz.wizsulawesiselatan.data.remote

import com.msd.wiz.wizsulawesiselatan.data.remote.dto.AmilListResponseDto
import com.msd.wiz.wizsulawesiselatan.data.remote.dto.AmilProfileResponseDto
import com.msd.wiz.wizsulawesiselatan.data.remote.dto.AsnafListResponseDto
import com.msd.wiz.wizsulawesiselatan.data.remote.dto.AuthMeResponseDto
import com.msd.wiz.wizsulawesiselatan.data.remote.dto.DonaturListResponseDto
import com.msd.wiz.wizsulawesiselatan.data.remote.dto.DonaturTypeListResponseDto
import com.msd.wiz.wizsulawesiselatan.data.remote.dto.LoginRequestDto
import com.msd.wiz.wizsulawesiselatan.data.remote.dto.LoginResponseDto
import com.msd.wiz.wizsulawesiselatan.data.remote.dto.MustahikListResponseDto
import com.msd.wiz.wizsulawesiselatan.data.remote.dto.ProgramCampaignListResponseDto
import com.msd.wiz.wizsulawesiselatan.data.remote.dto.ProgramDisbursementListResponseDto
import com.msd.wiz.wizsulawesiselatan.data.remote.dto.ProgramListResponseDto
import com.msd.wiz.wizsulawesiselatan.data.remote.dto.PickupScheduleResponseDto
import com.msd.wiz.wizsulawesiselatan.data.remote.dto.ZiscoContainerResponseDto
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

    @GET("api/v1/donaturs")
    suspend fun getDonaturs(
        @Header("Authorization") authorization: String? = null
    ): Response<DonaturListResponseDto>

    @GET("api/v1/donatur-types")
    suspend fun getDonaturTypes(
        @Header("Authorization") authorization: String? = null
    ): Response<DonaturTypeListResponseDto>

    @GET("api/v1/mustahiks")
    suspend fun getMustahiks(
        @Header("Authorization") authorization: String? = null
    ): Response<MustahikListResponseDto>

    @GET("api/v1/programs")
    suspend fun getPrograms(
        @Header("Authorization") authorization: String? = null
    ): Response<ProgramListResponseDto>

    @GET("api/v1/asnaf-categories")
    suspend fun getAsnafCategories(
        @Header("Authorization") authorization: String? = null
    ): Response<AsnafListResponseDto>

    @GET("api/v1/program-campaigns")
    suspend fun getProgramCampaigns(
        @Header("Authorization") authorization: String? = null
    ): Response<ProgramCampaignListResponseDto>

    @GET("api/v1/program-disbursements")
    suspend fun getProgramDisbursements(
        @Header("Authorization") authorization: String? = null
    ): Response<ProgramDisbursementListResponseDto>

    @GET("api/v1/zisco-containers")
    suspend fun getZiscoContainers(
        @Header("Authorization") authorization: String? = null
    ): Response<ZiscoContainerResponseDto>

    @GET("api/v1/pickup-schedules")
    suspend fun getPickupSchedules(
        @Header("Authorization") authorization: String? = null
    ): Response<PickupScheduleResponseDto>

    companion object {
        const val BASE_URL = "http://103.155.224.225:26076/"
        const val JSON_API_MEDIA_TYPE = "application/vnd.api+json"
    }
}
