package com.petvision.app.ui.components

import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.selection.toggleable
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.dropShadow
import androidx.compose.ui.draw.innerShadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.graphics.shadow.Shadow
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp

/*
 * ---------------------------------------------------------
 * CLAYMORPHISM
 *
 * Clay look = rounded, puffy surface made from three layers:
 *   1. a soft outer drop shadow (lifts the surface off the page),
 *   2. a light inner highlight on the top-left edge,
 *   3. a darker inner shade on the bottom-right edge.
 * Pressed surfaces flatten slightly and shrink a little ("squish").
 *
 * Uses Compose's built-in Modifier.dropShadow / innerShadow
 * (Compose UI 1.9+), so no extra dependency is needed.
 * ---------------------------------------------------------
 */

object ClayDefaults {

    val CardShape = RoundedCornerShape(26.dp)
    val SmallShape = RoundedCornerShape(18.dp)
    val PillShape = RoundedCornerShape(50)

    /** Default navy-tinted shadow; reads well on the app's blue and yellow pages. */
    val ShadowColor = Color(0xFF1E3A5F)

    val ButtonContainer = Color(0xFF135496)
    val ButtonContent = Color.White

    val ChevronBackground = Color(0xFFB1D7FD)
    val ChevronTint = Color(0xFF135496)
}

/** How "puffy" a clay surface is. */
enum class ClayDepth(
    val dropRadius: Dp,
    val dropOffset: Dp,
    val dropAlpha: Float,
    val innerRadius: Dp,
    val innerOffset: Dp
) {
    /** Cards and large containers. */
    Raised(dropRadius = 14.dp, dropOffset = 5.dp, dropAlpha = 0.12f, innerRadius = 8.dp, innerOffset = 3.dp),

    /** Buttons, chips, icon tiles. */
    Soft(dropRadius = 8.dp, dropOffset = 3.dp, dropAlpha = 0.13f, innerRadius = 6.dp, innerOffset = 2.dp),

    /** Pressed / selected-inset look: almost no lift, deeper inner shade. */
    Pressed(dropRadius = 3.dp, dropOffset = 1.dp, dropAlpha = 0.08f, innerRadius = 6.dp, innerOffset = 2.dp)
}

/**
 * How strong the clay effect is. [Subtle] keeps the clay look (rounded fill, soft
 * edge highlight/shade, small lift) but much flatter, for screens where the full
 * puffy 3D look is too much (Quiz & Activities, per the client).
 */
enum class ClayStyle(
    val dropRadiusScale: Float,
    val dropOffsetScale: Float,
    val dropAlphaScale: Float,
    val innerScale: Float,
    val innerAlphaScale: Float
) {
    Puffy(1f, 1f, 1f, 1f, 1f),
    Subtle(dropRadiusScale = 0.6f, dropOffsetScale = 0.4f, dropAlphaScale = 0.6f, innerScale = 0.6f, innerAlphaScale = 0.35f)
}

/** Clay style for everything drawn inside; provide [ClayStyle.Subtle] to flatten a screen. */
val LocalClayStyle = staticCompositionLocalOf { ClayStyle.Puffy }

/**
 * Applies the clay surface (shadow + fill + inner highlight/shade) and clips to [shape].
 * Put size/padding modifiers before this and content padding after it.
 * The strength follows [LocalClayStyle].
 */
fun Modifier.clay(
    shape: Shape,
    color: Color,
    depth: ClayDepth = ClayDepth.Raised,
    shadowColor: Color = ClayDefaults.ShadowColor
): Modifier =
    composed {
        claySurface(shape, color, depth, shadowColor, LocalClayStyle.current)
    }

private fun Modifier.claySurface(
    shape: Shape,
    color: Color,
    depth: ClayDepth,
    shadowColor: Color,
    style: ClayStyle
): Modifier {

    // Dark fills need a gentler highlight, otherwise the edge looks chalky.
    val highlightAlpha = (if (color.luminance() > 0.4f) 0.42f else 0.14f) * style.innerAlphaScale
    val shadeAlpha = (if (depth == ClayDepth.Pressed) 0.10f else 0.06f) * style.innerAlphaScale
    val dropOffset = depth.dropOffset * style.dropOffsetScale
    val innerRadius = depth.innerRadius * style.innerScale
    val innerOffset = depth.innerOffset * style.innerScale

    return this
        .dropShadow(
            shape = shape,
            shadow =
                Shadow(
                    radius = depth.dropRadius * style.dropRadiusScale,
                    color = shadowColor.copy(alpha = depth.dropAlpha * style.dropAlphaScale),
                    offset = DpOffset(dropOffset * 0.5f, dropOffset)
                )
        )
        .clip(shape)
        .background(color)
        .innerShadow(
            shape = shape,
            shadow =
                Shadow(
                    radius = innerRadius,
                    color = Color.White.copy(alpha = highlightAlpha),
                    offset = DpOffset(innerOffset, innerOffset)
                )
        )
        .innerShadow(
            shape = shape,
            shadow =
                Shadow(
                    radius = innerRadius,
                    color = Color.Black.copy(alpha = shadeAlpha),
                    offset = DpOffset(-innerOffset, -innerOffset)
                )
        )
}

