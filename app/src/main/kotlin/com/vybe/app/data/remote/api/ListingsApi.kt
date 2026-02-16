package com.vybe.app.data.remote.api

import com.vybe.app.data.remote.dto.ApiResponse
import com.vybe.app.data.remote.dto.CreateListingRequest
import com.vybe.app.data.remote.dto.ListingDto
import com.vybe.app.data.remote.dto.PaginatedResponse
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.Query

interface ListingsApi {

    @GET("listings")
    suspend fun getListings(
        @Query("category") category: String? = null,
        @Query("query") query: String? = null,
        @Query("page") page: Int = 1,
        @Query("page_size") pageSize: Int = 20,
        @Query("sort") sort: String? = null,
    ): PaginatedResponse<ListingDto>

    @GET("listings/{id}")
    suspend fun getListingById(@Path("id") id: String): ApiResponse<ListingDto>

    @GET("listings/trending")
    suspend fun getTrendingListings(): ApiResponse<List<ListingDto>>

    @GET("listings/nearby")
    suspend fun getNearbyListings(
        @Query("latitude") latitude: Double,
        @Query("longitude") longitude: Double,
        @Query("radius_km") radiusKm: Double = 10.0,
    ): ApiResponse<List<ListingDto>>

    @POST("listings")
    suspend fun createListing(@Body request: CreateListingRequest): ApiResponse<ListingDto>

    @PUT("listings/{id}")
    suspend fun updateListing(
        @Path("id") id: String,
        @Body request: CreateListingRequest,
    ): ApiResponse<ListingDto>

    @DELETE("listings/{id}")
    suspend fun deleteListing(@Path("id") id: String): ApiResponse<Unit>

    @POST("listings/{id}/like")
    suspend fun likeListing(@Path("id") id: String): ApiResponse<Unit>

    @DELETE("listings/{id}/like")
    suspend fun unlikeListing(@Path("id") id: String): ApiResponse<Unit>

    @GET("users/{userId}/listings")
    suspend fun getUserListings(@Path("userId") userId: String): ApiResponse<List<ListingDto>>

    @GET("listings/liked")
    suspend fun getLikedListings(): ApiResponse<List<ListingDto>>

    @GET("listings/search")
    suspend fun searchListings(@Query("q") query: String): ApiResponse<List<ListingDto>>
}
