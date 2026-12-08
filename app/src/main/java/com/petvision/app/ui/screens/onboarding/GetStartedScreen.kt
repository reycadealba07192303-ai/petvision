package com.petvision.app.ui.screens.onboarding

import androidx.compose.ui.graphics.drawscope.withTransform
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.graphics.drawscope.clipPath
import androidx.compose.ui.layout.onPlaced
import androidx.compose.ui.layout.positionInParent
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import com.petvision.app.ui.components.ClayButton
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.sizeIn
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.CompositingStrategy
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.min
import androidx.compose.ui.unit.sp
import com.petvision.app.R
import com.petvision.app.ui.theme.PoppinsFontFamily
import kotlinx.coroutines.launch

/*
 * Onboarding: 4-slide pager matching the Figma "slide 1–4" frames.
 * Each slide has a solid base colour, a soft white arch behind the pet
 * illustration, and soft white glows near the bottom. Glows are drawn with
 * radial gradients instead of Modifier.blur so they also render on API < 31.
 */
private data class OnboardingPage(
    val background: Color,
    val titleColor: Color,
    val subtitleColor: Color,
    val activeDotColor: Color,
    val title: String,
    val subtitle: String,
    val imageRes: Int
)

private val ArchWhite = Color(0xFFFFF6F4)

private val BlueBackground = Color(0xFFB1D7FD)
private val BlueTitle = Color(0xFF135496)
private val BlueSubtitle = Color(0xFF2361A0)

private val YellowBackground = Color(0xFFFFE14F)
private val YellowTitle = Color(0xFF63410D)
private val YellowSubtitle = Color(0xFF68460E)
private val YellowActiveDot = Color(0xFFF86F03)

private val GetStartedButton = Color(0xFF135496)

private val OnboardingBottomReserve = 120.dp

private val onboardingPages =
    listOf(
        OnboardingPage(
            background = BlueBackground,
            titleColor = BlueTitle,
            subtitleColor = BlueSubtitle,
            activeDotColor = BlueTitle,
            title = "See Through\nTheir Eyes!",
            subtitle = "Discover how cats and dogs see the world differently.",
            imageRes = R.drawable.onboarding_corgi_cat
        ),
        OnboardingPage(
            background = YellowBackground,
            titleColor = YellowTitle,
            subtitleColor = YellowSubtitle,
            activeDotColor = YellowActiveDot,
            title = "Experience\nTheir Vision",
            subtitle = "Explore how the world may look through your pet's eyes using camera filters.",
            imageRes = R.drawable.onboarding_golden_puppy
        ),
        OnboardingPage(
            background = YellowBackground,
            titleColor = YellowTitle,
            subtitleColor = YellowSubtitle,
            activeDotColor = YellowActiveDot,
            title = "Understand\nand Protect",
            subtitle = "Discover fun facts about pet vision and helpful care tips.",
            imageRes = R.drawable.onboarding_orange_cat
        ),
        OnboardingPage(
            background = BlueBackground,
            titleColor = BlueTitle,
            subtitleColor = BlueSubtitle,
            activeDotColor = BlueTitle,
            title = "Play and\nDiscover",
            subtitle = "Test your knowledge with fun quizzes and activities.",
            imageRes = R.drawable.onboarding_cat_dog
        )
    )

@Composable
fun GetStartedScreen(
    onGetStarted: () -> Unit
) {

    val pagerState =
        rememberPagerState(
            initialPage = 0,
            pageCount = { onboardingPages.size }
        )

    val coroutineScope =
        rememberCoroutineScope()

    val currentPage =
        onboardingPages[pagerState.currentPage]

    val isLastPage =
        pagerState.currentPage == onboardingPages.lastIndex

    Box(
        modifier = Modifier.fillMaxSize()
    ) {

        HorizontalPager(
            state = pagerState,
            modifier = Modifier.fillMaxSize()
        ) { page ->

            OnboardingPageContent(page = onboardingPages[page])
        }

        if (!isLastPage) {

            Surface(
                onClick = {
                    coroutineScope.launch {
                        pagerState.animateScrollToPage(
                            onboardingPages.lastIndex
                        )
                    }
                },
                shape = RoundedCornerShape(50),
                color = Color.Transparent,
                border = BorderStroke(1.dp, currentPage.titleColor),
                modifier =
                    Modifier
                        .align(Alignment.TopEnd)
                        .padding(top = 12.dp, end = 20.dp)
            ) {

                // Fixed pill size + density-based text so the Skip pill keeps the
                // design's proportion even when the phone uses a larger font size.
                Box(
                    modifier = Modifier.size(width = 60.dp, height = 28.dp),
                    contentAlignment = Alignment.Center
                ) {

                    Text(
                        text = "Skip",
                        style =
                            TextStyle(
                                fontFamily = PoppinsFontFamily,
                                fontWeight = FontWeight.Medium,
                                fontSize = with(LocalDensity.current) { 13.dp.toSp() }
                            ),
                        color = currentPage.titleColor,
                        maxLines = 1
                    )
                }
            }
        }

        Box(
            modifier =
                Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth()
                    .padding(bottom = 48.dp),
            contentAlignment = Alignment.Center
        ) {

            if (isLastPage) {

                ClayButton(
                    onClick = onGetStarted,
                    containerColor = GetStartedButton,
                    contentColor = Color.White,
                    modifier =
                        Modifier
                            .width(186.dp)
                            .height(46.dp)
                ) {

                    Text(
                        text = "Get Started",
                        style =
                            TextStyle(
                                fontFamily = PoppinsFontFamily,
                                fontWeight = FontWeight.Medium,
                                fontSize = 14.sp
                            )
                    )
                }

            } else {

                OnboardingPageIndicator(
                    currentPage = pagerState.currentPage,
                    activeColor = currentPage.activeDotColor
                )
            }
        }
    }
}

