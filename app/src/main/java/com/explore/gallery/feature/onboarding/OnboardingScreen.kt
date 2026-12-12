package com.explore.gallery.feature.onboarding

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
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

private val onboardingPages = listOf(
    OnboardingPage(
        title = "Welcome to EXPLORE",
        body = "Every face has a place. Your photos, organized by the people in them — entirely on your device.",
    ),
    OnboardingPage(
        title = "Automatic face grouping",
        body = "We detect faces in your photos and cluster recurring faces into person collections. No uploads, ever.",
    ),
    OnboardingPage(
        title = "You stay in control",
        body = "Name people, fix groupings, and merge or split clusters whenever you like.",
    ),
)

private data class OnboardingPage(val title: String, val body: String)

/**
 * Onboarding screen (mock for Phase 1). Three informational pages, then proceed
 * to the gallery.
 */
@Composable
fun OnboardingScreen(
    onFinish: () -> Unit,
    viewModel: OnboardingViewModel = hiltViewModel(),
) {
    val page = remember { viewModel.currentPage }
    val current = onboardingPages[page]

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = ExplorePalette.Background,
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = ExploreSpacing.pageMargin, vertical = ExploreSpacing.twoXl),
            verticalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(
                ExploreSpacing.xl,
            ),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Spacer(modifier = Modifier.height(ExploreSpacing.xl))
            BrandLogo(modifier = Modifier.size(80.dp), tint = ExplorePalette.Primary)

            Text(
                text = current.title,
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onBackground,
                textAlign = androidx.compose.ui.text.TextAlign.Center,
            )
            Spacer(modifier = Modifier.height(ExploreSpacing.md))
            Text(
                text = current.body,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.8f),
                textAlign = androidx.compose.ui.text.TextAlign.Center,
            )

            // Page indicators
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = androidx.compose.foundation.layout.Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                onboardingPages.indices.forEach { index ->
                    Box(
                        modifier = Modifier
                            .size(if (index == page) 8.dp else 6.dp, 6.dp)
                            .background(
                                if (index == page) ExplorePalette.Primary else ExplorePalette.TextSecondary.copy(alpha = 0.3f),
                                shape = androidx.compose.foundation.shape.RoundedCornerShape(3.dp),
                            ),
                    )
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = androidx.compose.foundation.layout.Arrangement.SpaceBetween,
            ) {
                if (page > 0) {
                    Button(
                        onClick = { viewModel.previousPage() },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = ExplorePalette.Surface,
                            contentColor = ExplorePalette.TextPrimary,
                        ),
                    ) {
                        Text(text = "Back")
                    }
                } else {
                    Spacer(modifier = Modifier.size(48.dp, 36.dp))
                }

                if (viewModel.isLastPage) {
                    Button(
                        onClick = onFinish,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = ExplorePalette.PrimaryDark,
                            contentColor = ExplorePalette.OnPrimaryDark,
                        ),
                    ) {
                        Text(text = "Get started")
                    }
                } else {
                    Button(
                        onClick = { viewModel.nextPage() },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = ExplorePalette.PrimaryDark,
                            contentColor = ExplorePalette.OnPrimaryDark,
                        ),
                    ) {
                        Text(text = "Next")
                    }
                }
            }
        }
    }
}
