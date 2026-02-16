package com.vybe.app.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ConversationDto(
    @SerialName("id") val id: String,
    @SerialName("other_user") val otherUser: UserDto,
    @SerialName("last_message") val lastMessage: String,
    @SerialName("last_message_at") val lastMessageAt: Long,
    @SerialName("unread_count") val unreadCount: Int,
    @SerialName("listing") val listing: ListingDto? = null,
)

@Serializable
data class MessageDto(
    @SerialName("id") val id: String,
    @SerialName("conversation_id") val conversationId: String,
    @SerialName("sender_id") val senderId: String,
    @SerialName("content") val content: String,
    @SerialName("image_url") val imageUrl: String? = null,
    @SerialName("created_at") val createdAt: Long,
    @SerialName("is_read") val isRead: Boolean,
    @SerialName("type") val type: String = "text",
)

@Serializable
data class SendMessageRequest(
    @SerialName("content") val content: String,
    @SerialName("image_url") val imageUrl: String? = null,
)

@Serializable
data class StartConversationRequest(
    @SerialName("recipient_id") val recipientId: String,
    @SerialName("listing_id") val listingId: String? = null,
    @SerialName("message") val message: String,
)
