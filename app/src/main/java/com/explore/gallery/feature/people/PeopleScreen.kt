package com.explore.gallery.feature.people

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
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
import com.explore.gallery.core.common.EmptyState
import com.explore.gallery.core.common.FilterChip
import com.explore.gallery.core.common.PersonAvatar
import com.explore.gallery.core.designsystem.ExplorePalette
import com.explore.gallery.core.designsystem.ExploreSpacing
import com.explore.gallery.domain.model.Person
import com.explore.gallery.feature.common.MockData
import coil.compose.rememberImagePainter
import coil.request.ImageRequest
import dagger.hilt.android.lifecycle.HiltViewModel

/**
 * People screen. Mirrors the Stitch people_face_groups design:
 * top app bar, search input, "Needs a name" cluster card, filter chips, and a
 * 2-column person grid with pinned star badges.
 */
@Composable
fun PeopleScreen(
    viewModel: PeopleViewModel = hiltViewModel(),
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
                // Search input
                SearchBar(onQueryChange = { /* filter handled in Phase 4 */ })

                // Needs a name section
                NeedsNameCard(
                    clusterCount = viewModel.unnamedClusterCount,
                    photoCount = viewModel.unnamedPhotoCount,
                    onNameClick = { /* name cluster */ },
                )

                // Filter chips
                FilterRow(viewModel = viewModel)

                // Face groups grid
                PersonGrid(
                    persons = viewModel.search(""),
                    onPersonClick = { personId -> /* navigate to person details */ },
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
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(ExploreSpacing.md),
        ) {
            androidx.compose.foundation.layout.Box(
                modifier = Modifier
                    .size(40.dp)
                    .background(ExplorePalette.Surface)
                    .border(
                        androidx.compose.foundation.BorderStroke(1.dp, ExplorePalette.Divider),
                        shape = androidx.compose.foundation.shape.RoundedCornerShape(14.dp),
                    )
                    .padding(8.dp),
                contentAlignment = Alignment.Center,
            ) {
                com.explore.gallery.core.designsystem.BrandLogo(
                    modifier = Modifier.size(20.dp),
                    tint = ExplorePalette.Primary,
                )
            }
            Text(
                text = "People",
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
        border = androidx.compose.foundation.BorderStroke(1.dp, ExplorePalette.Divider),
        elevation = 0.dp,
    ) {
        androidx.compose.material.icons.outlined.Icon(
            imageVector = iconVector(icon),
            contentDescription = label,
            tint = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.size(22.dp),
        )
    }
}

@Composable
private fun SearchBar(onQueryChange: (String) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = ExploreSpacing.sm),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        androidx.compose.material3.TextField(
            value = "",
            onValueChange = { onQueryChange(it) },
            modifier = Modifier.fillMaxWidth().heightIn(min = 52.dp),
            placeholder = {
                Text(
                    text = "Search people by name…",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f),
                )
            },
            colors = androidx.compose.material3.TextFieldDefaults.textFieldColors(
                backgroundColor = ExplorePalette.Surface,
            ),
            leadingIcon = {
                androidx.compose.material.icons.outlined.Search(
                    modifier = Modifier
                        .size(20.dp)
                        .padding(start = ExploreSpacing.lg, end = ExploreSpacing.md),
                    tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f),
                    contentDescription = "Search",
                )
            },
            trailingIcon = null,
            singleLine = true,
            textStyle = MaterialTheme.typography.bodyMedium.copy(
                color = MaterialTheme.colorScheme.onSurface,
            ),
            shape = androidx.compose.foundation.shape.RoundedCornerShape(14.dp),
        )
    }
}

