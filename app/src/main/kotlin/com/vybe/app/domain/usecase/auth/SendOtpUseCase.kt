package com.vybe.app.domain.usecase.auth

import com.vybe.app.domain.repository.AuthRepository
import javax.inject.Inject

class SendOtpUseCase @Inject constructor(
    private val authRepository: AuthRepository,
) {
    suspend operator fun invoke(phoneNumber: String): Result<Unit> {
        if (phoneNumber.isBlank()) {
            return Result.failure(IllegalArgumentException("Phone number cannot be empty"))
        }
        val cleaned = phoneNumber.replace(Regex("[^+\\d]"), "")
        if (cleaned.length < 10) {
            return Result.failure(IllegalArgumentException("Invalid phone number"))
        }
        return authRepository.sendOtp(cleaned)
    }
}
