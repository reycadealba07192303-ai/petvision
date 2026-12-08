package com.petvision.app.ui.screens.learn

import com.petvision.app.ui.theme.PetVisionFeatureColors
import com.petvision.app.ui.components.StrokedIcon

import androidx.compose.foundation.layout.offset
import androidx.activity.compose.BackHandler
import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.BiasAlignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.petvision.app.R
import com.petvision.app.data.model.PetType
import com.petvision.app.ui.components.ChevronDirection
import com.petvision.app.ui.components.ClayBackButton
import com.petvision.app.ui.components.ClayCard
import com.petvision.app.ui.components.ClayDepth
import com.petvision.app.ui.components.ClayIconTile
import com.petvision.app.ui.theme.PoppinsFontFamily
import kotlinx.coroutines.launch

private val HowSeeBlue = Color(0xFFB1D7FD)
private val HowSeeTitle = Color(0xFF181712)
private val HowSeeBody = Color(0xFF181712)
private val HowSeeMuted = Color(0xFF181712)

private data class KeyPoint(
    val title: String,
    val detail: String,
    @DrawableRes val iconRes: Int,
    val tileColor: Color
)

private fun keyPointsFor(isCat: Boolean): List<KeyPoint> =
    if (isCat) {
        listOf(
            KeyPoint("Fewer color receptors", "Cats have two main types of cone cells (humans have three).", R.drawable.ic_cat_eyes, Color(0xFFDDF3E2)),
            KeyPoint("Vision environment", "Their eyes are well adapted to dim lighting.", R.drawable.ic_quiz, Color(0xFFFFF0C2)),
            KeyPoint("Limited color range", "Cats can distinguish some colors, including blue and yellow-like hues.", R.drawable.ic_colors_contrast, Color(0xFFFFE0EA)),
            KeyPoint("Behavioral aspect", "Low-light vision helps cats navigate and hunt around dawn and dusk.", R.drawable.ic_exercise, Color(0xFFE6E0FF))
        )
    } else {
        listOf(
            KeyPoint("Fewer color receptors", "Dogs have two types of cone cells (humans have three).", R.drawable.ic_dog_eyes, Color(0xFFB1D7FD)),
            KeyPoint("Vision environment", "Well adapted to low-light surroundings.", R.drawable.ic_quiz, Color(0xFFFFF0C2)),
            KeyPoint("Fewer colors seen", "Sensitive to movement and dim light.", R.drawable.ic_colors_contrast, Color(0xFFFFE0EA)),
            KeyPoint("Behavioral aspect", "Through movement detection, navigation, and more in the environment.", R.drawable.ic_exercise, Color(0xFFE6E0FF))
        )
    }

/**
 * "How dogs/cats see?" article from the Figma info flow (opened by About Vision's
 * Get Started): page 1 is a full photo with the intro text, page 2 an eye close-up
 * with the Key Points shown as clay cards.
 */
@Composable
fun HowPetsSeeScreen(
    petType: PetType,
    onBack: () -> Unit
) {

    val isCat = petType == PetType.CAT
    val pagerState = rememberPagerState(pageCount = { 2 })
    val scope = rememberCoroutineScope()

    // System back on the Key Points page returns to the first page.
    BackHandler(enabled = pagerState.currentPage == 1) {
        scope.launch { pagerState.animateScrollToPage(0) }
    }

    Box(
        modifier =
            Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
    ) {

        HorizontalPager(
            state = pagerState,
            modifier = Modifier.fillMaxSize()
        ) { page ->

            if (page == 0) {
                HowPetsSeeIntroPage(isCat = isCat)
            } else {
                KeyPointsPage(isCat = isCat)
            }
        }

        ClayBackButton(
            onBack = {
                if (pagerState.currentPage == 0) {
                    onBack()
                } else {
                    scope.launch { pagerState.animateScrollToPage(0) }
                }
            },
            modifier =
                Modifier
                    .align(Alignment.TopStart)
                    .padding(start = 16.dp, top = 16.dp)
        )

        if (pagerState.currentPage == 0) {

            ClayBackButton(
                onBack = { scope.launch { pagerState.animateScrollToPage(1) } },
                direction = ChevronDirection.Right,
                onClickLabel = "Key points",
                modifier =
                    Modifier
                        .align(Alignment.TopEnd)
                        .padding(end = 16.dp, top = 16.dp)
            )
        }
    }
}

