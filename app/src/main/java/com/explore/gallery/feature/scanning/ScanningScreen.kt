package com.explore.gallery.feature.scanning

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.material3.LinearProgressIndicator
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
import com.explore.gallery.core.designsystem.ExplorePalette
import com.explore.gallery.core.designsystem.ExploreSpacing
import dagger.hilt.android.lifecycle.HiltViewModel

/**
 * Scanning screen (mock for Phase 1). Shows scan progress through stages.
 */
@Composable
fun ScanningScreen(
    viewModel: ScanningViewModel = hiltViewModel(),
) {
    val scope = remember { viewModel }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background,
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
            androidx.compose.material.icons.outlined.Scan(
                modifier = Modifier.size(48.dp),
                tint = ExplorePalette.Primary,
                contentDescription = "Scanning",
            )
            Text(
                text = "Scanning your library",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onBackground,
            )
            Text(
                text = viewModel.status,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f),
            )
            Spacer(modifier = Modifier.height(ExploreSpacing.lg))
            LinearProgressIndicator(
                progress = viewModel.progress,
                color = ExplorePalette.Primary,
                modifier = Modifier.fillMaxWidth().height(6.dp),
            )
            Spacer(modifier = Modifier.height(ExploreSpacing.md))
            Text(
                text = "${(viewModel.progress * 100).toInt()}%",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f),
            )
        }
    }
}
