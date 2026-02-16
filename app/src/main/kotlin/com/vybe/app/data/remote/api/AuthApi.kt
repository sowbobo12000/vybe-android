package com.vybe.app.data.remote.api

import com.vybe.app.data.remote.dto.ApiResponse
import com.vybe.app.data.remote.dto.AuthResponse
import com.vybe.app.data.remote.dto.OAuthRequest
import com.vybe.app.data.remote.dto.RefreshTokenRequest
import com.vybe.app.data.remote.dto.SendOtpRequest
import com.vybe.app.data.remote.dto.TokenResponse
import com.vybe.app.data.remote.dto.VerifyOtpRequest
import retrofit2.http.Body
import retrofit2.http.POST

interface AuthApi {

    @POST("auth/otp/send")
    suspend fun sendOtp(@Body request: SendOtpRequest): ApiResponse<Unit>

    @POST("auth/otp/verify")
    suspend fun verifyOtp(@Body request: VerifyOtpRequest): ApiResponse<AuthResponse>

    @POST("auth/oauth")
    suspend fun oauthLogin(@Body request: OAuthRequest): ApiResponse<AuthResponse>

    @POST("auth/refresh")
    suspend fun refreshToken(@Body request: RefreshTokenRequest): ApiResponse<TokenResponse>

    @POST("auth/logout")
    suspend fun logout(): ApiResponse<Unit>
}
