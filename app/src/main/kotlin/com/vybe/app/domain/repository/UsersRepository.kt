package com.vybe.app.domain.repository

import com.vybe.app.domain.model.User
import kotlinx.coroutines.flow.Flow

interface UsersRepository {
    fun getUserById(id: String): Flow<Result<User>>

    suspend fun updateProfile(
        displayName: String?,
        bio: String?,
        avatarUri: String?,
    ): Result<User>

    fun getCurrentUserProfile(): Flow<Result<User>>
}