@Composable
private fun OnboardingPageContent(
    page: OnboardingPage
) {

    BoxWithConstraints(
        modifier =
            Modifier
                .fillMaxSize()
                .drawBehind { drawOnboardingBackground(page.background) }
    ) {

        val imageSize = min(maxWidth * 0.94f, maxHeight * 0.45f)
        val topGap = maxHeight * 0.16f
        val pageWidthPx = constraints.maxWidth.toFloat()
        val pageHeightPx = constraints.maxHeight.toFloat()

        // Where the illustration sits on the page, so the soft eye mask lines up with the background.
        var imageOffset by remember { mutableStateOf(Offset.Zero) }
        val pawGap = maxHeight * 0.02f

        Column(
            modifier =
                Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Spacer(modifier = Modifier.height(topGap))

            Image(
                painter = painterResource(page.imageRes),
                contentDescription = null,
                contentScale = ContentScale.Fit,
                modifier =
                    Modifier
                        .weight(1f, fill = false)
                        .sizeIn(maxWidth = imageSize, maxHeight = imageSize)
                        .aspectRatio(1f)
                        .onPlaced { imageOffset = it.positionInParent() }
                        .softEyeMask(pageWidthPx, pageHeightPx) { imageOffset }
            )

            Spacer(modifier = Modifier.height(pawGap))

            PawIcon(
                color = page.titleColor,
                modifier = Modifier.size(width = 42.dp, height = 40.dp)
            )

            Spacer(modifier = Modifier.height(14.dp))

            Text(
                text = page.title,
                style =
                    TextStyle(
                        fontFamily = PoppinsFontFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 34.sp,
                        lineHeight = 42.sp
                    ),
                color = page.titleColor,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = 28.dp)
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = page.subtitle,
                style =
                    TextStyle(
                        fontFamily = PoppinsFontFamily,
                        fontWeight = FontWeight.Normal,
                        fontSize = 15.sp,
                        lineHeight = 22.sp
                    ),
                color = page.subtitleColor,
                textAlign = TextAlign.Center,
                modifier = Modifier.widthIn(max = 232.dp)
            )

            // Keeps the text clear of the page dots / Get Started button.
            Spacer(modifier = Modifier.height(OnboardingBottomReserve))
        }
    }
}

/** Base colour + white arch fading downward + soft white glows near the bottom. */
private fun DrawScope.drawOnboardingBackground(baseColor: Color) {

    val w = size.width
    val h = size.height

    drawRect(color = baseColor)

    // Crisp upper lid, blurred lower lid: the white "pet eye" fades softly into the page.
    clipPath(upperLidPath(w, h)) {
        drawSoftEye(w, h, ArchWhite, SoftEye.Background)
    }

    fun glow(center: Offset, radius: Float, alpha: Float) {
        drawCircle(
            brush =
                Brush.radialGradient(
                    colors = listOf(Color.White.copy(alpha = alpha), Color.White.copy(alpha = 0f)),
                    center = center,
                    radius = radius
                ),
            radius = radius,
            center = center
        )
    }

    glow(Offset(-w * 0.05f, h * 0.80f), w * 0.42f, 0.55f)
    glow(Offset(w * 1.05f, h * 0.76f), w * 0.40f, 0.55f)
    glow(Offset(w * 0.20f, h * 1.02f), w * 0.45f, 0.50f)
    glow(Offset(w * 0.85f, h * 1.02f), w * 0.45f, 0.45f)
}

/**
 * Soft elliptical "eye" used for both the white background shape and the
 * illustration mask. It is drawn as an elliptical radial gradient, which gives a
 * blurred edge on every Android version (Modifier.blur needs API 31+).
 * Values are fractions of the page size.
 */
