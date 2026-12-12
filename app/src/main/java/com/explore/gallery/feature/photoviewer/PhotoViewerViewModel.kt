package com.explore.gallery.feature.photoviewer

import androidx.lifecycle.ViewModel
import com.explore.gallery.domain.model.Photo
import com.explore.gallery.feature.common.MockData

/**
 * Photo Viewer ViewModel (mock for Phase 1).
 */
class PhotoViewerViewModel : ViewModel() {

    fun getPhoto(photoId: String): Photo? =
        MockData.galleryPhotos.find { it.id == photoId }
}
