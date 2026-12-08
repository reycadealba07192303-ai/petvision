package com.petvision.app.ui.screens.health

import androidx.compose.ui.graphics.drawscope.scale
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import com.petvision.app.ui.screens.learn.StoryPager
import com.petvision.app.data.model.PetType
import androidx.annotation.DrawableRes
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.sp
import com.petvision.app.ui.theme.PoppinsFontFamily
import com.petvision.app.ui.screens.learn.FadedPhoto
import com.petvision.app.ui.screens.learn.StoryBlue
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.petvision.app.R

private val HealthDetailTitle = Color(0xFF181712)
private val HealthDetailCaption = Color(0xFF181712)

private val NutritionYellow = Color(0xFFFFE35A)
private val NutritionGold = Color(0xFFD8BC45)

/**
 * One full-bleed page: a pet photo fading into the page colour, with content in front.
 * As in the design, the first page of a topic shows its icon and title; follow-up
 * pages show just the caption (Balanced Diet adds its title and food bowls).
 * The photos stay as designed; the pet chosen in Learn & Pet Care only changes the
 * wording ("your dog" / "your cat").
 */
private data class HealthPhotoPage(
    val imageRes: Int,
    val caption: String,
    val title: String? = null,
    val showIcon: Boolean = false,
    val showFoodBowls: Boolean = false,
    val photoAlignment: Alignment = Alignment.Center
)

/** "dog" / "cat" for the pet chosen in Learn & Pet Care. */
private fun PetType.word(): String = displayName.lowercase()

@Composable
fun DailyHydrationScreen(petType: PetType, onBack: () -> Unit) {
    val pet = petType.word()
    HealthPhotoPager(
        onBack = onBack,
        iconRes = R.drawable.health_topic_icon_hydration,
        pages = listOf(
            HealthPhotoPage(
                R.drawable.health_full_hydration_cat,
                "Always provide your $pet fresh, clean water and refill it regularly.",
                title = "Daily Hydration",
                showIcon = true
            ),
            HealthPhotoPage(
                R.drawable.health_full_hydration_dog,
                "Low energy, dry gums, or excessive panting can be signs of dehydration in your $pet."
            )
        )
    )
}

@Composable
fun ProperNutritionScreen(petType: PetType, onBack: () -> Unit) {
    val pet = petType.word()
    HealthPhotoPager(
        onBack = onBack,
        iconRes = R.drawable.health_topic_icon_nutrition,
        pageColor = NutritionYellow,
        // As in the design: closer photos, with the bowl tinted gold into the yellow page.
        goldTint = true,
        pages = listOf(
            HealthPhotoPage(
                R.drawable.nutrition_page_dog,
                "Give your $pet the balanced meals they need to grow strong and healthy!",
                title = "Proper Nutrition",
                showIcon = true
            ),
            HealthPhotoPage(
                R.drawable.nutrition_page_cat,
                "Investing in your $pet's nutrition today reduces costly vet visits in the future.",
                title = "Balanced Diet",
                showFoodBowls = true
            )
        )
    )
}

@Composable
fun DailyExerciseScreen(petType: PetType, onBack: () -> Unit) {
    val pet = petType.word()
    HealthPhotoPager(
        onBack = onBack,
        iconRes = R.drawable.health_topic_icon_exercise,
        pages = listOf(
            HealthPhotoPage(
                R.drawable.health_full_exercise_dog,
                "Use toys, balls, or short play sessions to keep your $pet active and engaged.",
                title = "Daily Exercise",
                showIcon = true
            ),
            HealthPhotoPage(
                R.drawable.health_full_exercise_dog_2,
                if (petType == PetType.CAT) {
                    "Encourage engaging indoor play and climbing for your cat every day."
                } else {
                    "Encourage daily walks and engaging activities for your dog."
                }
            )
        )
    )
}

