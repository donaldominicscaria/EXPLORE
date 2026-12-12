package com.explore.gallery.feature.persondetails

import androidx.lifecycle.ViewModel
import com.explore.gallery.domain.model.Person
import com.explore.gallery.domain.model.Photo
import com.explore.gallery.feature.common.MockData

/**
 * Person Details ViewModel (mock for Phase 1).
 */
class PersonDetailsViewModel : ViewModel() {

    private val _persons by lazy { MockData.persons.associateBy { it.id } }

    fun getPerson(personId: String): Person? = _persons[personId]

    fun getPhotosForPerson(personId: String): List<Photo> =
        MockData.galleryPhotos.filter { it.id.contains(personId) }
}
