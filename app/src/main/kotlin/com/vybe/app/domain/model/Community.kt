package com.vybe.app.domain.model

data class Community(
    val id: String,
    val name: String,
    val description: String,
    val imageUrl: String?,
    val memberCount: Int,
    val listingCount: Int,
    val isJoined: Boolean,
    val category: String,
)

object CommunityMocks {
    val LIST = listOf(
        Community(
            id = "community-001",
            name = "SF Vintage Finds",
            description = "Curated vintage and antique items from the Bay Area. Mid-century modern, retro electronics, and more.",
            imageUrl = "https://images.unsplash.com/photo-1558618666-fcd25c85f82e?w=800",
            memberCount = 2840,
            listingCount = 456,
            isJoined = true,
            category = "Vintage",
        ),
        Community(
            id = "community-002",
            name = "Tech Deals Bay Area",
            description = "Electronics, gadgets, and tech accessories at great prices. Verified sellers only.",
            imageUrl = "https://images.unsplash.com/photo-1518770660439-4636190af475?w=800",
            memberCount = 5120,
            listingCount = 1230,
            isJoined = false,
            category = "Electronics",
        ),
        Community(
            id = "community-003",
            name = "Plant Parents SF",
            description = "Buy, sell, and trade plants. Cuttings, rare specimens, and gardening supplies.",
            imageUrl = "https://images.unsplash.com/photo-1459411552884-841db9b3cc2a?w=800",
            memberCount = 1560,
            listingCount = 234,
            isJoined = true,
            category = "Garden",
        ),
        Community(
            id = "community-004",
            name = "Streetwear Exchange",
            description = "Supreme, Nike, Off-White, and more. Authenticated items only.",
            imageUrl = "https://images.unsplash.com/photo-1556906781-9a412961c28c?w=800",
            memberCount = 8900,
            listingCount = 3450,
            isJoined = false,
            category = "Fashion",
        ),
    )
}