@Composable
private fun HealthPhotoPager(
    onBack: () -> Unit,
    @DrawableRes iconRes: Int,
    pages: List<HealthPhotoPage>,
    pageColor: Color = StoryBlue,
    goldTint: Boolean = false
) {

    // Same pager as the Learn story pages (no page dots, no looping): › is hidden on
    // the last page, and ‹ steps back a page, then returns to Health.
    StoryPager(pageCount = pages.size, onExit = onBack, background = pageColor, showDots = false) { index, _ ->

        val page = pages[index]

        BoxWithConstraints(modifier = Modifier.fillMaxSize()) {

            val pageHeight = maxHeight

            if (goldTint) {
                Box(modifier = Modifier.fillMaxWidth().height(pageHeight * 0.82f).align(Alignment.TopCenter)) {
                    Image(
                        painter = painterResource(page.imageRes),
                        contentDescription = page.caption,
                        contentScale = ContentScale.Crop,
                        alignment = Alignment.TopCenter,
                        modifier = Modifier.fillMaxSize()
                    )
                    // Warm gold wash over the bowl, ending in the page's yellow.
                    Box(
                        modifier =
                            Modifier
                                .fillMaxSize()
                                .background(
                                    Brush.verticalGradient(
                                        0.64f to Color.Transparent,
                                        0.76f to NutritionGold.copy(alpha = 0.72f),
                                        0.90f to pageColor.copy(alpha = 0.95f),
                                        1f to pageColor
                                    )
                                )
                    )
                }
            } else {
                FadedPhoto(
                    photoRes = page.imageRes,
                    description = page.caption,
                    height = pageHeight * 0.80f,
                    fadeColor = pageColor,
                    alignment = page.photoAlignment,
                    modifier = Modifier.align(Alignment.TopCenter)
                )
            }

            Column(
                modifier =
                    Modifier
                        .align(Alignment.BottomCenter)
                        .fillMaxWidth()
                        .padding(horizontal = 28.dp)
                        .padding(bottom = pageHeight * 0.09f),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                if (page.showFoodBowls) {
                    FoodBowlsRow()
                    Spacer(Modifier.height(18.dp))
                }

                // Topic icon in front of the photo, Figma style: white offset "stroke"
                // under the art (hydration: tilted bottle with two droplets).
                if (page.showIcon) {
                    Image(
                        painter = painterResource(iconRes),
                        contentDescription = null,
                        contentScale = ContentScale.Fit,
                        modifier = Modifier.size(116.dp)
                    )
                    Spacer(Modifier.height(10.dp))
                }

                if (page.title != null) {
                    Text(
                        text = page.title,
                        style = TextStyle(fontFamily = PoppinsFontFamily, fontWeight = FontWeight.Bold, fontSize = 27.sp, lineHeight = 35.sp),
                        color = MaterialTheme.colorScheme.onSurface,
                        textAlign = TextAlign.Center
                    )
                    Spacer(Modifier.height(10.dp))
                }

                Text(
                    text = page.caption,
                    style = TextStyle(fontFamily = PoppinsFontFamily, fontSize = 17.sp, lineHeight = 26.sp),
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

/** Balanced Diet examples: four clay "bowls" (Figma: cooked chicken, salmon, carrots, eggs). */
@Composable
private fun FoodBowlsRow() {
    // Bowl photos cut out from the client's meal artwork (transparent around each bowl).
    val foods =
        listOf(
            R.drawable.meal_cooked_chicken to "cooked\nchicken",
            R.drawable.meal_cooked_salmon to "cooked\nsalmon",
            R.drawable.meal_carrots to "carrots",
            R.drawable.meal_cooked_eggs to "cooked\neggs"
        )
    // Four equal columns that share the available width, so every bowl is the same
    // size on any screen (fixed 78 dp columns overflowed narrow phones and squeezed
    // the last bowl). Capped at the original size on wide screens.
    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.Top,
        modifier = Modifier.widthIn(max = 336.dp).fillMaxWidth()
    ) {
        foods.forEach { (imageRes, label) ->
            Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.weight(1f)) {
                // White dotted arc above each bowl, as in the design.
                Canvas(modifier = Modifier.fillMaxWidth(0.85f).height(14.dp)) {
                    val dash = 4.dp.toPx()
                    drawArc(
                        color = Color.White,
                        startAngle = 200f,
                        sweepAngle = 140f,
                        useCenter = false,
                        topLeft = Offset(0f, 0f),
                        size = Size(size.width, size.height * 3f),
                        style = Stroke(width = 3.dp.toPx(), pathEffect = PathEffect.dashPathEffect(floatArrayOf(dash, dash)))
                    )
                }
                Spacer(Modifier.height(2.dp))
                // Fixed 4:3 bowl ratio so all four bowls are the same shape, with a soft
                // elliptical shadow under each bowl.
                Box(
                    modifier = Modifier.fillMaxWidth(0.95f).aspectRatio(4f / 3f),
                    contentAlignment = Alignment.TopCenter
                ) {
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        val shadowWidth = size.width * 0.92f
                        val shadowHeight = size.height * 0.26f
                        val center = Offset(size.width / 2f, size.height * 0.84f)
                        // Radial gradient stretched into an ellipse = blurred shadow on every API level.
                        scale(scaleX = shadowWidth / shadowHeight, scaleY = 1f, pivot = center) {
                            drawCircle(
                                brush =
                                    Brush.radialGradient(
                                        0f to Color.Black.copy(alpha = 0.45f),
                                        0.55f to Color.Black.copy(alpha = 0.22f),
                                        1f to Color.Transparent,
                                        center = center,
                                        radius = shadowHeight / 2f
                                    ),
                                radius = shadowHeight / 2f,
                                center = center
                            )
                        }
                    }
                    Image(
                        painter = painterResource(imageRes),
                        contentDescription = label.replace('\n', ' '),
                        contentScale = ContentScale.Fit,
                        modifier = Modifier.fillMaxWidth().aspectRatio(4f / 3f).padding(bottom = 6.dp)
                    )
                }
                Text(
                    label,
                    style = TextStyle(fontFamily = PoppinsFontFamily, fontWeight = FontWeight.SemiBold, fontSize = 13.sp, lineHeight = 16.sp),
                    color = MaterialTheme.colorScheme.onSurface,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(top = 6.dp)
                )
            }
        }
    }
}
