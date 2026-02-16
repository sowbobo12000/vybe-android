package com.vybe.app.data.remote.api

import com.vybe.app.data.remote.dto.ApiResponse
import com.vybe.app.data.remote.dto.ConversationDto
import com.vybe.app.data.remote.dto.MessageDto
import com.vybe.app.data.remote.dto.SendMessageRequest
import com.vybe.app.data.remote.dto.StartConversationRequest
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface ChatApi {

    @GET("conversations")
    suspend fun getConversations(): ApiResponse<List<ConversationDto>>

    @GET("conversations/{id}/messages")
    suspend fun getMessages(@Path("id") conversationId: String): ApiResponse<List<MessageDto>>

    @POST("conversations/{id}/messages")
    suspend fun sendMessage(
        @Path("id") conversationId: String,
        @Body request: SendMessageRequest,
    ): ApiResponse<MessageDto>

    @PUT("conversations/{id}/read")
    suspend fun markAsRead(@Path("id") conversationId: String): ApiResponse<Unit>

    @POST("conversations")
    suspend fun startConversation(
        @Body request: StartConversationRequest,
    ): ApiResponse<ConversationDto>

    @GET("conversations/unread-count")
    suspend fun getUnreadCount(): ApiResponse<Int>
}
