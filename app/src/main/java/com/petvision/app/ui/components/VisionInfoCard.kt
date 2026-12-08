package com.petvision.app.ui.components

import androidx.compose.foundation.layout.heightIn
import androidx.annotation.DrawableRes
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.MutableTransitionState
import androidx.compose.animation.core.tween
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.max
import androidx.compose.ui.unit.sp
import com.petvision.app.ui.theme.PoppinsFontFamily

val VisionInfoBlue = Color(0xFFB1D7FD)
private val InfoTitle = Color(0xFF181712)
private val InfoBody = Color(0xFF1F201D)
private val InfoButton = Color(0xFFFFE14F)
private val InfoButtonText = Color(0xFF135496)

private val InfoButtonHeight = 54.dp
private val InfoButtonBottom = 52.dp

/** Height of the blue bottom info card. */
val VisionInfoCardHeight = 320.dp

/**
 * Figma's blue bottom card: title, optional short text and a yellow pill button.
 * Used by the camera intro, About Vision and Why Contrast Matters screens.
 */
@Composable
fun VisionInfoCard(
    title: String,
    body: String?,
    onButtonClick: () -> Unit,
    modifier: Modifier = Modifier,
    buttonText: String = "Get Started"
) {

    val cardColor =
        if (MaterialTheme.colorScheme.background.luminance() < 0.5f) MaterialTheme.colorScheme.surface else VisionInfoBlue

    Box(
        modifier =
            modifier
                .fillMaxWidth()
                // Grows with larger system fonts instead of clipping its content.
                .heightIn(min = VisionInfoCardHeight)
                .clay(
                    shape = RoundedCornerShape(topStart = 48.dp, topEnd = 48.dp),
                    color = cardColor
                )
    ) {

        // Title and text at the top; the button sits near the bottom of the card, as in
        // the design. The bottom padding reserves the button's space so long text
        // (or large system fonts) grows the card instead of running into the button.
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier =
                Modifier
                    .fillMaxWidth()
                    .padding(start = 28.dp, end = 28.dp, top = 40.dp, bottom = InfoButtonHeight + InfoButtonBottom + 28.dp)
        ) {

            Text(
                text = title,
                style =
                    TextStyle(
                        fontFamily = PoppinsFontFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 26.sp,
                        lineHeight = 34.sp
                    ),
                color = MaterialTheme.colorScheme.onSurface,
                textAlign = TextAlign.Center
            )

            if (!body.isNullOrBlank()) {

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = body,
                    style =
                        TextStyle(
                            fontFamily = PoppinsFontFamily,
                            fontWeight = FontWeight.Normal,
                            fontSize = 16.sp,
                            lineHeight = 24.sp
                        ),
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.widthIn(max = 310.dp)
                )
            }
        }

        ClayButton(
            onClick = onButtonClick,
            containerColor = InfoButton,
            contentColor = InfoButtonText,
            modifier =
                Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = InfoButtonBottom)
                    .width(220.dp)
                    .height(InfoButtonHeight)
        ) {

            Text(
                text = buttonText,
                style =
                    TextStyle(
                        fontFamily = PoppinsFontFamily,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 17.sp
                    )
            )
        }
    }
}

/**
 * Full-screen "photo + blue card" screen from the Figma flows: a pet photo at the top
 * (full width, not zoomed to full height), a clay back button, and [VisionInfoCard]
 * sliding up from the bottom.
 *
 * @param photoAspect width / height of the photo area; null uses the photo's own ratio.
 * @param slideOutBeforeClick when true the card slides back down before [onButtonClick] runs.
 */
@Composable
fun PhotoInfoScreen(
    @DrawableRes photoRes: Int,
    photoDescription: String,
    title: String,
    body: String?,
    onBack: () -> Unit,
    onButtonClick: () -> Unit,
    buttonText: String = "Get Started",
    photoAlignment: Alignment = Alignment.Center,
    photoAspect: Float? = 3f / 4f,
    slideOutBeforeClick: Boolean = false,
    morePhotos: List<Int> = emptyList()
) {

    val pageColor =
        if (MaterialTheme.colorScheme.background.luminance() < 0.5f) MaterialTheme.colorScheme.surface else VisionInfoBlue

    val cardState =
        remember(photoRes) {
            MutableTransitionState(false).apply { targetState = true }
        }

    if (slideOutBeforeClick) {
        // Continue once the slide-down animation has finished.
        LaunchedEffect(cardState.isIdle, cardState.currentState) {
            if (cardState.isIdle && !cardState.currentState && !cardState.targetState) {
                onButtonClick()
            }
        }
    }

    BoxWithConstraints(
        modifier =
            Modifier
                .fillMaxSize()
                .background(pageColor)
    ) {

        val photo = painterResource(photoRes)
        val ratio = photoAspect ?: (photo.intrinsicSize.width / photo.intrinsicSize.height)

        // Full width at the photo's proportion, always reaching a little behind the card
        // so its rounded corners show photo rather than background.
        val photoHeight = max(maxWidth / ratio, maxHeight - VisionInfoCardHeight + 48.dp)

        // Extra photos make the area swipeable; dots sit just above the card.
        PhotoPager(
            photos = listOf(photoRes) + morePhotos,
            description = photoDescription,
            alignment = photoAlignment,
            dotsBottomPadding = photoHeight - (maxHeight - VisionInfoCardHeight) + 14.dp,
            modifier =
                Modifier
                    .fillMaxWidth()
                    .height(photoHeight)
                    .align(Alignment.TopCenter)
        )

        ClayBackButton(
            onBack = onBack,
            modifier =
                Modifier
                    .align(Alignment.TopStart)
                    .padding(start = 16.dp, top = 16.dp)
        )

        AnimatedVisibility(
            visibleState = cardState,
            enter =
                slideInVertically(
                    animationSpec = tween(550, delayMillis = 150, easing = FastOutSlowInEasing),
                    initialOffsetY = { fullHeight -> fullHeight }
                ),
            exit =
                slideOutVertically(
                    animationSpec = tween(400, easing = FastOutSlowInEasing),
                    targetOffsetY = { fullHeight -> fullHeight }
                ),
            modifier = Modifier.align(Alignment.BottomCenter)
        ) {

            VisionInfoCard(
                title = title,
                body = body,
                buttonText = buttonText,
                onButtonClick = {
                    if (slideOutBeforeClick) cardState.targetState = false else onButtonClick()
                }
            )
        }
    }
}
