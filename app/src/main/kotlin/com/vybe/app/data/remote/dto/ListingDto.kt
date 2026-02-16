package com.vybe.app.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ListingDto(
    @SerialName("id") val id: String,
    @SerialName("title") val title: String,
    @SerialName("description") val description: String,
    @SerialName("price") val price: Double,
    @SerialName("image_urls") val imageUrls: List<String>,
    @SerialName("category") val category: String,
    @SerialName("condition") val condition: String,
    @SerialName("location") val location: String,
    @SerialName("distance_km") val distanceKm: Double? = null,
    @SerialName("seller") val seller: UserDto,
    @SerialName("created_at") val createdAt: Long,
    @SerialName("updated_at") val updatedAt: Long,
    @SerialName("view_count") val viewCount: Int = 0,
    @SerialName("like_count") val likeCount: Int = 0,
    @SerialName("is_liked") val isLiked: Boolean = false,
    @SerialName("status") val status: String = "active",
    @SerialName("tags") val tags: List<String> = emptyList(),
)

@Serializable
data class CreateListingRequest(
    @SerialName("title") val title: String,
    @SerialName("description") val description: String,
    @SerialName("price") val price: Double,
    @SerialName("category") val category: String,
    @SerialName("condition") val condition: String,
    @SerialName("image_urls") val imageUrls: List<String>,
    @SerialName("tags") val tags: List<String>,
)
