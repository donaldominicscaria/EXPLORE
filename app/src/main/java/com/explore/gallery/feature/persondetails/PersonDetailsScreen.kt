package com.explore.gallery.feature.persondetails

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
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
import com.explore.gallery.core.common.PersonAvatar
import com.explore.gallery.core.designsystem.ExplorePalette
import com.explore.gallery.core.designsystem.ExploreSpacing
import com.explore.gallery.domain.model.Photo
import coil.compose.rememberImagePainter
import coil.request.ImageRequest
import dagger.hilt.android.lifecycle.HiltViewModel

/**
 * Person Details screen (mock for Phase 1). Shows the person's avatar, name,
 * photo count, and a grid of photos featuring that person.
 */
@Composable
fun PersonDetailsScreen(
    personId: String,
    viewModel: PersonDetailsViewModel = hiltViewModel(),
) {
    val person = remember(personId) { viewModel.getPerson(personId) }
    val photos = remember(personId) { viewModel.getPhotosForPerson(personId) }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background,
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            TopAppBar(person?.name ?: "Person")

            androidx.compose.foundation.layout.Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(
                        horizontal = ExploreSpacing.pageMargin,
                        vertical = ExploreSpacing.md,
                    )
                    .weight(1f),
                verticalArrangement = Arrangement.spacedBy(ExploreSpacing.xl),
            ) {
                if (person == null) {
                    EmptyPerson()
                } else {
                    PersonHeader(person = person)
                    PhotoGrid(photos = photos, onPhotoClick = { /* open photo viewer */ })
                }
            }
        }
    }
}

@Composable
private fun TopAppBar(title: String) {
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
            text = title,
            style = MaterialTheme.typography.headlineLarge,
            color = MaterialTheme.colorScheme.onBackground,
        )
        Spacer(modifier = Modifier.size(44.dp))
    }
}

@Composable
private fun EmptyPerson() {
    com.explore.gallery.core.common.EmptyState(
        modifier = Modifier.fillMaxSize(),
        title = "Person not found",
        description = "This person could not be found.",
        icon = {
            androidx.compose.material.icons.outlined.PersonOff(
                modifier = Modifier.size(48.dp),
                tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f),
                contentDescription = null,
            )
        },
    )
}

@Composable
private fun PersonHeader(person: com.explore.gallery.domain.model.Person) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        PersonAvatar(
            modifier = Modifier.size(88.dp),
            imagePainter = rememberImagePainter(
                request = coil.request.ImageRequest.Builder(
                    androidx.lifecycle.LocalLifecycleOwner.current as androidx.lifecycle.LifecycleOwner
                )
                    .data("drawable://${person.avatarPhotoId ?: "ph_elena"}")
                    .build(),
            ),
            contentDescription = person.name,
            pinned = person.isPinned,
        )
        Spacer(modifier = Modifier.height(ExploreSpacing.md))
        Text(
            text = person.name,
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.onBackground,
        )
        Spacer(modifier = Modifier.height(ExploreSpacing.xs))
        Text(
            text = "${person.photoCount} photos",
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f),
        )
        Spacer(modifier = Modifier.height(ExploreSpacing.lg))
        Row(
            horizontalArrangement = Arrangement.spacedBy(ExploreSpacing.sm),
        ) {
            Button(
                onClick = { /* rename person */ },
                colors = ButtonDefaults.buttonColors(
                    containerColor = ExplorePalette.PrimaryDark,
                    contentColor = ExplorePalette.OnPrimaryDark,
                ),
                shape = androidx.compose.foundation.shape.RoundedCornerShape(14.dp),
                elevation = 0.dp,
            ) {
                Text(text = "Rename")
            }
            Button(
                onClick = { /* merge/split */ },
                colors = ButtonDefaults.buttonColors(
                    containerColor = ExplorePalette.Surface,
                    contentColor = MaterialTheme.colorScheme.onSurface,
                ),
                shape = androidx.compose.foundation.shape.RoundedCornerShape(14.dp),
                border = androidx.compose.foundation.BorderStroke(1.dp, ExplorePalette.Divider),
                elevation = 0.dp,
            ) {
                Text(text = "Merge groups")
            }
        }
    }
}

@Composable
private fun PhotoGrid(
    photos: List<Photo>,
    onPhotoClick: (String) -> Unit,
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        if (photos.isEmpty()) {
            com.explore.gallery.core.common.EmptyState(
                modifier = Modifier.fillMaxSize(),
                title = "No photos yet",
                description = "Photos featuring this person will appear here.",
                icon = {
                    androidx.compose.material.icons.outlined.ImageNotSupported(
                        modifier = Modifier.size(48.dp),
                        tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f),
                        contentDescription = null,
                    )
                },
            )
        } else {
            val rows = photos.chunked(2)
            rows.forEach { row ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(ExploreSpacing.md),
                    verticalAlignment = Alignment.TopVertically,
                ) {
                    row.forEach { photo ->
                        GalleryTile(
                            photo = photo,
                            onClick = { onPhotoClick(photo.id) },
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun GalleryTile(
    photo: com.explore.gallery.domain.model.Photo,
    onClick: () -> Unit,
) {
    Column(
        modifier = Modifier
            .weight(1f)
            .height(132.dp)
            .padding(8.dp)
            .background(ExplorePalette.CardBackground, shape = androidx.compose.foundation.shape.RoundedCornerShape(16.dp))
            .border(
                androidx.compose.foundation.BorderStroke(1.dp, ExplorePalette.Divider),
                shape = androidx.compose.foundation.shape.RoundedCornerShape(16.dp),
            )
            .clickable(onClick = onClick),
    ) {
        androidx.compose.foundation.layout.Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(88.dp)
                .background(ExplorePalette.Surface, shape = androidx.compose.foundation.shape.RoundedCornerShape(12.dp)),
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
        Spacer(modifier = Modifier.height(ExploreSpacing.md))
        Text(
            text = photo.title ?: "Untitled",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurface,
            fontWeight = androidx.compose.ui.text.font.FontWeight.Medium,
            maxLines = 1,
        )
    }
}
