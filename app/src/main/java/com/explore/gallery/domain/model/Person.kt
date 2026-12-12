package com.explore.gallery.domain.model

/**
 * A recognized person cluster (mock domain model for Phase 1).
 */
data class Person(
    val id: String,
    val name: String,
    val photoCount: Int,
    val avatarPhotoId: String?,
    val isPinned: Boolean = false,
    val isNamed: Boolean = true,
)
