package com.explore.gallery.feature.splash

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.explore.gallery.core.designsystem.BrandLogo
import com.explore.gallery.core.designsystem.ExplorePalette
import com.explore.gallery.core.designsystem.ExploreSpacing
import dagger.hilt.android.lifecycle.HiltViewModel

/**
 * Splash screen: brand mark, app name, tagline, and initialization status.
 * Mirrors the Stitch splash_screen design.
 */
@Composable
fun SplashScreen(
    onFinish: () -> Unit,
    viewModel: SplashViewModel = hiltViewModel(),
) {
    val scope = remember { viewModel }

    // Kick off initialization once.
    androidx.compose.runtime.LaunchedEffect(Unit) {
        scope.initialize { onFinish() }
    }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = ExplorePalette.Background,
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = ExploreSpacing.pageMargin, vertical = ExploreSpacing.twoXl),
            verticalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(
                ExploreSpacing.twoXl,
            ),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            // Top system inset spacer
            Spacer(modifier = Modifier.height(ExploreSpacing.xl))

            // Center Brand Mark & Wordmark
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(
                    ExploreSpacing.xl,
                ),
            ) {
                BrandLogo(
                    modifier = Modifier.size(96.dp),
                    tint = ExplorePalette.Primary,
                )
                Text(
                    text = "EXPLORE",
                    style = MaterialTheme.typography.displayLarge,
                    color = MaterialTheme.colorScheme.onBackground,
                )
                Text(
                    text = "Every face has a place.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f),
                )
            }

            // Bottom Initialization Status & gesture bar
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(
                    ExploreSpacing.md,
                ),
            ) {
                Row(
                    modifier = Modifier.width(96.dp),
                    horizontalArrangement = androidx.compose.foundation.layout.Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(1.dp)
                            .background(ExplorePalette.Surface),
                    )
                    Box(
                        modifier = Modifier
                            .width(44.dp)
                            .height(1.dp)
                            .background(ExplorePalette.Primary),
                    )
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(1.dp)
                            .background(ExplorePalette.Surface),
                    )
                }
                Text(
                    text = "On-device face indexing",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f),
                )
                Spacer(modifier = Modifier.height(ExploreSpacing.xl))
                Box(
                    modifier = Modifier
                        .width(40.dp)
                        .height(1.dp)
                        .background(ExplorePalette.Divider),
                )
            }
        }
    }
}
