package com.vybe.app.domain.usecase.auth

import com.vybe.app.domain.model.User
import com.vybe.app.domain.repository.AuthRepository
import javax.inject.Inject

class OAuthLoginUseCase @Inject constructor(
    private val authRepository: AuthRepository,
) {
    suspend fun loginWithGoogle(idToken: String): Result<User> {
        if (idToken.isBlank()) {
            return Result.failure(IllegalArgumentException("Invalid Google token"))
        }
        return authRepository.loginWithGoogle(idToken)
    }

    suspend fun loginWithApple(idToken: String): Result<User> {
        if (idToken.isBlank()) {
            return Result.failure(IllegalArgumentException("Invalid Apple token"))
        }
        return authRepository.loginWithApple(idToken)
    }
}
