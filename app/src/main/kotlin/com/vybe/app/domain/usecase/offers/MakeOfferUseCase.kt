package com.vybe.app.domain.usecase.offers

import com.vybe.app.domain.model.Offer
import com.vybe.app.domain.repository.OffersRepository
import javax.inject.Inject

class MakeOfferUseCase @Inject constructor(
    private val offersRepository: OffersRepository,
) {
    suspend operator fun invoke(
        listingId: String,
        amount: Double,
        message: String? = null,
    ): Result<Offer> {
        if (amount <= 0) {
            return Result.failure(IllegalArgumentException("Offer amount must be greater than zero"))
        }
        return offersRepository.makeOffer(
            listingId = listingId,
            amount = amount,
            message = message?.trim()?.takeIf { it.isNotBlank() },
        )
    }
}
