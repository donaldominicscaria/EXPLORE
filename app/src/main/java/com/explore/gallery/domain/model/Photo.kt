package com.explore.gallery.domain.model

/**
 * A photo reference (mock domain model for Phase 1).
 *
 * Stores a reference to an accessible photo rather than copying the image.
 */
data class Photo(
    val id: String,
    val title: String?,
    val uri: String,
    val dateTaken: Long,
    val width: Int,
    val height: Int,
    val faceCount: Int = 0,
    val isFavorite: Boolean = false,
    val category: String = "solo", // "solo" | "group" | "favorites"
)
