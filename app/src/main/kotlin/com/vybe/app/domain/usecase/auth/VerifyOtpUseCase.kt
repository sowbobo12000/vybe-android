package com.vybe.app.domain.usecase.auth

import com.vybe.app.core.util.Constants
import com.vybe.app.domain.model.User
import com.vybe.app.domain.repository.AuthRepository
import javax.inject.Inject

class VerifyOtpUseCase @Inject constructor(
    private val authRepository: AuthRepository,
) {
    suspend operator fun invoke(phoneNumber: String, otp: String): Result<User> {
        if (otp.length != Constants.OTP_LENGTH) {
            return Result.failure(IllegalArgumentException("OTP must be ${Constants.OTP_LENGTH} digits"))
        }
        if (!otp.all { it.isDigit() }) {
            return Result.failure(IllegalArgumentException("OTP must contain only digits"))
        }
        return authRepository.verifyOtp(phoneNumber, otp)
    }
}
