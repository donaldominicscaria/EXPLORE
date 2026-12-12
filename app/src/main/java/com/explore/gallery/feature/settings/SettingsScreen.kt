package com.explore.gallery.feature.settings

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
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
 * Settings screen (mock for Phase 1). Scanning and privacy preferences.
 */
@Composable
fun SettingsScreen(
    viewModel: SettingsViewModel = hiltViewModel(),
) {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background,
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            TopAppBar()

            androidx.compose.foundation.layout.Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(
                        horizontal = ExploreSpacing.pageMargin,
                        vertical = ExploreSpacing.md,
                    )
                    .weight(1f),
            ) {
                Text(
                    text = "Scanning",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f),
                )
                SettingRow(
                    title = "Scan new photos automatically",
                    description = "Process newly added photos for faces in the background.",
                    checked = viewModel.scanNewPhotosAutomatically,
                    onCheckedChange = { viewModel.scanNewPhotosAutomatically = it },
                )
                SettingRow(
                    title = "Use cellular data",
                    description = "Allow scanning when not on Wi-Fi.",
                    checked = viewModel.useCellularData,
                    onCheckedChange = { viewModel.useCellularData = it },
                )

                Text(
                    text = "Privacy",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f),
                )
                SettingRow(
                    title = "On-device processing only",
                    description = "All face detection and recognition happens on your device. Photos are never uploaded.",
                    checked = true,
                    onCheckedChange = { },
                    enabled = false,
                )
            }
        }
    }
}

@Composable
private fun TopAppBar() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = ExploreSpacing.pageMargin, vertical = ExploreSpacing.md),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        androidx.compose.material3.IconButton(
            onClick = { /* navigate back */ },
        ) {
            androidx.compose.material.icons.outlined.ArrowBack(
                modifier = Modifier.size(22.dp),
                tint = MaterialTheme.colorScheme.onSurface,
                contentDescription = "Back",
            )
        }
        Text(
            text = "Settings",
            style = MaterialTheme.typography.headlineLarge,
            color = MaterialTheme.colorScheme.onBackground,
        )
        Spacer(modifier = Modifier.size(44.dp))
    }
}

@Composable
private fun SettingRow(
    title: String,
    description: String?,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    enabled: Boolean = true,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = ExploreSpacing.md),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Column(
            modifier = Modifier.weight(1f),
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface.copy(
                    alpha = if (enabled) 1f else 0.5f,
                ),
            )
            description?.let {
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = it,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                )
            }
        }
        Switch(
            checked = checked,
            onCheckedChange = if (enabled) onCheckedChange else null,
            enabled = enabled,
            colors = androidx.compose.material3.SwitchDefaults.colors(
                checkedColor = ExplorePalette.Primary,
                uncheckedColor = ExplorePalette.TextMuted,
            ),
        )
    }
}