@Composable
private fun HowPetsSeeIntroPage(isCat: Boolean) {

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {

        Image(
            painter = painterResource(if (isCat) R.drawable.how_pets_see_cat else R.drawable.how_pets_see_dog),
            contentDescription = if (isCat) "Kitten looking at the camera" else "Shih tzu looking up",
            contentScale = ContentScale.Crop,
            // Keep the pet's face in view when the landscape photo is cropped to portrait.
            alignment = if (isCat) BiasAlignment(0.25f, 0f) else BiasAlignment(0.45f, 0f),
            modifier =
                Modifier
                    .fillMaxWidth()
                    .height(maxHeight * 0.80f)
                    .align(Alignment.TopCenter)
        )

        // Fade the bottom of the photo into the page colour, as in the design.
        Box(
            modifier =
                Modifier
                    .fillMaxWidth()
                    .height(maxHeight * 0.80f)
                    .align(Alignment.TopCenter)
                    .background(
                        Brush.verticalGradient(
                            0.55f to Color.Transparent,
                            0.82f to MaterialTheme.colorScheme.background.copy(alpha = 0.85f),
                            1f to MaterialTheme.colorScheme.background
                        )
                    )
        )

        Column(
            modifier =
                Modifier
                    .align(Alignment.BottomStart)
                    .fillMaxWidth()
                    .padding(start = 28.dp, end = 28.dp, bottom = maxHeight * 0.12f)
        ) {

            Text(
                text = if (isCat) "How cats see?" else "How dogs see?",
                style = TextStyle(fontFamily = PoppinsFontFamily, fontWeight = FontWeight.Bold, fontSize = 27.sp, lineHeight = 35.sp),
                color = MaterialTheme.colorScheme.onBackground
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text =
                    if (isCat) {
                        "Cats are dichromatic too, which means they see fewer colors than humans. " +
                            "They are thought to see mainly blues and yellows."
                    } else {
                        "Dogs are dichromatic, which means they see fewer colors than humans. " +
                            "They are thought to see mainly blues and yellows."
                    },
                style = TextStyle(fontFamily = PoppinsFontFamily, fontWeight = FontWeight.Normal, fontSize = 17.sp, lineHeight = 26.sp),
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun KeyPointsPage(isCat: Boolean) {

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {

        val photoHeight = maxHeight * 0.40f

        Column(
            modifier =
                Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
        ) {

            Image(
                painter = painterResource(if (isCat) R.drawable.key_points_cat else R.drawable.key_points_dog),
                contentDescription = if (isCat) "Close-up of a cat's eyes" else "Close-up of a dog's eye",
                contentScale = ContentScale.Crop,
                modifier =
                    Modifier
                        .fillMaxWidth()
                        .height(photoHeight)
                        .clip(RoundedCornerShape(bottomStart = 40.dp, bottomEnd = 40.dp))
            )

            Column(
                modifier = Modifier.padding(start = 20.dp, end = 20.dp, top = 22.dp, bottom = 28.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                Text(
                    text = "Key Points",
                    style = TextStyle(fontFamily = PoppinsFontFamily, fontWeight = FontWeight.Bold, fontSize = 25.sp, lineHeight = 33.sp),
                    color = MaterialTheme.colorScheme.onBackground,
                    modifier = Modifier.padding(start = 4.dp, bottom = 2.dp)
                )

                keyPointsFor(isCat).forEachIndexed { index, point ->
                    KeyPointCard(number = index + 1, point = point)
                }

                Text(
                    text = "Simplified, educational descriptions. Individual pets' vision can vary.",
                    style = TextStyle(fontFamily = PoppinsFontFamily, fontSize = 12.sp, lineHeight = 17.sp),
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(start = 4.dp, top = 4.dp)
                )
            }
        }
    }
}

@Composable
private fun KeyPointCard(number: Int, point: KeyPoint) {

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
                    color = point.tileColor,
                    modifier = Modifier.size(54.dp),
                    shape = RoundedCornerShape(18.dp)
                ) {
                    StrokedIcon(iconRes = point.iconRes,
                        contentDescription = null,
                        contentScale = ContentScale.Fit,
                        modifier = Modifier.size(38.dp)
                    )
                }

                // Small number badge on the tile's corner.
                ClayIconTile(
                    color = Color(0xFF135496),
                    shape = RoundedCornerShape(50),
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
                    text = point.title,
                    style = TextStyle(fontFamily = PoppinsFontFamily, fontWeight = FontWeight.SemiBold, fontSize = 17.sp, lineHeight = 23.sp),
                    color = MaterialTheme.colorScheme.onSurface
                )

                Text(
                    text = point.detail,
                    style = TextStyle(fontFamily = PoppinsFontFamily, fontSize = 14.sp, lineHeight = 20.sp),
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(top = 2.dp)
                )
            }
        }
    }
}
