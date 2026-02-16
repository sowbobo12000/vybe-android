package com.vybe.app.domain.repository

import com.vybe.app.domain.model.Offer
import com.vybe.app.domain.model.OfferStatus
import kotlinx.coroutines.flow.Flow

interface OffersRepository {
    fun getReceivedOffers(): Flow<Result<List<Offer>>>
    fun getSentOffers(): Flow<Result<List<Offer>>>
    fun getOffersByListing(listingId: String): Flow<Result<List<Offer>>>

    suspend fun makeOffer(
        listingId: String,
        amount: Double,
        message: String?,
    ): Result<Offer>

    suspend fun respondToOffer(
        offerId: String,
        status: OfferStatus,
        counterAmount: Double? = null,
    ): Result<Offer>

    suspend fun withdrawOffer(offerId: String): Result<Unit>
}