/** Scale applied while a clay surface is pressed. */
@Composable
private fun pressScale(interactionSource: MutableInteractionSource, enabled: Boolean): Float {

    val pressed by interactionSource.collectIsPressedAsState()

    val scale by
        animateFloatAsState(
            targetValue = if (pressed && enabled) 0.97f else 1f,
            animationSpec = spring(dampingRatio = 0.55f, stiffness = 700f),
            label = "clayPress"
        )

    return scale
}

/** Clay card. Clickable when [onClick] is provided. */
@Composable
fun ClayCard(
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null,
    shape: Shape = ClayDefaults.CardShape,
    color: Color = MaterialTheme.colorScheme.surface,
    depth: ClayDepth = ClayDepth.Raised,
    shadowColor: Color = ClayDefaults.ShadowColor,
    border: BorderStroke? = null,
    enabled: Boolean = true,
    content: @Composable ColumnScope.() -> Unit
) {

    val interactionSource = remember { MutableInteractionSource() }
    val scale = if (onClick != null) pressScale(interactionSource, enabled) else 1f

    Column(
        modifier =
            modifier
                .graphicsLayer {
                    scaleX = scale
                    scaleY = scale
                }
                .clay(shape = shape, color = color, depth = depth, shadowColor = shadowColor)
                .then(if (border != null) Modifier.border(border, shape) else Modifier)
                .then(
                    if (onClick != null) {
                        Modifier.clickable(
                            interactionSource = interactionSource,
                            indication = null,
                            enabled = enabled,
                            role = Role.Button,
                            onClick = onClick
                        )
                    } else {
                        Modifier
                    }
                )
    ) {
        CompositionLocalProvider(
            LocalContentColor provides
                if (color.luminance() > 0.4f) Color(0xFF181712) else Color.White
        ) {
            content()
        }
    }
}

/** Small clay box, e.g. behind an icon or illustration. */
@Composable
fun ClayIconTile(
    color: Color,
    modifier: Modifier = Modifier,
    shape: Shape = ClayDefaults.SmallShape,
    content: @Composable () -> Unit
) {

    Box(
        modifier = modifier.clay(shape = shape, color = color, depth = ClayDepth.Soft),
        contentAlignment = Alignment.Center
    ) {
        content()
    }
}

/** Clay pill button. */
@Composable
fun ClayButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    shape: Shape = ClayDefaults.PillShape,
    containerColor: Color = ClayDefaults.ButtonContainer,
    contentColor: Color = ClayDefaults.ButtonContent,
    disabledContainerColor: Color = Color(0xFFD5DCE5),
    disabledContentColor: Color = Color(0xFF7A8798),
    contentPadding: PaddingValues = PaddingValues(horizontal = 24.dp, vertical = 12.dp),
    content: @Composable RowScope.() -> Unit
) {

    val interactionSource = remember { MutableInteractionSource() }
    val scale = pressScale(interactionSource, enabled)

    Row(
        modifier =
            modifier
                .defaultMinSize(minWidth = 64.dp, minHeight = 48.dp)
                .graphicsLayer {
                    scaleX = scale
                    scaleY = scale
                }
                .clay(
                    shape = shape,
                    color = if (enabled) containerColor else disabledContainerColor,
                    depth = if (enabled) ClayDepth.Soft else ClayDepth.Pressed
                )
                .clickable(
                    interactionSource = interactionSource,
                    indication = null,
                    enabled = enabled,
                    role = Role.Button,
                    onClick = onClick
                )
                .padding(contentPadding),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        CompositionLocalProvider(
            LocalContentColor provides if (enabled) contentColor else disabledContentColor
        ) {
            content()
        }
    }
}

enum class ChevronDirection { Left, Right, Down, Up }

