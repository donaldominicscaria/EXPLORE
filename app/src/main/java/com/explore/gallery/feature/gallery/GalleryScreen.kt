package com.explore.gallery.feature.gallery

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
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
import com.explore.gallery.core.common.FilterChip
import com.explore.gallery.core.common.PersonAvatar
import com.explore.gallery.core.designsystem.BrandLogo
import com.explore.gallery.core.designsystem.ExplorePalette
import com.explore.gallery.core.designsystem.ExploreShapes
import com.explore.gallery.core.designsystem.ExploreSpacing
import com.explore.gallery.domain.model.Photo
import com.explore.gallery.feature.common.MockData
import coil.compose.rememberImagePainter
import coil.request.ImageRequest
import dagger.hilt.android.lifecycle.HiltViewModel

/**
 * Home / Gallery screen. Mirrors the Stitch home_dashboard design:
 * top app bar, AI summary card, horizontal people pills, filter chips, and a
 * 2-column recent-moments grid.
 */
@Composable
fun GalleryScreen(
    viewModel: GalleryViewModel = hiltViewModel(),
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
                verticalArrangement = Arrangement.spacedBy(ExploreSpacing.xl),
            ) {
                // AI Face Organization Summary Card
                SummaryCard(
                    photoCount = viewModel.summaryPhotoCount,
                    personCount = viewModel.summaryPersonCount,
                    newClusters = viewModel.summaryNewClusters,
                    onReviewClick = { /* handled by ViewModel in Phase 4 */ },
                )

                // People / Face Clusters Section
                PeopleSection(onSeeAllClick = { /* navigate to people */ })

                // Filter Chips
                FilterRow(viewModel = viewModel)

                // Recent Moments Grid
                RecentMomentsSection(photos = viewModel.filteredPhotos)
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
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(ExploreSpacing.md),
        ) {
            androidx.compose.foundation.layout.Box(
                modifier = Modifier
                    .size(40.dp)
                    .background(ExplorePalette.Surface)
                    .border(BorderStroke(1.dp, ExplorePalette.Divider), ExploreShapes.medium)
                    .padding(8.dp),
                contentAlignment = Alignment.Center,
            ) {
                com.explore.gallery.core.designsystem.BrandLogo(
                    modifier = Modifier.size(20.dp),
                    tint = ExplorePalette.Primary,
                )
            }
            Text(
                text = "EXPLORE",
                style = MaterialTheme.typography.headlineLarge,
                color = MaterialTheme.colorScheme.onBackground,
            )
        }

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(ExploreSpacing.sm),
        ) {
            IconButton(
                onClick = { /* scan */ },
                label = "Scan for new faces",
                icon = "face_retouching_natural",
            )
            IconButton(
                onClick = { /* settings */ },
                label = "Settings",
                icon = "tune",
            )
        }
    }
}

@Composable
private fun IconButton(
    onClick: () -> Unit,
    label: String,
    icon: String,
) {
    Button(
        onClick = onClick,
        modifier = Modifier.size(44.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = ExplorePalette.Surface,
            contentColor = MaterialTheme.colorScheme.onSurface,
        ),
        shape = androidx.compose.foundation.shape.CircleShape,
        border = BorderStroke(1.dp, ExplorePalette.Divider),
        elevation = 0.dp,
    ) {
        androidx.compose.material3.Icon(
            imageVector = iconVector(icon),
            contentDescription = label,
            tint = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.size(22.dp),
        )
    }
}

