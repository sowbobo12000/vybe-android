package com.vybe.app.domain.model

data class Notification(
    val id: String,
    val type: NotificationType,
    val title: String,
    val body: String,
    val imageUrl: String?,
    val targetId: String?,
    val isRead: Boolean,
    val createdAt: Long,
)

enum class NotificationType {
    OFFER_RECEIVED,
    OFFER_ACCEPTED,
    OFFER_DECLINED,
    NEW_MESSAGE,
    LISTING_LIKED,
    PRICE_DROP,
    COMMUNITY_UPDATE,
    SYSTEM,
}
