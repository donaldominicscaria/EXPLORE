package com.explore.gallery.core.common

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material.icons.outlined.PersonAdd
import androidx.compose.material.icons.outlined.Star
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.explore.gallery.core.designsystem.ExplorePalette
import com.explore.gallery.core.designsystem.ExploreSpacing

/**
 * Standard EXPLORE gallery card. Matches the Stitch card-interactive /
 * card-action variants: card-background fill, divider border, rounded-lg.
 */
@Composable
fun ExploreCard(
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null,
    contentPadding: Dp = 16.dp,
    content: @Composable () -> Unit,
) {
    val cardModifier = Modifier
        .fillMaxWidth()
        .padding(contentPadding)
        .border(
            width = 1.dp,
            color = ExplorePalette.Divider,
            shape = RoundedCornerShape(16.dp),
        )
        .background(
            color = ExplorePalette.CardBackground,
            shape = RoundedCornerShape(16.dp),
        )
        .then(if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier)

    Column(
        modifier = cardModifier,
    ) {
        content()
    }
}

/**
 * Person avatar: circular thumbnail with optional pinned star badge and optional
 * dashed unnamed-cluster placeholder.
 */
@Composable
fun PersonAvatar(
    modifier: Modifier = Modifier,
    imagePainter: androidx.compose.ui.graphics.painter.Painter? = null,
    contentDescription: String? = null,
    size: Dp = 56.dp,
    pinned: Boolean = false,
    unnamed: Boolean = false,
) {
    Box(
        modifier = modifier.size(size),
        contentAlignment = Alignment.Center,
    ) {
        if (unnamed) {
            Surface(
                modifier = Modifier
                    .fillMaxSize()
                    .border(
                        border = androidx.compose.foundation.BorderStroke(
                            width = 1.dp,
                            color = ExplorePalette.Secondary,
                        ),
                    ),
                color = ExplorePalette.Surface,
                shape = CircleShape,
            ) {
                PersonAdd(
                    modifier = Modifier.size(24.dp),
                    tint = ExplorePalette.TextSecondary,
                    contentDescription = contentDescription,
                )
            }
        } else {
            Box(
                modifier = Modifier
                    .size(size)
                    .clip(CircleShape),
                contentAlignment = Alignment.Center,
            ) {
                painter?.let {
                    androidx.compose.foundation.Image(
                        painter = painter,
                        contentDescription = contentDescription,
                        modifier = Modifier.fillMaxSize(),
                        contentScale = androidx.compose.foundation.layout.ContentScale.Crop,
                    )
                }
                if (pinned) {
                    Box(
                        modifier = Modifier
                            .size(28.dp)
                            .padding(2.dp)
                            .align(Alignment.TopEnd),
                        contentAlignment = Alignment.Center,
                    ) {
                        Surface(
                            color = ExplorePalette.Background,
                            shape = CircleShape,
                            modifier = Modifier.fillMaxSize(),
                            border = BorderStroke(1.dp, ExplorePalette.Divider),
                        ) {
                            Star(
                                modifier = Modifier.size(15.dp),
                                tint = ExplorePalette.TextSecondary,
                                contentDescription = "Pinned",
                            )
                        }
                    }
                }
            }
        }
    }
}

/**
 * Filter chip used in horizontal filter rows. Selected state uses
 * primary-dark fill; unselected uses surface + divider border.
 */
@Composable
fun FilterChip(
    modifier: Modifier = Modifier,
    label: String,
    selected: Boolean = false,
    onClick: () -> Unit,
) {
    androidx.compose.material3.Button(
        onClick = onClick,
        modifier = modifier,
        colors = androidx.compose.material3.ButtonDefaults.buttonColors(
            containerColor = if (selected) ExplorePalette.PrimaryDark else ExplorePalette.Surface,
            contentColor = if (selected) ExplorePalette.OnPrimaryDark else ExplorePalette.TextSecondary,
        ),
        shape = RoundedCornerShape(20.dp),
        border = if (selected) null else BorderStroke(1.dp, ExplorePalette.Divider),
        elevation = 0.dp,
    ) {
        Text(
            text = label,
            style = androidx.compose.material3.MaterialTheme.typography.labelMedium,
            fontWeight = androidx.compose.ui.text.font.FontWeight.Medium,
        )
    }
}

/**
 * Action chip (filled primary-dark) used for "Review", "Name" buttons.
 */
@Composable
fun ActionChip(
    modifier: Modifier = Modifier,
    label: String,
    onClick: () -> Unit,
) {
    androidx.compose.material3.Button(
        onClick = onClick,
        modifier = modifier,
        colors = androidx.compose.material3.ButtonDefaults.buttonColors(
            containerColor = ExplorePalette.PrimaryDark,
            contentColor = ExplorePalette.OnPrimaryDark,
        ),
        shape = RoundedCornerShape(20.dp),
        elevation = 0.dp,
    ) {
        Text(
            text = label,
            style = androidx.compose.material3.MaterialTheme.typography.labelMedium,
            fontWeight = androidx.compose.ui.text.font.FontWeight.Medium,
        )
    }
}

/**
 * Generic empty state with icon, title, description, and optional action.
 */
@Composable
fun EmptyState(
    modifier: Modifier = Modifier,
    icon: @Composable () -> Unit,
    title: String,
    description: String? = null,
    onAction: (() -> Unit)? = null,
    actionLabel: String? = null,
) {
    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = androidx.compose.foundation.layout.Arrangement.Center,
    ) {
        icon()
        Spacer(modifier = Modifier.height(ExploreSpacing.md))
        Text(
            text = title,
            style = androidx.compose.material3.MaterialTheme.typography.headlineMedium,
            color = ExplorePalette.TextPrimary,
        )
        description?.let {
            Spacer(modifier = Modifier.height(ExploreSpacing.xs))
            Text(
                text = it,
                style = androidx.compose.material3.MaterialTheme.typography.bodyMedium,
                color = ExplorePalette.TextSecondary,
                textAlign = androidx.compose.ui.text.TextAlign.Center,
            )
        }
        if (onAction != null && actionLabel != null) {
            Spacer(modifier = Modifier.height(ExploreSpacing.lg))
            ActionChip(
                label = actionLabel,
                onClick = onAction,
            )
        }
    }
}

/**
 * Generic loading state with centered progress indicator and label.
 */
@Composable
fun LoadingState(
    modifier: Modifier = Modifier,
    label: String = "Loading…",
) {
    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = androidx.compose.foundation.layout.Arrangement.Center,
    ) {
        androidx.compose.material3.CircularProgressIndicator(
            color = ExplorePalette.Primary,
        )
        Spacer(modifier = Modifier.height(ExploreSpacing.md))
        Text(
            text = label,
            style = androidx.compose.material3.MaterialTheme.typography.bodyMedium,
            color = ExplorePalette.TextSecondary,
        )
    }
}