@Composable
private fun NeedsNameCard(
    clusterCount: Int,
    photoCount: Int,
    onNameClick: () -> Unit,
) {
    androidx.compose.foundation.layout.Box(
        modifier = Modifier.fillMaxWidth(),
        contentAlignment = Alignment.Center,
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
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(ExploreSpacing.md),
                ) {
                    Row(
                        modifier = Modifier.weight(0.3f),
                        horizontalArrangement = Arrangement.spacedBy(-8.dp),
                    ) {
                        PersonAvatar(
                            modifier = Modifier.size(44.dp),
                            unnamed = true,
                        )
                        PersonAvatar(
                            modifier = Modifier.size(44.dp),
                            unnamed = true,
                        )
                        PersonAvatar(
                            modifier = Modifier.size(44.dp),
                            unnamed = true,
                        )
                    }
                    Column {
                        Text(
                            text = "$photoCount ungrouped photos",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface,
                            fontWeight = androidx.compose.ui.text.font.FontWeight.Medium,
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = "Tap to label or merge",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
                        )
                    }
                }
                Button(
                    onClick = onNameClick,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = ExplorePalette.PrimaryDark,
                        contentColor = ExplorePalette.OnPrimaryDark,
                    ),
                    shape = androidx.compose.foundation.shape.CircleShape,
                    elevation = 0.dp,
                ) {
                    Text(text = "Name")
                }
            }
        }
    }
}

@Composable
private fun FilterRow(viewModel: PeopleViewModel) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(ExploreSpacing.sm),
    ) {
        val filters = listOf(
            Pair("All people", PeopleViewModel.Filter.All),
            Pair("Pinned", PeopleViewModel.Filter.Pinned),
            Pair("Most photos", PeopleViewModel.Filter.MostPhotos),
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
private fun PersonGrid(
    persons: List<Person>,
    onPersonClick: (String) -> Unit,
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.BottomVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Text(
                text = "Face groups",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onBackground,
            )
            Text(
                text = "${persons.size} shown",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f),
            )
        }

        Spacer(modifier = Modifier.height(ExploreSpacing.md))

        // 2-column grid
        val rows = persons.chunked(2)
        rows.forEach { row ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(ExploreSpacing.md),
                verticalAlignment = Alignment.TopVertically,
            ) {
                row.forEach { person ->
                    PersonCard(
                        person = person,
                        onClick = { onPersonClick(person.id) },
                    )
                }
            }
        }
    }
}

@Composable
private fun PersonCard(
    person: Person,
    onClick: () -> Unit,
) {
    Column(
        modifier = Modifier
            .weight(1f)
            .padding(16.dp)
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
                .background(ExplorePalette.Surface, shape = androidx.compose.foundation.shape.RoundedCornerShape(12.dp))
                .border(androidx.compose.foundation.BorderStroke(1.dp, ExplorePalette.Divider), shape = androidx.compose.foundation.shape.RoundedCornerShape(12.dp)),
            contentAlignment = Alignment.Center,
        ) {
            val painter = rememberImagePainter(
                request = ImageRequest.Builder(androidx.lifecycle.LocalLifecycleOwner.current as androidx.lifecycle.LifecycleOwner)
                    .data("drawable://${person.avatarPhotoId ?: "ph_elena"}")
                    .build(),
            )
            androidx.compose.foundation.Image(
                painter = painter,
                contentDescription = person.name,
                modifier = Modifier.fillMaxSize(),
                contentScale = androidx.compose.foundation.layout.ContentScale.Crop,
            )
            if (person.isPinned) {
                StarBadge(modifier = Modifier.align(Alignment.TopEnd))
            }
        }

        Spacer(modifier = Modifier.height(ExploreSpacing.xs))
        Text(
            text = person.name,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurface,
            fontWeight = androidx.compose.ui.text.font.FontWeight.Medium,
            maxLines = 1,
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = "${person.photoCount} photos",
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
        )
    }
}

private fun StarBadge(modifier: Modifier = Modifier) {
    androidx.compose.material3.Surface(
        modifier = modifier.size(28.dp).padding(2.dp),
        shape = androidx.compose.foundation.shape.CircleShape,
        color = ExplorePalette.Background,
        border = androidx.compose.foundation.BorderStroke(
            width = 1.dp,
            color = ExplorePalette.Divider,
        ),
    ) {
        androidx.compose.material.icons.outlined.Star(
            modifier = Modifier.size(15.dp),
            tint = ExplorePalette.TextSecondary,
            contentDescription = "Pinned",
        )
    }
}

private fun iconVector(name: String): androidx.compose.ui.graphics.vector.ImageVector {
    return when (name) {
        "face_retouching_natural" -> androidx.compose.material.icons.outlined.FaceRetouchingNatural
        "tune" -> androidx.compose.material.icons.outlined.Tune
        "search" -> androidx.compose.material.icons.outlined.Search
        else -> androidx.compose.material.icons.outlined.Home
    }
}
