package com.vybe.app.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class UserDto(
    @SerialName("id") val id: String,
    @SerialName("display_name") val displayName: String,
    @SerialName("avatar_url") val avatarUrl: String? = null,
    @SerialName("bio") val bio: String? = null,
    @SerialName("phone") val phone: String? = null,
    @SerialName("email") val email: String? = null,
    @SerialName("manner_temperature") val mannerTemperature: Float = 36.5f,
    @SerialName("rating") val rating: Float = 0f,
    @SerialName("review_count") val reviewCount: Int = 0,
    @SerialName("listings_count") val listingsCount: Int = 0,
    @SerialName("sold_count") val soldCount: Int = 0,
    @SerialName("joined_at") val joinedAt: Long = 0L,
    @SerialName("is_verified") val isVerified: Boolean = false,
    @SerialName("location") val location: String? = null,
)

@Serializable
data class UpdateProfileRequest(
    @SerialName("display_name") val displayName: String? = null,
    @SerialName("bio") val bio: String? = null,
    @SerialName("avatar_url") val avatarUrl: String? = null,
)
