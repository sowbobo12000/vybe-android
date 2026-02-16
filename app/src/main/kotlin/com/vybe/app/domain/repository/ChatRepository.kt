package com.vybe.app.domain.repository

import com.vybe.app.domain.model.Conversation
import com.vybe.app.domain.model.Message
import kotlinx.coroutines.flow.Flow

interface ChatRepository {
    fun getConversations(): Flow<Result<List<Conversation>>>

    fun getMessages(conversationId: String): Flow<Result<List<Message>>>

    suspend fun sendMessage(
        conversationId: String,
        content: String,
        imageUrl: String? = null,
    ): Result<Message>

    suspend fun markAsRead(conversationId: String): Result<Unit>

    suspend fun startConversation(
        recipientId: String,
        listingId: String?,
        initialMessage: String,
    ): Result<Conversation>

    fun getUnreadCount(): Flow<Int>
}
