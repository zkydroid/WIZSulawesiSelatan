package com.msd.wiz.wizsulawesiselatan.data.repository

import android.os.Build
import com.google.gson.Gson
import com.msd.wiz.wizsulawesiselatan.data.model.AmilPegawai
import com.msd.wiz.wizsulawesiselatan.data.remote.AmilProfileMapper
import com.msd.wiz.wizsulawesiselatan.data.remote.RetrofitClient
import com.msd.wiz.wizsulawesiselatan.data.remote.TokenManager
import com.msd.wiz.wizsulawesiselatan.data.remote.WizApiService
import com.msd.wiz.wizsulawesiselatan.data.remote.dto.AmilData
import com.msd.wiz.wizsulawesiselatan.data.remote.dto.JsonApiErrorResponseDto
import com.msd.wiz.wizsulawesiselatan.data.remote.dto.LoginAttributes
import com.msd.wiz.wizsulawesiselatan.data.remote.dto.LoginData
import com.msd.wiz.wizsulawesiselatan.data.remote.dto.LoginRequestDto
import com.msd.wiz.wizsulawesiselatan.data.remote.dto.UserData
import retrofit2.Response
import java.io.IOException

sealed class AuthResult<out T> {
    data class Success<T>(val data: T) : AuthResult<T>()
    data class Error(
        val message: String,
        val httpCode: Int? = null,
        val isNetworkError: Boolean = false
    ) : AuthResult<Nothing>()
}

data class LoginSessionResult(
    val userData: UserData,
    val amilData: AmilData?,
    val amilPegawai: AmilPegawai?,
    val token: String,
    val profileError: String? = null
)

