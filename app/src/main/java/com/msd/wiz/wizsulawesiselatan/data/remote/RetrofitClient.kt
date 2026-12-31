package com.msd.wiz.wizsulawesiselatan.data.remote

import android.content.Context
import android.content.pm.ApplicationInfo
import okhttp3.Cache
import okhttp3.ConnectionPool
import okhttp3.Interceptor
import okhttp3.MediaType
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.RequestBody
import okhttp3.logging.HttpLoggingInterceptor
import okio.BufferedSink
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.io.File
import java.util.concurrent.TimeUnit

object RetrofitClient {

    @Volatile
    private var tokenManager: TokenManager? = null

    @Volatile
    private var httpCache: Cache? = null

    private val jsonApiMediaType: MediaType = WizApiService.JSON_API_MEDIA_TYPE.toMediaType()

    fun init(context: Context) {
        if (tokenManager == null) {
            synchronized(this) {
                if (tokenManager == null) {
                    val appContext = context.applicationContext
                    tokenManager = TokenManager(appContext)
                    httpCache = Cache(File(appContext.cacheDir, "http_cache"), 10L * 1024L * 1024L)
                    val isDebuggable = (appContext.applicationInfo.flags and ApplicationInfo.FLAG_DEBUGGABLE) != 0
                    loggingInterceptor.level = if (isDebuggable) {
                        // BASIC avoids blocking/GC churn from dumping huge JSON:API bodies during loads.
                        HttpLoggingInterceptor.Level.BASIC
                    } else {
                        HttpLoggingInterceptor.Level.NONE
                    }
                }
            }
        }
    }

    fun getTokenManager(): TokenManager? = tokenManager

    internal fun wrapJsonApiRequestBody(delegate: RequestBody): RequestBody {
        return object : RequestBody() {
            override fun contentType(): MediaType = jsonApiMediaType

            override fun contentLength(): Long = delegate.contentLength()

            override fun isDuplex(): Boolean = delegate.isDuplex()

            override fun isOneShot(): Boolean = delegate.isOneShot()

            override fun writeTo(sink: BufferedSink) {
                delegate.writeTo(sink)
            }
        }
    }

    private val jsonApiInterceptor = Interceptor { chain ->
        val original = chain.request()
        val requestBuilder = original.newBuilder()
            .header("Accept", WizApiService.JSON_API_MEDIA_TYPE)

        val originalBody = original.body
        if (originalBody != null) {
            // Wrap RequestBody so OkHttp BridgeInterceptor sends exact
            // "application/vnd.api+json" without "; charset=utf-8" parameter.
            val wrappedBody = wrapJsonApiRequestBody(originalBody)
            requestBuilder
                .header("Content-Type", WizApiService.JSON_API_MEDIA_TYPE)
                .method(original.method, wrappedBody)
        }

        if (original.header("Authorization") == null) {
            tokenManager?.getAuthorizationHeader()?.let { authHeader ->
                requestBuilder.header("Authorization", authHeader)
            }
        }

        chain.proceed(requestBuilder.build())
    }

    private val loggingInterceptor = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.NONE
    }

    private val okHttpClient: OkHttpClient by lazy {
        OkHttpClient.Builder()
            .connectionPool(ConnectionPool(5, 5, TimeUnit.MINUTES))
            .apply {
                httpCache?.let { cache(it) }
            }
            .addInterceptor(jsonApiInterceptor)
            .addInterceptor(loggingInterceptor)
            .connectTimeout(30, TimeUnit.SECONDS)
            .readTimeout(30, TimeUnit.SECONDS)
            .writeTimeout(30, TimeUnit.SECONDS)
            .build()
    }

    val apiService: WizApiService by lazy {
        Retrofit.Builder()
            .baseUrl(WizApiService.BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(WizApiService::class.java)
    }
}
