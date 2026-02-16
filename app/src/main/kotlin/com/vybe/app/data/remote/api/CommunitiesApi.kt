package com.vybe.app.data.remote.api

import com.vybe.app.data.remote.dto.ApiResponse
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Query

@Serializable
data class CommunityDto(
    @SerialName("id") val id: String,
    @SerialName("name") val name: String,
    @SerialName("description") val description: String,
    @SerialName("image_url") val imageUrl: String? = null,
    @SerialName("member_count") val memberCount: Int,
    @SerialName("listing_count") val listingCount: Int,
    @SerialName("is_joined") val isJoined: Boolean,
    @SerialName("category") val category: String,
)

interface CommunitiesApi {

    @GET("communities")
    suspend fun getCommunities(): ApiResponse<List<CommunityDto>>

    @GET("communities/joined")
    suspend fun getJoinedCommunities(): ApiResponse<List<CommunityDto>>

    @GET("communities/{id}")
    suspend fun getCommunityById(@Path("id") id: String): ApiResponse<CommunityDto>

    @POST("communities/{id}/join")
    suspend fun joinCommunity(@Path("id") id: String): ApiResponse<Unit>

    @DELETE("communities/{id}/join")
    suspend fun leaveCommunity(@Path("id") id: String): ApiResponse<Unit>

    @GET("communities/search")
    suspend fun searchCommunities(@Query("q") query: String): ApiResponse<List<CommunityDto>>
}
