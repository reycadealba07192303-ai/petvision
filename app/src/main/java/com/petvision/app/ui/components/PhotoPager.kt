package com.petvision.app.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * Dots showing that more photos can be swiped to. The current dot is wider and solid
 * white; a dark pill behind the dots keeps them readable on light and dark photos.
 */
@Composable
fun PhotoPageDots(count: Int, current: Int, modifier: Modifier = Modifier) {
    if (count < 2) return
    Row(
        modifier =
            modifier
                .clip(CircleShape)
                .background(Color.Black.copy(alpha = 0.28f))
                .padding(horizontal = 10.dp, vertical = 6.dp),
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        repeat(count) { index ->
            val selected = index == current
            val width by animateDpAsState(if (selected) 18.dp else 7.dp, label = "dotWidth")
            val color by animateColorAsState(
                if (selected) Color.White else Color.White.copy(alpha = 0.55f),
                label = "dotColor"
            )
            Box(
                Modifier
                    .width(width)
                    .height(7.dp)
                    .clip(CircleShape)
                    .background(color)
            )
        }
    }
}

/**
 * Swipeable photos with [PhotoPageDots]. With a single photo it is a plain image.
 *
 * @param dotsBottomPadding distance of the dots from the bottom of this box; raise it when
 *   the bottom of the photo sits behind a card.
 */
@Composable
fun PhotoPager(
    photos: List<Int>,
    description: String,
    modifier: Modifier = Modifier,
    alignment: Alignment = Alignment.Center,
    dotsBottomPadding: Dp = 14.dp
) {
    if (photos.size < 2) {
        Image(
            painter = painterResource(photos.first()),
            contentDescription = description,
            contentScale = ContentScale.Crop,
            alignment = alignment,
            modifier = modifier
        )
        return
    }

    val pagerState = rememberPagerState(pageCount = { photos.size })

    Box(modifier = modifier) {
        HorizontalPager(state = pagerState, modifier = Modifier.fillMaxSize()) { page ->
            Image(
                painter = painterResource(photos[page]),
                contentDescription = "$description (${page + 1} of ${photos.size})",
                contentScale = ContentScale.Crop,
                alignment = alignment,
                modifier = Modifier.fillMaxSize()
            )
        }
        PhotoPageDots(
            count = photos.size,
            current = pagerState.currentPage,
            modifier = Modifier.align(Alignment.BottomCenter).padding(bottom = dotsBottomPadding)
        )
    }
}