private enum class SoftEye(
    val centerY: Float,
    val radiusX: Float,
    val radiusY: Float,
    val solidUntil: Float
) {
    Background(centerY = 0.17f, radiusX = 0.95f, radiusY = 0.38f, solidUntil = 0.55f),
    IllustrationMask(centerY = 0.15f, radiusX = 1.05f, radiusY = 0.45f, solidUntil = 0.70f)
}

/** Top of a wide ellipse: the crisp curved top edge of the white area. */
private fun upperLidPath(w: Float, h: Float): Path =
    Path().apply {
        addOval(Rect(Offset(-w * 0.55f, h * 0.165f), Size(w * 2.1f, h * 0.9f)))
    }

private fun DrawScope.drawSoftEye(
    pageWidth: Float,
    pageHeight: Float,
    color: Color,
    eye: SoftEye,
    origin: Offset = Offset.Zero,
    blendMode: BlendMode = BlendMode.SrcOver
) {
    val center = Offset(pageWidth * 0.5f, pageHeight * eye.centerY) - origin
    val radiusY = pageHeight * eye.radiusY
    val radiusX = pageWidth * eye.radiusX

    // A radial gradient stretched horizontally into an ellipse. It is drawn over a
    // rect much larger than the page so that, as a DstIn mask, everything outside
    // the eye becomes transparent too (the gradient clamps to transparent there).
    withTransform({ scale(scaleX = radiusX / radiusY, scaleY = 1f, pivot = center) }) {
        drawRect(
            brush =
                Brush.radialGradient(
                    0f to color,
                    eye.solidUntil to color,
                    1f to color.copy(alpha = 0f),
                    center = center,
                    radius = radiusY
                ),
            topLeft = Offset(-pageWidth * 4f, -pageHeight * 4f),
            size = Size(pageWidth * 8f, pageHeight * 8f),
            blendMode = blendMode
        )
    }
}

/**
 * Masks the illustration with the blurred eye shape so it fades softly into the page
 * (no hard edge). [pageOffset] is the illustration's position on the page.
 * A second fade tied to the illustration's own bottom guarantees the animals' lower
 * edge never shows, even when larger system fonts shrink or move the image.
 */
private fun Modifier.softEyeMask(
    pageWidth: Float,
    pageHeight: Float,
    pageOffset: () -> Offset
): Modifier =
    this
        .graphicsLayer { compositingStrategy = CompositingStrategy.Offscreen }
        .drawWithContent {
            drawContent()
            drawSoftEye(
                pageWidth = pageWidth,
                pageHeight = pageHeight,
                color = Color.Black,
                eye = SoftEye.IllustrationMask,
                origin = pageOffset(),
                blendMode = BlendMode.DstIn
            )
            drawRect(
                brush =
                    Brush.verticalGradient(
                        0f to Color.Black,
                        0.50f to Color.Black,
                        0.80f to Color.Black.copy(alpha = 0.35f),
                        1f to Color.Transparent
                    ),
                blendMode = BlendMode.DstIn
            )
        }

@Composable
private fun PawIcon(
    color: Color,
    modifier: Modifier = Modifier
) {

    Canvas(modifier = modifier) {

        val w = size.width
        val h = size.height

        // Toes: two inner (higher) and two outer (lower).
        listOf(
            Offset(0.34f, 0.20f) to Size(0.22f, 0.30f),
            Offset(0.66f, 0.20f) to Size(0.22f, 0.30f),
            Offset(0.11f, 0.44f) to Size(0.20f, 0.26f),
            Offset(0.89f, 0.44f) to Size(0.20f, 0.26f)
        ).forEach { (center, toe) ->
            drawOval(
                color = color,
                topLeft = Offset((center.x - toe.width / 2f) * w, (center.y - toe.height / 2f) * h),
                size = Size(toe.width * w, toe.height * h)
            )
        }

        // Main pad.
        val pad =
            Path().apply {
                moveTo(0.50f * w, 0.48f * h)
                cubicTo(0.66f * w, 0.48f * h, 0.84f * w, 0.74f * h, 0.80f * w, 0.88f * h)
                cubicTo(0.76f * w, 1.00f * h, 0.62f * w, 0.96f * h, 0.50f * w, 0.96f * h)
                cubicTo(0.38f * w, 0.96f * h, 0.24f * w, 1.00f * h, 0.20f * w, 0.88f * h)
                cubicTo(0.16f * w, 0.74f * h, 0.34f * w, 0.48f * h, 0.50f * w, 0.48f * h)
                close()
            }
        drawPath(path = pad, color = color)
    }
}

@Composable
private fun OnboardingPageIndicator(
    currentPage: Int,
    activeColor: Color
) {

    Row(
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        repeat(onboardingPages.size) { index ->

            val selected = index == currentPage

            Box(
                modifier =
                    Modifier
                        .height(if (selected) 6.dp else 7.dp)
                        .width(if (selected) 22.dp else 7.dp)
                        .clip(CircleShape)
                        .background(if (selected) activeColor else Color.White)
            )
        }
    }
}
