package com.vybe.app.domain.model

data class Message(
    val id: String,
    val conversationId: String,
    val senderId: String,
    val content: String,
    val imageUrl: String?,
    val createdAt: Long,
    val isRead: Boolean,
    val type: MessageType,
)

enum class MessageType {
    TEXT,
    IMAGE,
    OFFER,
    SYSTEM,
}

object MessageMocks {
    fun forConversation(conversationId: String): List<Message> = listOf(
        Message(
            id = "msg-001",
            conversationId = conversationId,
            senderId = "user-002",
            content = "Hey! Is this still available?",
            imageUrl = null,
            createdAt = System.currentTimeMillis() - 600_000,
            isRead = true,
            type = MessageType.TEXT,
        ),
        Message(
            id = "msg-002",
            conversationId = conversationId,
            senderId = "user-001",
            content = "Yes, it's still available! Are you interested?",
            imageUrl = null,
            createdAt = System.currentTimeMillis() - 540_000,
            isRead = true,
            type = MessageType.TEXT,
        ),
        Message(
            id = "msg-003",
            conversationId = conversationId,
            senderId = "user-002",
            content = "Definitely! Would you consider $200?",
            imageUrl = null,
            createdAt = System.currentTimeMillis() - 480_000,
            isRead = true,
            type = MessageType.TEXT,
        ),
        Message(
            id = "msg-004",
            conversationId = conversationId,
            senderId = "user-001",
            content = "I can do $220, that's my lowest.",
            imageUrl = null,
            createdAt = System.currentTimeMillis() - 420_000,
            isRead = true,
            type = MessageType.TEXT,
        ),
        Message(
            id = "msg-005",
            conversationId = conversationId,
            senderId = "user-002",
            content = "Deal! When can we meet?",
            imageUrl = null,
            createdAt = System.currentTimeMillis() - 360_000,
            isRead = true,
            type = MessageType.TEXT,
        ),
        Message(
            id = "msg-006",
            conversationId = conversationId,
            senderId = "user-001",
            content = "How about tomorrow at 3pm? I'm near the Mission.",
            imageUrl = null,
            createdAt = System.currentTimeMillis() - 300_000,
            isRead = false,
            type = MessageType.TEXT,
        ),
    )
}
