package com.vybe.app.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class OfferDto(
    @SerialName("id") val id: String,
    @SerialName("listing_id") val listingId: String,
    @SerialName("listing_title") val listingTitle: String,
    @SerialName("listing_image_url") val listingImageUrl: String? = null,
    @SerialName("listing_price") val listingPrice: Double,
    @SerialName("offer_amount") val offerAmount: Double,
    @SerialName("buyer_id") val buyerId: String,
    @SerialName("buyer_name") val buyerName: String,
    @SerialName("buyer_avatar_url") val buyerAvatarUrl: String? = null,
    @SerialName("seller_id") val sellerId: String,
    @SerialName("seller_name") val sellerName: String,
    @SerialName("status") val status: String,
    @SerialName("message") val message: String? = null,
    @SerialName("created_at") val createdAt: Long,
    @SerialName("updated_at") val updatedAt: Long,
)

@Serializable
data class MakeOfferRequest(
    @SerialName("listing_id") val listingId: String,
    @SerialName("amount") val amount: Double,
    @SerialName("message") val message: String? = null,
)

@Serializable
data class RespondToOfferRequest(
    @SerialName("status") val status: String,
    @SerialName("counter_amount") val counterAmount: Double? = null,
)
