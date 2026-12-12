package com.explore.gallery.feature.people

import androidx.lifecycle.ViewModel
import com.explore.gallery.domain.model.Person
import com.explore.gallery.feature.common.MockData

/**
 * People screen ViewModel (mock for Phase 1). Exposes named persons, unnamed
 * clusters, and filter/search state.
 */
class PeopleViewModel : ViewModel() {

    val persons = MockData.persons
    val unnamedClusterCount = MockData.unnamedClusters
    val unnamedPhotoCount = MockData.unnamedPhotoCount

    enum class Filter { All, Pinned, MostPhotos }

    private var _selectedFilter = Filter.All
    val selectedFilter: Filter
        get() = _selectedFilter

    fun selectFilter(filter: Filter) {
        _selectedFilter = filter
    }

    val filteredPersons: List<Person>
        get() = when (selectedFilter) {
            Filter.All -> persons
            Filter.Pinned -> persons.filter { it.isPinned }
            Filter.MostPhotos -> persons.sortedByDescending { it.photoCount }
        }

    fun search(query: String): List<Person> {
        if (query.isBlank()) return filteredPersons
        return filteredPersons.filter { it.name.contains(query, ignoreCase = true) }
    }
}
