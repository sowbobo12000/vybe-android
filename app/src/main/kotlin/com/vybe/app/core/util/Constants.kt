package com.vybe.app.core.util

object Constants {
    const val DATABASE_NAME = "vybe_database"
    const val DATABASE_VERSION = 1

    const val DATASTORE_NAME = "vybe_preferences"

    const val AUTH_TOKEN_KEY = "auth_token"
    const val REFRESH_TOKEN_KEY = "refresh_token"
    const val USER_ID_KEY = "user_id"

    const val PAGE_SIZE = 20
    const val INITIAL_LOAD_SIZE = 40

    const val CONNECT_TIMEOUT_SECONDS = 30L
    const val READ_TIMEOUT_SECONDS = 30L
    const val WRITE_TIMEOUT_SECONDS = 30L

    const val IMAGE_MAX_SIZE = 5 * 1024 * 1024 // 5 MB
    const val IMAGE_QUALITY = 85
    const val MAX_IMAGES_PER_LISTING = 10

    const val OTP_LENGTH = 6
    const val OTP_RESEND_DELAY_SECONDS = 60

    const val MANNER_TEMP_DEFAULT = 36.5f
    const val MANNER_TEMP_MIN = 0f
    const val MANNER_TEMP_MAX = 99f

    object DeepLink {
        const val SCHEME = "https"
        const val HOST = "vybe.com"
        const val LISTING_PATH = "/listing/{id}"
        const val PROFILE_PATH = "/profile/{id}"
    }

    object Categories {
        val ALL = listOf(
            "All",
            "Electronics",
            "Fashion",
            "Home",
            "Sports",
            "Books",
            "Automotive",
            "Collectibles",
            "Beauty",
            "Toys",
            "Music",
            "Garden",
        )
    }
}
