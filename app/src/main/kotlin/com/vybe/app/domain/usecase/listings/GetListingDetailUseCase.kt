package com.vybe.app.domain.usecase.listings

import com.vybe.app.domain.model.Listing
import com.vybe.app.domain.repository.ListingsRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetListingDetailUseCase @Inject constructor(
    private val listingsRepository: ListingsRepository,
) {
    operator fun invoke(listingId: String): Flow<Result<Listing>> {
        return listingsRepository.getListingById(listingId)
    }
}
