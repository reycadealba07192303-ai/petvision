package com.petvision.app.ui.screens.learn

import com.petvision.app.ui.theme.PetVisionFeatureColors
import com.petvision.app.ui.components.StrokedIcon

import androidx.activity.compose.BackHandler
import androidx.annotation.DrawableRes
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.pager.HorizontalPager
import com.petvision.app.ui.components.PhotoPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.petvision.app.ui.components.ChevronDirection
import com.petvision.app.ui.components.ChevronIcon
import com.petvision.app.ui.components.ClayBackButton
import com.petvision.app.ui.components.ClayButton
import com.petvision.app.ui.components.ClayCard
import com.petvision.app.ui.components.ClayDefaults
import com.petvision.app.ui.components.ClayDepth
import com.petvision.app.ui.components.ClayIconTile
import com.petvision.app.ui.components.clay
import com.petvision.app.ui.theme.PoppinsFontFamily
import kotlinx.coroutines.launch

/*
 * Building blocks for the Learn "story" screens (Color Perception, Why Contrast
 * Matters, How Pets See): photo headers, clay title pills, bullet cards and a
 * swipeable pager with clay arrows and page dots.
 */

internal val StoryBlue = Color(0xFFB1D7FD)
internal val StoryYellow = Color(0xFFFFE14F)
internal val StoryTitle = Color(0xFF181712)
internal val StoryBody = Color(0xFF181712)
internal val StoryMuted = Color(0xFF181712)
internal val StoryAccent = Color(0xFF135496)
private val StoryButton = Color(0xFFFFE14F)
private val StoryButtonText = Color(0xFF135496)

internal val StoryTitleStyle =
    TextStyle(fontFamily = PoppinsFontFamily, fontWeight = FontWeight.Bold, fontSize = 25.sp, lineHeight = 33.sp)
internal val StoryBodyStyle =
    TextStyle(fontFamily = PoppinsFontFamily, fontSize = 16.sp, lineHeight = 25.sp)

/**
 * Swipeable pages with a clay back arrow (previous page, or [onExit] on the first page),
 * a clay next arrow (hidden on the last page) and clay page dots between them.
 *
 * [loop] = true: the pages repeat endlessly in both directions (1 → 2 → 1 → …), the
 * next arrow is always shown and the back arrow / system back leave the screen.
 * [showDots] = false hides the page dots.
 */
@Composable
internal fun StoryPager(
    pageCount: Int,
    onExit: () -> Unit,
    background: Color = StoryBlue,
    initialPage: Int = 0,
    showDots: Boolean = true,
    loop: Boolean = false,
    topScrim: (index: Int) -> Boolean = { false },
    page: @Composable BoxScope.(index: Int, goNext: () -> Unit) -> Unit
) {

    val effectiveBackground =
        if (MaterialTheme.colorScheme.background.luminance() < 0.5f) MaterialTheme.colorScheme.background else background

    val looping = loop && pageCount > 1
    val virtualPageCount = if (looping) Int.MAX_VALUE else pageCount
    val firstPage =
        if (looping) {
            (virtualPageCount / 2).let { it - it % pageCount } + initialPage
        } else {
            initialPage
        }

    val pagerState = rememberPagerState(initialPage = firstPage, pageCount = { virtualPageCount })
    val scope = rememberCoroutineScope()

    fun goTo(index: Int) {
        scope.launch { pagerState.animateScrollToPage(index) }
    }

    // System back steps back through the pages before leaving the screen
    // (looping pages have no first page, so back leaves straight away).
    BackHandler(enabled = !looping && pagerState.currentPage > 0) {
        goTo(pagerState.currentPage - 1)
    }

    Box(
        modifier =
            Modifier
                .fillMaxSize()
                .background(effectiveBackground)
    ) {

        HorizontalPager(
            state = pagerState,
            modifier = Modifier.fillMaxSize()
        ) { virtualIndex ->
            val index = if (looping) virtualIndex % pageCount else virtualIndex
            Box(modifier = Modifier.fillMaxSize()) {
                page(index) { goTo(virtualIndex + 1) }

                // Text-only pages: fade scrolled content out under the arrows and dots.
                if (topScrim(index)) {
                    Box(
                        modifier =
                            Modifier
                                .fillMaxWidth()
                                .height(84.dp)
                                .background(
                                    Brush.verticalGradient(
                                        0f to effectiveBackground,
                                        0.7f to effectiveBackground,
                                        1f to effectiveBackground.copy(alpha = 0f)
                                    )
                                )
                    )
                }
            }
        }

        ClayBackButton(
            onBack = {
                if (looping || pagerState.currentPage == 0) onExit() else goTo(pagerState.currentPage - 1)
            },
            modifier =
                Modifier
                    .align(Alignment.TopStart)
                    .padding(start = 16.dp, top = 16.dp)
        )

        if (showDots && pageCount > 1) {
            StoryPageDots(
                count = pageCount,
                current = pagerState.currentPage % pageCount,
                modifier =
                    Modifier
                        .align(Alignment.TopCenter)
                        .padding(top = 28.dp)
            )
        }

        if (looping || pagerState.currentPage < pageCount - 1) {
            ClayBackButton(
                onBack = { goTo(pagerState.currentPage + 1) },
                direction = ChevronDirection.Right,
                modifier =
                    Modifier
                        .align(Alignment.TopEnd)
                        .padding(end = 16.dp, top = 16.dp)
            )
        }
    }
}

