package com.explore.gallery.feature.onboarding

import androidx.lifecycle.ViewModel

/**
 * Onboarding ViewModel (mock for Phase 1). Tracks page position and completion.
 */
class OnboardingViewModel : ViewModel() {
    var currentPage: Int = 0
    private set

    fun nextPage() {
        currentPage = (currentPage + 1).coerceAtMost(2)
    }

    fun previousPage() {
        currentPage = (currentPage - 1).coerceAtLeast(0)
    }

    val isLastPage: Boolean
        get() = currentPage >= 2
}
