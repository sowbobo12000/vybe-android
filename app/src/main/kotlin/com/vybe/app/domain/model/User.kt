package com.vybe.app.domain.model

data class User(
    val id: String,
    val displayName: String,
    val avatarUrl: String?,
    val bio: String?,
    val phone: String?,
    val email: String?,
    val mannerTemperature: Float,
    val rating: Float,
    val reviewCount: Int,
    val listingsCount: Int,
    val soldCount: Int,
    val joinedAt: Long,
    val isVerified: Boolean,
    val location: String?,
) {
    companion object {
        val MOCK = User(
            id = "user-001",
            displayName = "Alex Rivera",
            avatarUrl = "https://images.unsplash.com/photo-1535713875002-d1d0cf377fde?w=200",
            bio = "Design enthusiast. Minimalist lifestyle.",
            phone = "+1234567890",
            email = "alex@example.com",
            mannerTemperature = 38.2f,
            rating = 4.8f,
            reviewCount = 47,
            listingsCount = 12,
            soldCount = 34,
            joinedAt = 1672531200000L,
            isVerified = true,
            location = "San Francisco, CA",
        )

        val MOCK_LIST = listOf(
            MOCK,
            MOCK.copy(
                id = "user-002",
                displayName = "Jordan Chen",
                avatarUrl = "https://images.unsplash.com/photo-1494790108377-be9c29b29330?w=200",
                mannerTemperature = 42.1f,
                rating = 4.9f,
                reviewCount = 89,
            ),
            MOCK.copy(
                id = "user-003",
                displayName = "Sam Park",
                avatarUrl = null,
                mannerTemperature = 36.5f,
                rating = 4.2f,
                reviewCount = 12,
            ),
        )
    }
}
