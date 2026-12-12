package com.explore.gallery.core.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.navigation.NavHost
import androidx.compose.navigation.composable
import androidx.compose.navigation.navArgument
import androidx.compose.navigation.rememberNavController
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.explore.gallery.core.designsystem.ExplorePalette
import com.explore.gallery.core.designsystem.ExploreSpacing
import com.explore.gallery.feature.gallery.GalleryScreen
import com.explore.gallery.feature.onboarding.OnboardingScreen
import com.explore.gallery.feature.people.PeopleScreen
import com.explore.gallery.feature.photoviewer.PhotoViewerScreen
import com.explore.gallery.feature.persondetails.PersonDetailsScreen
import com.explore.gallery.feature.scanning.ScanningScreen
import com.explore.gallery.feature.settings.SettingsScreen
import com.explore.gallery.feature.splash.SplashScreen
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.viewmodel.compose.viewModel

/**
 * Root navigation shell for EXPLORE.
 *
 * Hosts the NavHost and the persistent bottom navigation bar (Home / People /
 * Albums / Search). Screens are wired with mock ViewModels in Phase 1; real
 * ViewModels replace them in Phase 4 integration.
 */
@Composable
fun ExploreApp() {
    val navController = rememberNavController()

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            BottomNav(navController = navController)
        },
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = NavRoutes.splash,
            modifier = Modifier.padding(padding),
        ) {
            composable(NavRoutes.splash) {
                SplashScreen(onFinish = { navController.navigate(NavRoutes.gallery) })
            }
            composable(NavRoutes.onboarding) {
                OnboardingScreen(
                    onFinish = { navController.navigate(NavRoutes.gallery) },
                )
            }
            composable(NavRoutes.gallery) {
                GalleryScreen()
            }
            composable(NavRoutes.people) {
                PeopleScreen()
            }
            composable(NavRoutes.personDetails) { backStackEntry ->
                val personId: String = backStackEntry.arguments?.getString("personId") ?: ""
                PersonDetailsScreen(personId = personId)
            }
            composable(NavRoutes.photoViewer) { backStackEntry ->
                val photoId: String = backStackEntry.arguments?.getString("photoId") ?: ""
                PhotoViewerScreen(photoId = photoId)
            }
            composable(NavRoutes.scanning) {
                ScanningScreen()
            }
            composable(NavRoutes.settings) {
                SettingsScreen()
            }
        }
    }
}

/**
 * Bottom navigation bar matching the Stitch shell: 72dp height, surface fill,
 * divider top border, active tab in primary-dark container.
 */
@Composable
private fun BottomNav(
    navController: androidx.compose.navigation.NavHostController,
) {
    val items = listOf(
        BottomNavItem(route = NavRoutes.gallery, label = "Home", icon = "home"),
        BottomNavItem(route = NavRoutes.people, label = "People", icon = "group"),
        BottomNavItem(route = NavRoutes.scanning, label = "Albums", icon = "photo_library"),
        BottomNavItem(route = NavRoutes.settings, label = "Search", icon = "search"),
    )

    var selectedRoute by remember { mutableStateOf(NavRoutes.gallery) }

    androidx.compose.material3.Surface(
        modifier = androidx.compose.foundation.layout.fillMaxWidth()
            .height(72.dp)
            .padding(top = 8.dp),
        color = ExplorePalette.Surface,
    ) {
        androidx.compose.foundation.layout.Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = androidx.compose.foundation.layout.Arrangement.SpaceEvenly,
            verticalAlignment = androidx.compose.ui.Alignment.CenterVertically,
        ) {
            items.forEach { item ->
                val selected = selectedRoute == item.route
                val contentColor = if (selected) ExplorePalette.PrimaryDark else ExplorePalette.TextSecondary

                androidx.compose.foundation.layout.Box(
                    modifier = Modifier
                        .weight(1f)
                        .padding(horizontal = 4.dp)
                        .clickable {
                            selectedRoute = item.route
                            navController.navigate(item.route) {
                                popUpTo(navController.graph.findStartDestination().route) {
                                    inclusive = true
                                }
                                launchSingleTop = true
                            }
                        },
                    contentAlignment = androidx.compose.ui.Alignment.Center,
                ) {
                    androidx.compose.material3.Icon(
                        imageVector = iconVector(item.icon),
                        contentDescription = item.label,
                        tint = contentColor,
                        modifier = Modifier.size(22.dp),
                    )
                    androidx.compose.foundation.layout.Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = item.label,
                        style = androidx.compose.material3.MaterialTheme.typography.labelSmall,
                        color = contentColor,
                        modifier = Modifier.align(androidx.compose.ui.Alignment.CenterHorizontally),
                    )
                }
            }
        }
    }
}

private fun iconVector(name: String): androidx.compose.ui.graphics.vector.ImageVector {
    return when (name) {
        "home" -> androidx.compose.material.icons.outlined.Home
        "group" -> androidx.compose.material.icons.outlined.Group
        "photo_library" -> androidx.compose.material.icons.outlined.PhotoLibrary
        "search" -> androidx.compose.material.icons.outlined.Search
        "face_retouching_natural" -> androidx.compose.material.icons.outlined.FaceRetouchingNatural
        "tune" -> androidx.compose.material.icons.outlined.Tune
        else -> androidx.compose.material.icons.outlined.Home
    }
}

private data class BottomNavItem(
    val route: String,
    val label: String,
    val icon: String,
)