@Composable
private fun StoryPageDots(count: Int, current: Int, modifier: Modifier = Modifier) {

    Row(
        modifier =
            modifier
                .clay(shape = ClayDefaults.PillShape, color = Color.White.copy(alpha = 0.92f), depth = ClayDepth.Soft)
                .padding(horizontal = 10.dp, vertical = 7.dp),
        horizontalArrangement = Arrangement.spacedBy(5.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        repeat(count) { index ->
            val selected = index == current
            val width by animateDpAsState(if (selected) 18.dp else 7.dp, label = "dotWidth")
            val color by animateColorAsState(if (selected) StoryAccent else Color(0xFFC3D3E6), label = "dotColor")
            Box(
                modifier =
                    Modifier
                        .height(7.dp)
                        .width(width)
                        .clip(CircleShape)
                        .background(color)
            )
        }
    }
}

/** Photo across the top of a page with rounded bottom corners (Figma "page header"). */
@Composable
internal fun RoundedPhotoHeader(
    @DrawableRes photoRes: Int,
    description: String,
    height: Dp,
    alignment: Alignment = Alignment.Center,
    morePhotos: List<Int> = emptyList()
) {
    // With extra photos the header becomes swipeable, with page dots at its bottom.
    PhotoPager(
        photos = listOf(photoRes) + morePhotos,
        description = description,
        alignment = alignment,
        modifier =
            Modifier
                .fillMaxWidth()
                .height(height)
                .clip(RoundedCornerShape(bottomStart = 40.dp, bottomEnd = 40.dp))
    )
}

/** Photo that fills the top of the page and fades into [fadeColor] at its bottom. */
@Composable
internal fun FadedPhoto(
    @DrawableRes photoRes: Int,
    description: String,
    height: Dp,
    fadeColor: Color,
    alignment: Alignment = Alignment.Center,
    modifier: Modifier = Modifier
) {
    val effectiveFadeColor =
        if (MaterialTheme.colorScheme.background.luminance() < 0.5f) MaterialTheme.colorScheme.background else fadeColor
    Box(modifier = modifier.fillMaxWidth().height(height)) {
        Image(
            painter = painterResource(photoRes),
            contentDescription = description,
            contentScale = ContentScale.Crop,
            alignment = alignment,
            modifier = Modifier.fillMaxSize()
        )
        Box(
            modifier =
                Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            0.55f to Color.Transparent,
                            0.85f to effectiveFadeColor.copy(alpha = 0.85f),
                            1f to effectiveFadeColor
                        )
                    )
        )
    }
}

