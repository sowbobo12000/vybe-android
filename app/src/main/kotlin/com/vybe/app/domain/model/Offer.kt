package com.vybe.app.domain.model

data class Offer(
    val id: String,
    val listingId: String,
    val listingTitle: String,
    val listingImageUrl: String?,
    val listingPrice: Double,
    val offerAmount: Double,
    val buyerId: String,
    val buyerName: String,
    val buyerAvatarUrl: String?,
    val sellerId: String,
    val sellerName: String,
    val status: OfferStatus,
    val message: String?,
    val createdAt: Long,
    val updatedAt: Long,
)

enum class OfferStatus(val displayName: String) {
    PENDING("Pending"),
    ACCEPTED("Accepted"),
    DECLINED("Declined"),
    COUNTERED("Countered"),
    EXPIRED("Expired"),
    WITHDRAWN("Withdrawn"),
}

object OfferMocks {
    val LIST = listOf(
        Offer(
            id = "offer-001",
            listingId = "listing-001",
            listingTitle = "Sony WH-1000XM5 Headphones",
            listingImageUrl = "https://images.unsplash.com/photo-1505740420928-5e560c06d30e?w=400",
            listingPrice = 249.99,
            offerAmount = 200.0,
            buyerId = "user-002",
            buyerName = "Jordan Chen",
            buyerAvatarUrl = "https://images.unsplash.com/photo-1494790108377-be9c29b29330?w=200",
            sellerId = "user-001",
            sellerName = "Alex Rivera",
            status = OfferStatus.PENDING,
            message = "Would you take $200? I can pick up today.",
            createdAt = System.currentTimeMillis() - 1_800_000,
            updatedAt = System.currentTimeMillis() - 1_800_000,
        ),
        Offer(
            id = "offer-002",
            listingId = "listing-003",
            listingTitle = "Herman Miller Aeron Chair",
            listingImageUrl = "https://images.unsplash.com/photo-1592078615290-033ee584e267?w=400",
            listingPrice = 650.0,
            offerAmount = 550.0,
            buyerId = "user-001",
            buyerName = "Alex Rivera",
            buyerAvatarUrl = "https://images.unsplash.com/photo-1535713875002-d1d0cf377fde?w=200",
            sellerId = "user-003",
            sellerName = "Sam Park",
            status = OfferStatus.ACCEPTED,
            message = null,
            createdAt = System.currentTimeMillis() - 86_400_000,
            updatedAt = System.currentTimeMillis() - 43_200_000,
        ),
    )
}
