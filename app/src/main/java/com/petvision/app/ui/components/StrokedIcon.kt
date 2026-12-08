package com.petvision.app.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.geometry.isUnspecified
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.drawscope.translate
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import kotlin.math.cos
import kotlin.math.roundToInt
import kotlin.math.sin

/** True while the app uses its dark appearance. */
@Composable
fun isDarkAppearance(): Boolean =
    MaterialTheme.colorScheme.background.luminance() < 0.5f

/**
 * Illustrated icon with the Figma dark-mode look: a white stroke traced around the
 * art so it stands out on dark cards. In the light appearance it is a plain image.
 *
 * The stroke is the icon's own silhouette tinted white and drawn behind it at small
 * offsets all around, so it follows the shape of any transparent PNG/WebP.
 */
@Composable
fun StrokedIcon(
    @DrawableRes iconRes: Int,
    modifier: Modifier = Modifier,
    contentDescription: String? = null,
    contentScale: ContentScale = ContentScale.Fit,
    strokeWidth: Dp = 2.dp,
    strokeColor: Color = Color.White,
    showStroke: Boolean = isDarkAppearance()
) {
    StrokedIcon(
        painter = painterResource(iconRes),
        modifier = modifier,
        contentDescription = contentDescription,
        contentScale = contentScale,
        strokeWidth = strokeWidth,
        strokeColor = strokeColor,
        showStroke = showStroke
    )
}

@Composable
fun StrokedIcon(
    painter: Painter,
    modifier: Modifier = Modifier,
    contentDescription: String? = null,
    contentScale: ContentScale = ContentScale.Fit,
    strokeWidth: Dp = 2.dp,
    strokeColor: Color = Color.White,
    showStroke: Boolean = isDarkAppearance()
) {
    val strokeModifier =
        if (!showStroke) {
            Modifier
        } else {
            Modifier.drawBehind {
                val src = painter.intrinsicSize
                if (src.isUnspecified || src.width <= 0f || src.height <= 0f) return@drawBehind

                // Same placement Image uses: scaled by contentScale, centred.
                val scale = contentScale.computeScaleFactor(src, size)
                val dst = Size(src.width * scale.scaleX, src.height * scale.scaleY)
                val origin =
                    Alignment.Center.align(
                        IntSize(dst.width.roundToInt(), dst.height.roundToInt()),
                        IntSize(size.width.roundToInt(), size.height.roundToInt()),
                        layoutDirection
                    )

                val r = strokeWidth.toPx()
                val tint = ColorFilter.tint(strokeColor)
                for (step in 0 until StrokeSteps) {
                    val angle = step * (2 * Math.PI / StrokeSteps)
                    translate(
                        left = origin.x + (cos(angle) * r).toFloat(),
                        top = origin.y + (sin(angle) * r).toFloat()
                    ) {
                        with(painter) { draw(dst, colorFilter = tint) }
                    }
                }
            }
        }

    Image(
        painter = painter,
        contentDescription = contentDescription,
        contentScale = contentScale,
        modifier = modifier.then(strokeModifier)
    )
}

private const val StrokeSteps = 16