@Composable
private fun SummaryCard(
    photoCount: Int,
    personCount: Int,
    newClusters: Int,
    onReviewClick: () -> Unit,
) {
    androidx.compose.foundation.layout.Box(
        modifier = Modifier.fillMaxWidth(),
        contentAlignment = Alignment.TopStart,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(ExploreSpacing.lg),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Row(
                    verticalAlignment = Alignment.TopVertically,
                    horizontalArrangement = Arrangement.spacedBy(ExploreSpacing.md),
                ) {
                    androidx.compose.foundation.layout.Box(
                        modifier = Modifier
                            .size(44.dp)
                            .background(ExplorePalette.ElevatedSurface)
                            .border(BorderStroke(1.dp, ExplorePalette.Divider), ExploreShapes.medium),
                        contentAlignment = Alignment.Center,
                    ) {
                        androidx.compose.material.icons.outlined.AutoAwesome(
                            modifier = Modifier.size(20.dp),
                            tint = ExplorePalette.Secondary,
                            contentDescription = "AI",
                        )
                    }
                    Column {
                        Text(
                            text = "Face library synced",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface,
                            fontWeight = androidx.compose.ui.text.font.FontWeight.Medium,
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = "$photoCount photos grouped across $personCount people",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
                        )
                    }
                }
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(ExploreSpacing.xs),
                ) {
                    Box(
                        modifier = Modifier.size(6.dp, 6.dp)
                            .background(ExplorePalette.Success)
                            .clip(androidx.compose.foundation.shape.CircleShape),
                    )
                    Text(
                        text = "Ready",
                        style = MaterialTheme.typography.labelSmall,
                        color = ExplorePalette.Success,
                    )
                }
            }

            Spacer(modifier = Modifier.height(ExploreSpacing.md))
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = "$newClusters new face clusters need a name",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
                )
                Spacer(modifier = Modifier.weight(1f))
                Button(
                    onClick = onReviewClick,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = ExplorePalette.PrimaryDark,
                        contentColor = ExplorePalette.OnPrimaryDark,
                    ),
                    shape = androidx.compose.foundation.shape.CircleShape,
                    elevation = 0.dp,
                ) {
                    Text(text = "Review")
                }
            }
        }
    }
}

@Composable
private fun PeopleSection(onSeeAllClick: () -> Unit) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = "People",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onBackground,
            )
            androidx.compose.material3.TextButton(
                onClick = onSeeAllClick,
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(ExploreSpacing.xs),
                ) {
                    Text(text = "See all")
                    androidx.compose.material.icons.outlined.ChevronRight(
                        modifier = Modifier.size(18.dp),
                        tint = ExplorePalette.Secondary,
                        contentDescription = null,
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(ExploreSpacing.md))
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            verticalAlignment = Alignment.TopVertically,
            horizontalArrangement = Arrangement.spacedBy(ExploreSpacing.xl),
        ) {
            MockData.persons.forEach { person ->
                PersonPill(person = person, onClick = { /* navigate to person details */ })
            }
            // Unnamed cluster placeholder
            UnnamedPersonPill(onClick = { /* name it */ })
        }
    }
}

@Composable
private fun PersonPill(
    person: com.explore.gallery.domain.model.Person,
    onClick: () -> Unit,
) {
    Column(
        modifier = Modifier
            .size(64.dp)
            .clickable(onClick = onClick),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(ExploreSpacing.sm),
    ) {
        PersonAvatar(
            modifier = Modifier.size(56.dp),
            imagePainter = rememberImagePainter(
                request = ImageRequest.Builder(/* localContext */ androidx.lifecycle.LocalLifecycleOwner.current as androidx.lifecycle.LifecycleOwner)
                    .data("drawable://${person.avatarPhotoId}")
                    .build(),
            ),
            contentDescription = person.name,
            pinned = person.isPinned,
        )
        Text(
            text = person.name,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onBackground,
            maxLines = 1,
        )
        Text(
            text = "${person.photoCount}",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f),
        )
    }
}

@Composable
private fun UnnamedPersonPill(onClick: () -> Unit) {
    Column(
        modifier = Modifier
            .size(64.dp)
            .clickable(onClick = onClick),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(ExploreSpacing.sm),
    ) {
        androidx.compose.foundation.layout.Box(
            modifier = Modifier
                .size(56.dp)
                .background(ExplorePalette.Surface)
                .border(
                    BorderStroke(1.dp, ExplorePalette.Secondary),
                    shape = androidx.compose.foundation.shape.CircleShape,
                    dashPathEffect = android.graphics.DashPathEffect(floatArrayOf(4f, 4f), 0f),
                ),
            contentAlignment = Alignment.Center,
        ) {
            androidx.compose.material.icons.outlined.PersonAdd(
                modifier = Modifier.size(24.dp),
                tint = ExplorePalette.TextSecondary,
                contentDescription = "Add name",
            )
        }
        Text(
            text = "Add name",
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f),
            maxLines = 1,
        )
        Text(
            text = "${MockData.unnamedPhotoCount}",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f),
        )
    }
}

