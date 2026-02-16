package com.vybe.app.domain.model

data class Conversation(
    val id: String,
    val otherUser: User,
    val lastMessage: String,
    val lastMessageAt: Long,
    val unreadCount: Int,
    val listing: Listing?,
)

object ConversationMocks {
    val LIST = listOf(
        Conversation(
            id = "conv-001",
            otherUser = User.MOCK_LIST[1],
            lastMessage = "Hey! Is this still available?",
            lastMessageAt = System.currentTimeMillis() - 300_000,
            unreadCount = 2,
            listing = ListingMocks.LIST[0],
        ),
        Conversation(
            id = "conv-002",
            otherUser = User.MOCK_LIST[2],
            lastMessage = "I can meet at the coffee shop on Market St",
            lastMessageAt = System.currentTimeMillis() - 3_600_000,
            unreadCount = 0,
            listing = ListingMocks.LIST[2],
        ),
        Conversation(
            id = "conv-003",
            otherUser = User.MOCK,
            lastMessage = "Thanks for the smooth transaction! Left you a review.",
            lastMessageAt = System.currentTimeMillis() - 86_400_000,
            unreadCount = 0,
            listing = null,
        ),
    )
}