/** Section title in a soft clay pill, centred (Figma "Object Visibility" pill). */
@Composable
internal fun StoryTitlePill(text: String, modifier: Modifier = Modifier, color: Color = Color(0xFFD2E8FF)) {
    Box(
        modifier =
            modifier
                .fillMaxWidth()
                .clay(shape = ClayDefaults.PillShape, color = color, depth = ClayDepth.Soft)
                .padding(vertical = 12.dp, horizontal = 18.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            style = TextStyle(fontFamily = PoppinsFontFamily, fontWeight = FontWeight.Bold, fontSize = 19.sp),
            color = if (color.luminance() > 0.4f) StoryTitle else MaterialTheme.colorScheme.onSurface,
            textAlign = TextAlign.Center
        )
    }
}

/** White clay card listing bullet points with coloured clay dots. */
@Composable
internal fun StoryBulletCard(bullets: List<String>, modifier: Modifier = Modifier) {

    val dotColors = listOf(Color(0xFF5B9BE6), Color(0xFFF59E0B), Color(0xFF34A06B), Color(0xFFE5677F))

    ClayCard(color = PetVisionFeatureColors.InfoCard, modifier = modifier.fillMaxWidth(), shape = RoundedCornerShape(26.dp)) {
        Column(
            modifier = Modifier.padding(horizontal = 18.dp, vertical = 18.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            bullets.forEachIndexed { index, bullet ->
                Row(verticalAlignment = Alignment.Top) {
                    ClayIconTile(
                        color = dotColors[index % dotColors.size],
                        shape = CircleShape,
                        modifier = Modifier.padding(top = 5.dp).size(12.dp)
                    ) {}
                    Spacer(Modifier.width(12.dp))
                    Text(text = bullet, style = StoryBodyStyle, color = MaterialTheme.colorScheme.onSurface)
                }
            }
        }
    }
}

/** Clay card row: coloured icon tile with a number badge, bold title and short detail. */
@Composable
internal fun StoryInfoRow(
    number: Int,
    title: String,
    detail: String,
    @DrawableRes iconRes: Int,
    tileColor: Color
) {

    ClayCard(color = PetVisionFeatureColors.InfoCard, 
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        depth = ClayDepth.Soft
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box {
                ClayIconTile(
                    color = tileColor,
                    modifier = Modifier.size(54.dp),
                    shape = RoundedCornerShape(18.dp)
                ) {
                    StrokedIcon(iconRes = iconRes,
                        contentDescription = null,
                        contentScale = ContentScale.Fit,
                        modifier = Modifier.size(38.dp)
                    )
                }
                ClayIconTile(
                    color = StoryAccent,
                    shape = CircleShape,
                    modifier =
                        Modifier
                            .align(Alignment.TopStart)
                            .offset(x = (-6).dp, y = (-6).dp)
                            .size(20.dp)
                ) {
                    Text(
                        text = number.toString(),
                        style = TextStyle(fontFamily = PoppinsFontFamily, fontWeight = FontWeight.Bold, fontSize = 10.sp),
                        color = Color.White
                    )
                }
            }

            Spacer(modifier = Modifier.width(14.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = TextStyle(fontFamily = PoppinsFontFamily, fontWeight = FontWeight.SemiBold, fontSize = 17.sp, lineHeight = 23.sp),
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = detail,
                    style = TextStyle(fontFamily = PoppinsFontFamily, fontSize = 14.sp, lineHeight = 20.sp),
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(top = 2.dp)
                )
            }
        }
    }
}

/** Yellow clay pill button used at the end of story pages. */
@Composable
internal fun StoryButton(text: String, onClick: () -> Unit, modifier: Modifier = Modifier, showChevron: Boolean = true) {
    ClayButton(
        onClick = onClick,
        containerColor = StoryButton,
        contentColor = StoryButtonText,
        modifier = modifier.width(220.dp).height(54.dp)
    ) {
        Text(
            text = text,
            style = TextStyle(fontFamily = PoppinsFontFamily, fontWeight = FontWeight.SemiBold, fontSize = 17.sp)
        )
        if (showChevron) {
            ChevronIcon(modifier = Modifier.padding(start = 8.dp))
        }
    }
}
