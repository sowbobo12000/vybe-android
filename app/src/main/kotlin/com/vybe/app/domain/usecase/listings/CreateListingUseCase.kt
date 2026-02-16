package com.vybe.app.domain.usecase.listings

import com.vybe.app.core.util.Constants
import com.vybe.app.domain.model.Listing
import com.vybe.app.domain.repository.ListingsRepository
import javax.inject.Inject

class CreateListingUseCase @Inject constructor(
    private val listingsRepository: ListingsRepository,
) {
    suspend operator fun invoke(
        title: String,
        description: String,
        price: Double,
        category: String,
        condition: String,
        imageUris: List<String>,
        tags: List<String>,
    ): Result<Listing> {
        if (title.isBlank()) {
            return Result.failure(IllegalArgumentException("Title cannot be empty"))
        }
        if (title.length > 100) {
            return Result.failure(IllegalArgumentException("Title must be less than 100 characters"))
        }
        if (description.isBlank()) {
            return Result.failure(IllegalArgumentException("Description cannot be empty"))
        }
        if (price < 0) {
            return Result.failure(IllegalArgumentException("Price cannot be negative"))
        }
        if (imageUris.isEmpty()) {
            return Result.failure(IllegalArgumentException("At least one image is required"))
        }
        if (imageUris.size > Constants.MAX_IMAGES_PER_LISTING) {
            return Result.failure(
                IllegalArgumentException("Maximum ${Constants.MAX_IMAGES_PER_LISTING} images allowed")
            )
        }

        return listingsRepository.createListing(
            title = title.trim(),
            description = description.trim(),
            price = price,
            category = category,
            condition = condition,
            imageUris = imageUris,
            tags = tags,
        )
    }
}
