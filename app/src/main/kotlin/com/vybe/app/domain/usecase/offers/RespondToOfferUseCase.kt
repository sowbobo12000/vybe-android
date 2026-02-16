package com.vybe.app.domain.usecase.offers

import com.vybe.app.domain.model.Offer
import com.vybe.app.domain.model.OfferStatus
import com.vybe.app.domain.repository.OffersRepository
import javax.inject.Inject

class RespondToOfferUseCase @Inject constructor(
    private val offersRepository: OffersRepository,
) {
    suspend fun accept(offerId: String): Result<Offer> {
        return offersRepository.respondToOffer(offerId, OfferStatus.ACCEPTED)
    }

    suspend fun decline(offerId: String): Result<Offer> {
        return offersRepository.respondToOffer(offerId, OfferStatus.DECLINED)
    }

    suspend fun counter(offerId: String, counterAmount: Double): Result<Offer> {
        if (counterAmount <= 0) {
            return Result.failure(IllegalArgumentException("Counter amount must be greater than zero"))
        }
        return offersRepository.respondToOffer(
            offerId = offerId,
            status = OfferStatus.COUNTERED,
            counterAmount = counterAmount,
        )
    }
}
