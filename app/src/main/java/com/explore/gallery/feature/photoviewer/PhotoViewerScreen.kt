package com.explore.gallery.feature.photoviewer

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.explore.gallery.core.designsystem.ExplorePalette
import com.explore.gallery.core.designsystem.ExploreSpacing
import coil.compose.rememberImagePainter
import coil.request.ImageRequest
import dagger.hilt.android.lifecycle.HiltViewModel

/**
 * Photo Viewer screen (mock for Phase 1). Displays a single photo with its
 * metadata and detected faces.
 */
@Composable
fun PhotoViewerScreen(
    photoId: String,
    viewModel: PhotoViewerViewModel = hiltViewModel(),
) {
    val photo = remember(photoId) { viewModel.getPhoto(photoId) }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background,
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            TopAppBar()

            if (photo == null) {
                EmptyPhoto()
            } else {
                PhotoContent(photo = photo)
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
            text = "Photo",
            style = MaterialTheme.typography.headlineLarge,
            color = MaterialTheme.colorScheme.onBackground,
        )
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(ExploreSpacing.sm),
        ) {
            ActionIcon(
                onClick = { /* favorite */ },
                icon = "favorite",
            )
            ActionIcon(
                onClick = { /* info */ },
                icon = "info",
            )
        }
    }
}

@Composable
private fun ActionIcon(onClick: () -> Unit, icon: String) {
    androidx.compose.material3.IconButton(
        onClick = onClick,
    ) {
        androidx.compose.material.icons.outlined.Icon(
            imageVector = iconVector(icon),
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.size(22.dp),
        )
    }
}

@Composable
private fun EmptyPhoto() {
    com.explore.gallery.core.common.EmptyState(
        modifier = Modifier.fillMaxSize(),
        title = "Photo not found",
        description = "This photo could not be loaded.",
        icon = {
            androidx.compose.material.icons.outlined.BrokenImage(
                modifier = Modifier.size(48.dp),
                tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f),
                contentDescription = null,
            )
        },
    )
}

@Composable
private fun PhotoContent(photo: com.explore.gallery.domain.model.Photo) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(ExploreSpacing.lg),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Spacer(modifier = Modifier.height(ExploreSpacing.md))
        androidx.compose.foundation.layout.Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(400.dp)
                .background(ExplorePalette.Surface),
            contentAlignment = Alignment.Center,
        ) {
            val painter = rememberImagePainter(
                request = coil.request.ImageRequest.Builder(
                    androidx.lifecycle.LocalLifecycleOwner.current as androidx.lifecycle.LifecycleOwner
                )
                    .data(photo.uri)
                    .build(),
            )
            androidx.compose.foundation.Image(
                painter = painter,
                contentDescription = photo.title,
                modifier = Modifier.fillMaxSize(),
                contentScale = androidx.compose.foundation.layout.ContentScale.Crop,
            )
        }
        Text(
            text = photo.title ?: "Untitled",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.onBackground,
        )
        Text(
            text = "${photo.faceCount} face${if (photo.faceCount != 1) "s" else ""} detected",
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f),
        )
        Spacer(modifier = Modifier.height(ExploreSpacing.xl))
    }
}

private fun iconVector(name: String): androidx.compose.ui.graphics.vector.ImageVector {
    return when (name) {
        "favorite" -> androidx.compose.material.icons.outlined.Favorite
        "info" -> androidx.compose.material.icons.outlined.Info
        else -> androidx.compose.material.icons.outlined.Home
    }
}
