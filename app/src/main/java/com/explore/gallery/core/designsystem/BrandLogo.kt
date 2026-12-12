package com.explore.gallery.core.designsystem

import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Canvas
import androidx.compose.ui.graphics.drawscope.StrokeCap
import androidx.compose.ui.graphics.drawscope.StrokeJoin
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.layoutDirection

/**
 * EXPLORE brand mark: the abstract face / gallery-frame motif from the Stitch
 * splash screen, rendered as a composable vector graphic.
 *
 * @param size the logo size (default 96.dp, matching the Stitch w-24/h-24 size)
 * @param strokeWidth stroke width in dp
 * @param tint optional tint color (defaults to primary)
 */
@Composable
fun BrandLogo(
    modifier: Modifier = Modifier,
    size: Dp = 96.dp,
    strokeWidth: Dp = 2.5.dp,
    tint: Color = ExplorePalette.Primary,
) {
    BoxWithConstraints(
        modifier = modifier.size(size),
        contentAlignment = Alignment.Center,
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val side = min(size.width, size.height).toPx()
            val sw = strokeWidth.toPx()

            val framePaint = android.graphics.Paint().apply {
                color = tint.toAndroid()
                strokeWidth = sw
                style = android.graphics.Paint.Style.STROKE
                strokeCap = StrokeCap.Round.toAndroid()
                strokeJoin = StrokeJoin.Round.toAndroid()
                isAntiAlias = true
            }
            val facePaint = android.graphics.Paint().apply {
                color = Color(0xFFF5F3FF).toAndroid()
                strokeWidth = sw * 0.9f
                style = android.graphics.Paint.Style.STROKE
                strokeCap = StrokeCap.Round.toAndroid()
                strokeJoin = StrokeJoin.Round.toAndroid()
                isAntiAlias = true
            }
            val eyePaint = android.graphics.Paint().apply {
                color = Color(0xFFA78BFA).toAndroid()
                style = android.graphics.Paint.Style.FILL
                isAntiAlias = true
            }
            val chinPaint = android.graphics.Paint().apply {
                color = tint.toAndroid()
                strokeWidth = sw * 0.9f
                style = android.graphics.Paint.Style.STROKE
                strokeCap = StrokeCap.Round.toAndroid()
                strokeJoin = StrokeJoin.Round.toAndroid()
                isAntiAlias = true
            }

            val cx = side * 0.5f
            val cy = side * 0.5f
            val r = side * 0.179f

            // Outer gallery frame corners (top-left, top-right, bottom-right, bottom-left)
            val cornerR = sw * 2f
            drawArc(
                color = tint,
                startAngle = 180f,
                sweepAngle = 90f,
                useCenter = false,
                topLeft = Offset(side * 0.179f - sw / 2f, side * 0.339f - sw / 2f),
                size = androidx.compose.ui.geometry.Size(cornerR * 2f, cornerR * 2f),
            )
            drawArc(
                color = tint,
                startAngle = 270f,
                sweepAngle = 90f,
                useCenter = false,
                topLeft = Offset(side * 0.339f - sw / 2f, side * 0.25f - sw / 2f),
                size = androidx.compose.ui.geometry.Size(cornerR * 2f, cornerR * 2f),
            )
            drawArc(
                color = tint,
                startAngle = 0f,
                sweepAngle = 90f,
                useCenter = false,
                topLeft = Offset(side * 0.661f - sw / 2f, side * 0.25f - sw / 2f),
                size = androidx.compose.ui.geometry.Size(cornerR * 2f, cornerR * 2f),
            )
            drawArc(
                color = tint,
                startAngle = 90f,
                sweepAngle = 90f,
                useCenter = false,
                topLeft = Offset(side * 0.821f - sw / 2f, side * 0.339f - sw / 2f),
                size = androidx.compose.ui.geometry.Size(cornerR * 2f, cornerR * 2f),
            )
            drawArc(
                color = tint,
                startAngle = 0f,
                sweepAngle = 90f,
                useCenter = false,
                topLeft = Offset(side * 0.821f - sw / 2f, side * 0.661f - sw / 2f),
                size = androidx.compose.ui.geometry.Size(cornerR * 2f, cornerR * 2f),
            )
            drawArc(
                color = tint,
                startAngle = 270f,
                sweepAngle = 90f,
                useCenter = false,
                topLeft = Offset(side * 0.661f - sw / 2f, side * 0.75f - sw / 2f),
                size = androidx.compose.ui.geometry.Size(cornerR * 2f, cornerR * 2f),
            )
            drawArc(
                color = tint,
                startAngle = 180f,
                sweepAngle = 90f,
                useCenter = false,
                topLeft = Offset(side * 0.339f - sw / 2f, side * 0.75f - sw / 2f),
                size = androidx.compose.ui.geometry.Size(cornerR * 2f, cornerR * 2f),
            )
            drawArc(
                color = tint,
                startAngle = 90f,
                sweepAngle = 90f,
                useCenter = false,
                topLeft = Offset(side * 0.179f - sw / 2f, side * 0.661f - sw / 2f),
                size = androidx.compose.ui.geometry.Size(cornerR * 2f, cornerR * 2f),
            )

            // Abstract face contour (eyebrow arc)
            val facePath = Path().apply {
                addArc(
                    cx - r,
                    cy - r * 0.85f,
                    cx + r,
                    cy + r * 0.85f,
                    180f,
                    180f,
                )
            }
            drawPath(
                path = facePath,
                color = Color(0xFFF5F3FF),
                strokeWidth = sw * 0.9f,
                style = android.graphics.Paint.Style.STROKE,
                cap = StrokeCap.Round,
                join = StrokeJoin.Round,
            )

            // Eyes
            drawCircle(
                color = Color(0xFFA78BFA),
                center = Offset(side * 0.42f, side * 0.438f),
                radius = sw * 0.7f,
            )
            drawCircle(
                color = Color(0xFFA78BFA),
                center = Offset(side * 0.58f, side * 0.438f),
                radius = sw * 0.7f,
            )

            // Nose contour
            val nosePath = Path().apply {
                moveTo(side * 0.5f, side * 0.438f)
                lineTo(side * 0.464f, side * 0.545f)
            }
            drawPath(
                path = nosePath,
                color = Color(0xFFF5F3FF),
                strokeWidth = sw * 0.8f,
                style = android.graphics.Paint.Style.STROKE,
                cap = StrokeCap.Round,
                join = StrokeJoin.Round,
            )

            // Chin / mouth contour
            val chinPath = Path().apply {
                addArc(
                    cx - r,
                    side * 0.516f - r,
                    cx + r,
                    side * 0.516f + r,
                    180f,
                    180f,
                )
            }
            drawPath(
                path = chinPath,
                color = tint,
                strokeWidth = sw * 0.9f,
                style = android.graphics.Paint.Style.STROKE,
                cap = StrokeCap.Round,
                join = StrokeJoin.Round,
            )
        }
    }
}

// Helpers to convert Compose types to Android framework types.
private fun Color.toAndroid(): android.graphics.Color =
    android.graphics.Color.argb((alpha * 255).toInt(), (red * 255).toInt(), (green * 255).toInt(), (blue * 255).toInt())

private fun StrokeCap.toAndroid(): android.graphics.Paint.Cap = when (this) {
    StrokeCap.Butt -> android.graphics.Paint.Cap.BUTT
    StrokeCap.Round -> android.graphics.Paint.Cap.ROUND
    StrokeCap.Square -> android.graphics.Paint.Cap.SQUARE
}

private fun StrokeJoin.toAndroid(): android.graphics.Paint.Join = when (this) {
    StrokeJoin.Miter -> android.graphics.Paint.Join.MITER
    StrokeJoin.Round -> android.graphics.Paint.Join.ROUND
    StrokeJoin.Bevel -> android.graphics.Paint.Join.BEVEL
}
