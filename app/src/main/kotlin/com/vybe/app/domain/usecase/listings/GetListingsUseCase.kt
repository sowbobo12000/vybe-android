package com.vybe.app.domain.usecase.listings

import com.vybe.app.domain.model.Listing
import com.vybe.app.domain.repository.ListingsRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetListingsUseCase @Inject constructor(
    private val listingsRepository: ListingsRepository,
) {
    operator fun invoke(
        category: String? = null,
        query: String? = null,
        page: Int = 1,
        pageSize: Int = 20,
    ): Flow<Result<List<Listing>>> {
        val normalizedCategory = if (category == "All") null else category
        return listingsRepository.getListings(
            category = normalizedCategory,
            query = query,
            page = page,
            pageSize = pageSize,
        )
    }

    fun trending(): Flow<Result<List<Listing>>> {
        return listingsRepository.getTrendingListings()
    }

    fun nearby(
        latitude: Double,
        longitude: Double,
        radiusKm: Double = 10.0,
    ): Flow<Result<List<Listing>>> {
        return listingsRepository.getNearbyListings(latitude, longitude, radiusKm)
    }
}
