package com.explore.gallery.core.navigation

/**
 * Destinations exposed by the navigation shell. Each screen is represented by
 * a route plus optional arguments.
 */
sealed class Screen {
    object Splash : Screen()
    object Onboarding : Screen()
    object Gallery : Screen()
    object People : Screen()
    data class PersonDetails(val personId: String) : Screen()
    data class PhotoViewer(val photoId: String) : Screen()
    object Scanning : Screen()
    object Settings : Screen()
}
