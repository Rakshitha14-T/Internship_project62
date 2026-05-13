package com.mindmatrix.core.domain.model

import com.google.firebase.Timestamp

/**
 * Shared User model used across both Paryavaran-Kavalu (P80) and Kashta-Kala (P62).
 */
data class User(
    val uid: String = "",
    val displayName: String = "",
    val email: String = "",
    val photoUrl: String = "",
    val createdAt: Timestamp? = null,
    // Shared scoring
    val ecoScore: Int = 0,           // Project 80 — environmental contribution score
    val businessScore: Int = 0,      // Project 62 — carpenter reputation score
    val badges: List<String> = emptyList(),
    val totalReports: Int = 0,
    val totalQuotes: Int = 0
)

/**
 * Lightweight sealed class representing the auth/login state.
 */
sealed class AuthState {
    object Idle : AuthState()
    object Loading : AuthState()
    data class Success(val user: User) : AuthState()
    data class Error(val message: String) : AuthState()
    object LoggedOut : AuthState()
}

/**
 * Generic network/repository result wrapper.
 */
sealed class Result<out T> {
    data class Success<out T>(val data: T) : Result<T>()
    data class Error(val exception: Exception) : Result<Nothing>()
    object Loading : Result<Nothing>()
}
