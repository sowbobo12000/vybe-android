package com.vybe.app.data.remote.api

import com.vybe.app.data.remote.dto.ApiResponse
import com.vybe.app.data.remote.dto.UpdateProfileRequest
import com.vybe.app.data.remote.dto.UserDto
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.PUT
import retrofit2.http.Path

interface UsersApi {

    @GET("users/{id}")
    suspend fun getUserById(@Path("id") id: String): ApiResponse<UserDto>

    @GET("users/me")
    suspend fun getCurrentUser(): ApiResponse<UserDto>

    @PUT("users/me")
    suspend fun updateProfile(@Body request: UpdateProfileRequest): ApiResponse<UserDto>
}
