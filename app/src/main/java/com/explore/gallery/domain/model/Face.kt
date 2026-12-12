package com.explore.gallery.domain.model

/**
 * A detected face within a photo (mock domain model for Phase 1).
 */
data class Face(
    val id: String,
    val photoId: String,
    val personId: String?,
    val confidence: Float,
    val boundingBox: android.graphics.RectF,
)
