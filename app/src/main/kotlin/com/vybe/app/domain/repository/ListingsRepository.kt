package com.vybe.app.domain.repository

import com.vybe.app.domain.model.Listing
import kotlinx.coroutines.flow.Flow

interface ListingsRepository {
    fun getListings(
        category: String? = null,
        query: String? = null,
        page: Int = 1,
        pageSize: Int = 20,
    ): Flow<Result<List<Listing>>>

    fun getListingById(id: String): Flow<Result<Listing>>

    fun getTrendingListings(): Flow<Result<List<Listing>>>

    fun getNearbyListings(
        latitude: Double,
        longitude: Double,
        radiusKm: Double = 10.0,
    ): Flow<Result<List<Listing>>>

    suspend fun createListing(
        title: String,
        description: String,
        price: Double,
        category: String,
        condition: String,
        imageUris: List<String>,
        tags: List<String>,
    ): Result<Listing>

    suspend fun updateListing(id: String, listing: Listing): Result<Listing>

    suspend fun deleteListing(id: String): Result<Unit>

    suspend fun likeListing(id: String): Result<Unit>

    suspend fun unlikeListing(id: String): Result<Unit>

    fun getUserListings(userId: String): Flow<Result<List<Listing>>>

    fun getLikedListings(): Flow<Result<List<Listing>>>

    fun searchListings(query: String): Flow<Result<List<Listing>>>
}
