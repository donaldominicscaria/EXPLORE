package com.explore.gallery.feature.common

import com.explore.gallery.domain.model.Person
import com.explore.gallery.domain.model.Photo

/**
 * Mock data for Phase 1 frontend prototype.
 *
 * Mirrors the Stitch designs: persons Elena Rostova, Marcus Chen, Maya Lin,
 * Sofia Alvarez, Liam Carter, Noah Bennett, plus the gallery grid items.
 * Placeholder photos use the existing ph_*.jpg drawables.
 */
object MockData {

    private val drawablePrefix = "com.explore.gallery:drawable/"

    val persons = listOf(
        Person("1", "Elena Rostova", 148, "ph_elena", isPinned = true),
        Person("2", "Marcus Chen", 86, "ph_marcus", isPinned = true),
        Person("3", "Maya Lin", 64, "ph_maya"),
        Person("4", "Sofia Alvarez", 52, "ph_dinner", isPinned = true),
        Person("5", "Liam Carter", 39, "ph_liam"),
        Person("6", "Noah Bennett", 27, "ph_ridge"),
    )

    val unnamedClusters = 3
    val unnamedPhotoCount = 24

    val galleryPhotos = listOf(
        Photo(
            "p1", "Friday dinner", "$drawablePrefix" + "ph_dinner", 1797000000000, 1600, 1200,
            faceCount = 3, isFavorite = true, category = "group favorites",
        ),
        Photo("p2", "Maya", "$drawablePrefix" + "ph_maya", 1797100000000, 1200, 1600,
            faceCount = 1, isFavorite = true, category = "solo favorites",
        ),
        Photo("p3", "Ridge trail", "$drawablePrefix" + "ph_ridge", 1797200000000, 1200, 1600,
            faceCount = 2, category = "group",
        ),
        Photo("p4", "Marcus", "$drawablePrefix" + "ph_marcus", 1797300000000, 1200, 1600,
            faceCount = 1, category = "solo",
        ),
        Photo("p5", "Liam", "$drawablePrefix" + "ph_liam", 1797400000000, 1200, 1600,
            faceCount = 1, category = "solo",
        ),
        Photo("p6", "Elena", "$drawablePrefix" + "ph_elena", 1797500000000, 1200, 1600,
            faceCount = 1, category = "solo",
        ),
    )

    val summaryPhotoCount = 2418
    val summaryPersonCount = 14
    val summaryNewClusters = 3
}