@Composable
private fun FilterRow(viewModel: GalleryViewModel) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(ExploreSpacing.sm),
    ) {
        val filters = listOf(
            Pair("All photos", GalleryViewModel.Filter.All),
            Pair("Group shots", GalleryViewModel.Filter.GroupShots),
            Pair("Portraits", GalleryViewModel.Filter.Portraits),
            Pair("Favorites", GalleryViewModel.Filter.Favorites),
        )
        filters.forEach { (label, filter) ->
            FilterChip(
                label = label,
                selected = viewModel.selectedFilter == filter,
                onClick = { viewModel.selectFilter(filter) },
            )
        }
    }
}

@Composable
private fun RecentMomentsSection(photos: List<Photo>) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.BottomVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Text(
                text = "Recent moments",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onBackground,
            )
            Text(
                text = "Dec 2026",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f),
            )
        }

        Spacer(modifier = Modifier.height(ExploreSpacing.md))

        // 2-column grid
        val rows = photos.chunked(2)
        rows.forEachIndexed { rowIndex, row ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(ExploreSpacing.md),
                verticalAlignment = Alignment.TopVertically,
            ) {
                row.forEach { photo ->
                    GalleryTile(
                        photo = photo,
                        featured = rowIndex == 0 && row.size == 1,
                        onClick = { /* open photo viewer */ },
                    )
                }
            }
        }
    }
}

@Composable
private fun GalleryTile(
    photo: Photo,
    featured: Boolean = false,
    onClick: () -> Unit,
) {
    val columnModifier = Modifier
        .clickable(onClick = onClick)
        .border(
            BorderStroke(1.dp, ExplorePalette.Divider),
            shape = ExploreShapes.large,
        )
        .background(ExplorePalette.CardBackground, shape = ExploreShapes.large)

    if (featured) {
        Column(
            modifier = columnModifier
                .fillMaxWidth()
                .height(132.dp),
        ) {
            PhotoImage(uri = photo.uri, height = 96.dp)
            Spacer(modifier = Modifier.height(ExploreSpacing.md))
            Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = ExploreSpacing.md),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Column {
                    Text(
                        text = photo.title ?: "",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                        fontWeight = androidx.compose.ui.text.font.FontWeight.Medium,
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = photo.faceCount.toString() + " people",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                    )
                }
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(ExploreSpacing.xs),
                ) {
                    androidx.compose.material.icons.outlined.Group(
                        modifier = Modifier.size(14.dp),
                        tint = ExplorePalette.TextSecondary,
                        contentDescription = null,
                    )
                    Text(
                        text = photo.faceCount.toString(),
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                    )
                }
            }
        }
    } else {
        Column(
            modifier = columnModifier
                .weight(1f)
                .height(96.dp),
        ) {
            PhotoImage(uri = photo.uri, height = 64.dp)
            Spacer(modifier = Modifier.height(ExploreSpacing.md))
            Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = ExploreSpacing.md),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Text(
                    text = photo.title ?: "",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontWeight = androidx.compose.ui.text.font.FontWeight.Medium,
                    maxLines = 1,
                )
                Text(
                    text = photo.faceCount.toString() + " faces",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                )
            }
        }
    }
}

@Composable
private fun PhotoImage(uri: String, height: Dp) {
    val painter = rememberImagePainter(
        request = ImageRequest.Builder(androidx.lifecycle.LocalLifecycleOwner.current as androidx.lifecycle.LifecycleOwner)
            .data(uri)
            .build(),
    )
    androidx.compose.foundation.Image(
        painter = painter,
        contentDescription = null,
        modifier = Modifier
            .fillMaxWidth()
            .height(height)
            .clip(ExploreShapes.medium),
        contentScale = androidx.compose.foundation.layout.ContentScale.Crop,
    )
}

private fun iconVector(name: String): androidx.compose.ui.graphics.vector.ImageVector {
    return when (name) {
        "face_retouching_natural" -> androidx.compose.material.icons.outlined.FaceRetouchingNatural
        "tune" -> androidx.compose.material.icons.outlined.Tune
        else -> androidx.compose.material.icons.outlined.Home
    }
}