/** Rounded-stroke chevron arrow (replaces the old "›" / "‹" text characters). */
@Composable
fun ChevronIcon(
    modifier: Modifier = Modifier,
    tint: Color = LocalContentColor.current,
    direction: ChevronDirection = ChevronDirection.Right,
    strokeWidth: Dp = 2.6.dp
) {

    Canvas(modifier = modifier.size(14.dp)) {

        val w = size.width
        val h = size.height
        val path =
            Path().apply {
                when (direction) {
                    ChevronDirection.Right -> {
                        moveTo(w * 0.34f, h * 0.16f); lineTo(w * 0.70f, h * 0.50f); lineTo(w * 0.34f, h * 0.84f)
                    }
                    ChevronDirection.Left -> {
                        moveTo(w * 0.66f, h * 0.16f); lineTo(w * 0.30f, h * 0.50f); lineTo(w * 0.66f, h * 0.84f)
                    }
                    ChevronDirection.Down -> {
                        moveTo(w * 0.16f, h * 0.34f); lineTo(w * 0.50f, h * 0.70f); lineTo(w * 0.84f, h * 0.34f)
                    }
                    ChevronDirection.Up -> {
                        moveTo(w * 0.16f, h * 0.66f); lineTo(w * 0.50f, h * 0.30f); lineTo(w * 0.84f, h * 0.66f)
                    }
                }
            }

        drawPath(
            path = path,
            color = tint,
            style = Stroke(width = strokeWidth.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round)
        )
    }
}

/** Chevron inside a small clay circle — used at the end of selectable cards / rows. */
@Composable
fun ClayChevron(
    modifier: Modifier = Modifier,
    tint: Color = ClayDefaults.ChevronTint,
    background: Color = ClayDefaults.ChevronBackground,
    direction: ChevronDirection = ChevronDirection.Right
) {

    Box(
        modifier = modifier.size(34.dp).clay(shape = CircleShape, color = background, depth = ClayDepth.Soft),
        contentAlignment = Alignment.Center
    ) {
        ChevronIcon(tint = tint, direction = direction)
    }
}

/** Round clay back button (left chevron). Pass [direction] = Right for a "next" button. */
@Composable
fun ClayBackButton(
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
    tint: Color = ClayDefaults.ChevronTint,
    background: Color = Color.White,
    direction: ChevronDirection = ChevronDirection.Left,
    onClickLabel: String = if (direction == ChevronDirection.Left) "Back" else "Next"
) {

    val interactionSource = remember { MutableInteractionSource() }
    val scale = pressScale(interactionSource, enabled = true)

    Box(
        modifier =
            modifier
                .size(44.dp)
                .graphicsLayer {
                    scaleX = scale
                    scaleY = scale
                }
                .clay(shape = CircleShape, color = background, depth = ClayDepth.Soft)
                .clickable(
                    interactionSource = interactionSource,
                    indication = null,
                    role = Role.Button,
                    onClickLabel = onClickLabel,
                    onClick = onBack
                ),
        contentAlignment = Alignment.Center
    ) {
        ChevronIcon(tint = tint, direction = direction, modifier = Modifier.size(16.dp))
    }
}

/** Clay toggle switch: inset track with a raised white thumb. */
@Composable
fun ClaySwitch(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
    checkedTrackColor: Color = ClayDefaults.ButtonContainer,
    uncheckedTrackColor: Color = Color(0xFFDCE3EC)
) {

    val thumbOffset by
        animateDpAsState(
            targetValue = if (checked) 24.dp else 0.dp,
            animationSpec = spring(dampingRatio = 0.6f, stiffness = 600f),
            label = "claySwitchThumb"
        )

    val trackColor by
        animateColorAsState(
            targetValue = if (checked) checkedTrackColor else uncheckedTrackColor,
            label = "claySwitchTrack"
        )

    Box(
        modifier =
            modifier
                .size(width = 56.dp, height = 32.dp)
                .clay(shape = ClayDefaults.PillShape, color = trackColor, depth = ClayDepth.Pressed)
                .toggleable(
                    value = checked,
                    role = Role.Switch,
                    onValueChange = onCheckedChange
                )
                .padding(4.dp)
    ) {
        Box(
            modifier =
                Modifier
                    .offset(x = thumbOffset)
                    .size(24.dp)
                    .clay(shape = CircleShape, color = Color.White, depth = ClayDepth.Soft)
        )
    }
}

/** Clay progress bar: inset track with a raised, rounded fill. [progress] is 0f..1f. */
@Composable
fun ClayProgressBar(
    progress: Float,
    modifier: Modifier = Modifier,
    color: Color = ClayDefaults.ButtonContainer,
    trackColor: Color = Color.White
) {

    val animatedProgress by
        animateFloatAsState(
            targetValue = progress.coerceIn(0f, 1f),
            label = "clayProgress"
        )

    Box(
        modifier =
            modifier
                .height(14.dp)
                .clay(shape = ClayDefaults.PillShape, color = trackColor, depth = ClayDepth.Pressed)
                .padding(3.dp)
    ) {
        if (animatedProgress > 0f) {
            Box(
                modifier =
                    Modifier
                        .fillMaxWidth(animatedProgress)
                        .fillMaxHeight()
                        .clay(shape = ClayDefaults.PillShape, color = color, depth = ClayDepth.Soft)
            )
        }
    }
}
