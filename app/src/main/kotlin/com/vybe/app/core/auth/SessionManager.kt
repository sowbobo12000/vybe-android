package com.vybe.app.core.auth

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import javax.inject.Inject
import javax.inject.Singleton

@Serializable
data class SessionUser(
    val id: String,
    val displayName: String,
    val avatarUrl: String?,
    val phone: String?,
    val email: String?,
)

@Singleton
class SessionManager @Inject constructor(
    private val dataStore: DataStore<Preferences>,
    private val tokenManager: TokenManager,
    private val json: Json,
) {
    companion object {
        private val SESSION_USER_KEY = stringPreferencesKey("session_user")
    }

    val currentUser: Flow<SessionUser?> = dataStore.data.map { preferences ->
        preferences[SESSION_USER_KEY]?.let { userJson ->
            runCatching { json.decodeFromString<SessionUser>(userJson) }.getOrNull()
        }
    }

    val isLoggedIn: Flow<Boolean> = tokenManager.isLoggedIn

    suspend fun getCurrentUser(): SessionUser? {
        val userJson = dataStore.data.first()[SESSION_USER_KEY] ?: return null
        return runCatching { json.decodeFromString<SessionUser>(userJson) }.getOrNull()
    }

    suspend fun saveSession(user: SessionUser, accessToken: String, refreshToken: String) {
        tokenManager.saveTokens(accessToken, refreshToken)
        dataStore.edit { preferences ->
            preferences[SESSION_USER_KEY] = json.encodeToString(SessionUser.serializer(), user)
        }
    }

    suspend fun clearSession() {
        tokenManager.clearTokens()
        dataStore.edit { preferences ->
            preferences.remove(SESSION_USER_KEY)
        }
    }

    suspend fun updateUser(user: SessionUser) {
        dataStore.edit { preferences ->
            preferences[SESSION_USER_KEY] = json.encodeToString(SessionUser.serializer(), user)
        }
    }
}