class AuthRepository(
    private val apiService: WizApiService = RetrofitClient.apiService,
    private val tokenManager: TokenManager? = RetrofitClient.getTokenManager()
) {
    private val gson = Gson()

    suspend fun login(
        email: String,
        password: String,
        deviceName: String = defaultDeviceName()
    ): AuthResult<LoginSessionResult> {
        return try {
            val request = LoginRequestDto(
                data = LoginData(
                    type = "logins",
                    attributes = LoginAttributes(
                        email = email.trim(),
                        password = password,
                        deviceName = deviceName
                    )
                )
            )
            val response = apiService.login(request)
            if (!response.isSuccessful || response.body() == null) {
                return AuthResult.Error(
                    message = parseApiError(response, "Login gagal. Periksa email dan kata sandi."),
                    httpCode = response.code()
                )
            }

            val body = response.body()!!
            val userData = body.data
            val meta = userData.meta
            val token = meta?.token.orEmpty()
            val tokenType = meta?.tokenType ?: "Bearer"

            if (token.isBlank()) {
                return AuthResult.Error("Token autentikasi tidak ditemukan pada respons server.")
            }

            tokenManager?.saveSession(
                token = token,
                tokenType = tokenType,
                userId = userData.id,
                userName = userData.attributes.name,
                userEmail = userData.attributes.email
            )

            val authHeader = "$tokenType $token"
            val amilResult = fetchAmilProfileForUser(
                userId = userData.id,
                userData = userData,
                authHeader = authHeader
            )

            val amilData = (amilResult as? AuthResult.Success)?.data?.first
            val amilPegawai = (amilResult as? AuthResult.Success)?.data?.second
            val profileError = (amilResult as? AuthResult.Error)?.message

            AuthResult.Success(
                LoginSessionResult(
                    userData = userData,
                    amilData = amilData,
                    amilPegawai = amilPegawai,
                    token = token,
                    profileError = profileError
                )
            )
        } catch (_: IOException) {
            AuthResult.Error(
                message = "Tidak dapat terhubung ke server (${WizApiService.BASE_URL}). Periksa koneksi internet Anda.",
                isNetworkError = true
            )
        } catch (e: Exception) {
            AuthResult.Error(
                message = e.localizedMessage ?: "Terjadi kesalahan saat menghubungi server."
            )
        }
    }

    suspend fun fetchAmilProfileForUser(
        userId: String,
        userData: UserData? = null,
        authHeader: String? = tokenManager?.getAuthorizationHeader()
    ): AuthResult<Pair<AmilData, AmilPegawai>> {
        return try {
            // Resolve amilId by matching user_id from /api/v1/amils list, fallback to saved amilId or userId
            var targetAmilId = tokenManager?.getAmilId()
            if (targetAmilId.isNullOrBlank()) {
                val listRes = apiService.getAmils(authHeader)
                if (listRes.isSuccessful && listRes.body() != null) {
                    val userIdInt = userId.toIntOrNull()
                    val matched = listRes.body()!!.data.firstOrNull {
                        userIdInt != null && it.attributes.userId == userIdInt
                    }
                    targetAmilId = matched?.id ?: userId
                } else {
                    targetAmilId = userId
                }
            }

            tokenManager?.saveAmilId(targetAmilId)

            val profileRes = apiService.getAmilProfile(targetAmilId, authHeader)
            if (!profileRes.isSuccessful || profileRes.body() == null) {
                return AuthResult.Error(
                    message = parseApiError(profileRes, "Gagal memuat profil Amil dari server."),
                    httpCode = profileRes.code()
                )
            }

            val amilData = profileRes.body()!!.data
            val mapped = AmilProfileMapper.toDomain(
                amilData = amilData,
                userData = userData,
                fallbackEmail = tokenManager?.getUserEmail().orEmpty()
            )
            AuthResult.Success(amilData to mapped)
        } catch (e: IOException) {
            AuthResult.Error(
                message = "Gagal memuat profil Amil: koneksi bermasalah.",
                isNetworkError = true
            )
        } catch (e: Exception) {
            AuthResult.Error(
                message = e.localizedMessage ?: "Terjadi kesalahan saat memuat profil Amil."
            )
        }
    }

    suspend fun restoreSession(): AuthResult<LoginSessionResult> {
        val token = tokenManager?.getToken()
        val authHeader = tokenManager?.getAuthorizationHeader()
        if (token.isNullOrBlank() || authHeader.isNullOrBlank()) {
            return AuthResult.Error("Sesi belum login.")
        }

        return try {
            val meResponse = apiService.getCurrentUser(authHeader)
            if (!meResponse.isSuccessful || meResponse.body() == null) {
                if (meResponse.code() == 401 || meResponse.code() == 403) {
                    tokenManager.clearSession()
                }
                return AuthResult.Error(
                    message = parseApiError(meResponse, "Sesi login telah berakhir."),
                    httpCode = meResponse.code()
                )
            }

            val userData = meResponse.body()!!.data
            val amilResult = fetchAmilProfileForUser(
                userId = userData.id,
                userData = userData,
                authHeader = authHeader
            )
            val amilData = (amilResult as? AuthResult.Success)?.data?.first
            val amilPegawai = (amilResult as? AuthResult.Success)?.data?.second
            val profileError = (amilResult as? AuthResult.Error)?.message

            AuthResult.Success(
                LoginSessionResult(
                    userData = userData,
                    amilData = amilData,
                    amilPegawai = amilPegawai,
                    token = token,
                    profileError = profileError
                )
            )
        } catch (e: IOException) {
            AuthResult.Error(
                message = "Tidak ada koneksi saat memverifikasi sesi.",
                isNetworkError = true
            )
        } catch (e: Exception) {
            AuthResult.Error(e.localizedMessage ?: "Gagal memulihkan sesi.")
        }
    }

    suspend fun logout() {
        try {
            val authHeader = tokenManager?.getAuthorizationHeader()
            if (!authHeader.isNullOrBlank()) {
                apiService.logout(authHeader)
            }
        } catch (_: Exception) {
            // Always clear local session even if server logout fails/offline
        } finally {
            tokenManager?.clearSession()
        }
    }

    fun hasSavedSession(): Boolean = tokenManager?.hasActiveToken() == true

    private fun parseApiError(response: Response<*>, defaultMessage: String): String {
        val rawBody = try {
            response.errorBody()?.string()
        } catch (_: Exception) {
            null
        }
        if (!rawBody.isNullOrBlank()) {
            try {
                val parsed = gson.fromJson(rawBody, JsonApiErrorResponseDto::class.java)
                val firstError = parsed?.errors?.firstOrNull()
                val detail = firstError?.detail?.takeIf { it.isNotBlank() }
                val title = firstError?.title?.takeIf { it.isNotBlank() }
                val message = parsed?.message?.takeIf { it.isNotBlank() }
                return detail ?: message ?: title ?: defaultMessage
            } catch (_: Exception) {
                // Ignore malformed error body
            }
        }
        return when (response.code()) {
            401 -> "Email atau kata sandi salah (401 Unauthorized)."
            403 -> "Akses ditolak (403 Forbidden)."
            404 -> "Endpoint atau data tidak ditemukan (404)."
            422 -> "Data login tidak valid (422 Unprocessable Entity)."
            in 500..599 -> "Server sedang mengalami gangguan (${response.code()})."
            else -> defaultMessage
        }
    }

    private fun defaultDeviceName(): String {
        val model = Build.MODEL?.takeIf { it.isNotBlank() } ?: "Android"
        return "android-$model"
    }
}
