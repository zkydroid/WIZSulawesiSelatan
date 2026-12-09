package com.msd.wiz.wizsulawesiselatan.data.remote

import android.content.Context
import android.content.SharedPreferences
import androidx.core.content.edit

class TokenManager(context: Context) {

    private val prefs: SharedPreferences =
        context.applicationContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun saveSession(
        token: String,
        tokenType: String,
        userId: String,
        userName: String,
        userEmail: String,
        amilId: String? = null
    ) {
        prefs.edit {
            putString(KEY_TOKEN, token)
            putString(KEY_TOKEN_TYPE, tokenType.ifBlank { "Bearer" })
            putString(KEY_USER_ID, userId)
            putString(KEY_USER_NAME, userName)
            putString(KEY_USER_EMAIL, userEmail)
            if (!amilId.isNullOrBlank()) {
                putString(KEY_AMIL_ID, amilId)
            } else {
                remove(KEY_AMIL_ID)
            }
        }
    }

    fun saveAmilId(amilId: String) {
        prefs.edit { putString(KEY_AMIL_ID, amilId) }
    }

    fun saveRememberedEmail(email: String?) {
        prefs.edit {
            if (!email.isNullOrBlank()) {
                putString(KEY_REMEMBERED_EMAIL, email.trim())
            } else {
                remove(KEY_REMEMBERED_EMAIL)
            }
        }
    }

    fun getRememberedEmail(): String? = prefs.getString(KEY_REMEMBERED_EMAIL, null)

    fun getToken(): String? = prefs.getString(KEY_TOKEN, null)

    fun getTokenType(): String = prefs.getString(KEY_TOKEN_TYPE, "Bearer") ?: "Bearer"

    fun getAuthorizationHeader(): String? {
        val token = getToken() ?: return null
        return "${getTokenType()} $token"
    }

    fun getUserId(): String? = prefs.getString(KEY_USER_ID, null)

    fun getAmilId(): String? = prefs.getString(KEY_AMIL_ID, null)

    fun getUserName(): String? = prefs.getString(KEY_USER_NAME, null)

    fun getUserEmail(): String? = prefs.getString(KEY_USER_EMAIL, null)

    fun hasActiveToken(): Boolean = !getToken().isNullOrBlank()

    fun clearSession() {
        val remembered = getRememberedEmail()
        prefs.edit {
            clear()
            if (!remembered.isNullOrBlank()) {
                putString(KEY_REMEMBERED_EMAIL, remembered)
            }
        }
    }

    companion object {
        private const val PREFS_NAME = "wiz_auth_prefs"
        private const val KEY_TOKEN = "auth_token"
        private const val KEY_TOKEN_TYPE = "auth_token_type"
        private const val KEY_USER_ID = "auth_user_id"
        private const val KEY_AMIL_ID = "auth_amil_id"
        private const val KEY_USER_NAME = "auth_user_name"
        private const val KEY_USER_EMAIL = "auth_user_email"
        private const val KEY_REMEMBERED_EMAIL = "auth_remembered_email"
    }
}
