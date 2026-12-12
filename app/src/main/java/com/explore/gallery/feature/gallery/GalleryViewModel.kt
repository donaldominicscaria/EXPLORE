package com.explore.gallery.feature.gallery

import androidx.lifecycle.ViewModel
import com.explore.gallery.domain.model.Photo
import com.explore.gallery.feature.common.MockData

/**
 * Gallery ViewModel (mock for Phase 1). Exposes photos, persons summary, and
 * filter state.
 */
class GalleryViewModel : ViewModel() {

    val photos = MockData.galleryPhotos
    val summaryPhotoCount = MockData.summaryPhotoCount
    val summaryPersonCount = MockData.summaryPersonCount
    val summaryNewClusters = MockData.summaryNewClusters

    enum class Filter { All, GroupShots, Portraits, Favorites }

    private var _selectedFilter = Filter.All
    val selectedFilter: Filter
        get() = _selectedFilter

    fun selectFilter(filter: Filter) {
        _selectedFilter = filter
    }

    val filteredPhotos: List<Photo>
        get() = when (selectedFilter) {
            Filter.All -> photos
            Filter.GroupShots -> photos.filter { it.category.contains("group") }
            Filter.Portraits -> photos.filter { it.category == "solo" }
            Filter.Favorites -> photos.filter { it.isFavorite }
        }
}
