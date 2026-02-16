package com.vybe.app.domain.repository

import com.vybe.app.domain.model.Community
import kotlinx.coroutines.flow.Flow

interface CommunitiesRepository {
    fun getCommunities(): Flow<Result<List<Community>>>

    fun getJoinedCommunities(): Flow<Result<List<Community>>>

    fun getCommunityById(id: String): Flow<Result<Community>>

    suspend fun joinCommunity(id: String): Result<Unit>

    suspend fun leaveCommunity(id: String): Result<Unit>

    fun searchCommunities(query: String): Flow<Result<List<Community>>>
}
