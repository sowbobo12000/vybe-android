package com.vybe.app.data.remote.interceptor

import com.vybe.app.core.auth.TokenManager
import kotlinx.coroutines.runBlocking
import okhttp3.Interceptor
import okhttp3.Response
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AuthInterceptor @Inject constructor(
    private val tokenManager: TokenManager,
) : Interceptor {

    companion object {
        private val NO_AUTH_ENDPOINTS = listOf(
            "auth/otp/send",
            "auth/otp/verify",
            "auth/oauth",
            "auth/refresh",
        )
    }

    override fun intercept(chain: Interceptor.Chain): Response {
        val originalRequest = chain.request()
        val url = originalRequest.url.encodedPath

        // Skip auth header for public endpoints
        if (NO_AUTH_ENDPOINTS.any { url.contains(it) }) {
            return chain.proceed(originalRequest)
        }

        val token = runBlocking { tokenManager.getAccessTokenOnce() }

        val authenticatedRequest = if (token != null) {
            originalRequest.newBuilder()
                .header("Authorization", "Bearer $token")
                .build()
        } else {
            originalRequest
        }

        return chain.proceed(authenticatedRequest)
    }
}
