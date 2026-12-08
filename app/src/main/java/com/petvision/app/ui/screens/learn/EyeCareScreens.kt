package com.petvision.app.ui.screens.learn

import com.petvision.app.ui.theme.PetVisionFeatureColors
import com.petvision.app.ui.components.StrokedIcon
import com.petvision.app.ui.components.isDarkAppearance

import androidx.compose.foundation.pager.HorizontalPager
import com.petvision.app.ui.components.PhotoPageDots
import androidx.compose.foundation.pager.rememberPagerState
import com.petvision.app.ui.components.ClayDepth
import com.petvision.app.ui.components.clay
import com.petvision.app.data.model.PetType
import androidx.annotation.DrawableRes
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.MutableTransitionState
import androidx.compose.animation.core.tween
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.BiasAlignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.max
import androidx.compose.ui.unit.sp
import com.petvision.app.R
import com.petvision.app.ui.components.ClayBackButton
import com.petvision.app.ui.components.ClayCard
import com.petvision.app.ui.components.ClayChevron
import com.petvision.app.ui.components.ClayIconTile
import com.petvision.app.ui.components.LocalFloatingNavClearance
import com.petvision.app.ui.components.VisionInfoBlue
import com.petvision.app.ui.components.VisionInfoCard
import com.petvision.app.ui.components.VisionInfoCardHeight
import com.petvision.app.ui.theme.PoppinsFontFamily

/*
 * Learn & Care → Eye Care (Figma "EYE CARE 3–17"), in the app's clay style:
 * menu → Common Eye Problems → condition (dog/cat eye photos + sliding card) → tips,
 * and When to See a Vet. Educational information only — eye pain, injury and sudden
 * changes need prompt veterinary assessment.
 */

private data class EyeCondition(
    val id: String,
    val name: String,
    val summary: String,
    val explanation: String,
    @DrawableRes val dogImage: Int,
    @DrawableRes val catImage: Int,
    /** Horizontal crop focus (-1 left … 1 right) so the affected eye stays in view. */
    val dogFocus: Float,
    val catFocus: Float,
    @DrawableRes val cardImage: Int,
    val tipsSubtitle: String,
    val tips: List<String>
)

private val conditions = listOf(
    EyeCondition(
        "redness", "Eye Redness", "Redness or a pink appearance in or around the eye.",
        "May indicate irritation, inflammation, allergies, injury, or infection. Persistent or severe redness may require veterinary attention.",
        R.drawable.eye_redness_dog, R.drawable.eye_redness_cat, -0.94f, -0.86f,
        R.drawable.eye_problem_card_redness, "Keep those eyes bright and comfortable!",
        listOf(
            "Keep the pet's environment free from dust, smoke, and harsh chemicals.",
            "Keep fur around the eyes clean and properly trimmed.",
            "Avoid using human eye drops unless recommended by a veterinarian."
        )
    ),
    EyeCondition(
        "tearing", "Excessive Tearing", "Unusually frequent or heavy tearing that may leave the fur around the eyes wet.",
        "May be caused by irritation, allergies, foreign objects, or problems with tear drainage. Persistent tearing may indicate an underlying eye condition.",
        R.drawable.eye_tearing_dog, R.drawable.eye_tearing_cat, -0.82f, -0.82f,
        R.drawable.eye_problem_card_tearing, "Help keep unnecessary tears away!",
        listOf(
            "Clean the area around the eyes gently with a clean, damp cloth.",
            "Keep pets away from smoke, dust, and strong fragrances.",
            "Check the eyes regularly for dirt or foreign objects."
        )
    ),
    EyeCondition(
        "squinting", "Squinting", "Repeatedly narrowing or partially closing one or both eyes.",
        "Often indicates eye discomfort or pain. Possible causes include irritation, injury, inflammation, infection, or sensitivity to bright light.",
        R.drawable.eye_squinting_dog, R.drawable.eye_squinting_cat, -0.64f, 0.9f,
        R.drawable.eye_problem_card_squinting, "Let's help prevent eye discomfort.",
        listOf(
            "Keep pets away from sharp objects and plants that may injure the eyes.",
            "Minimize exposure to dust, smoke, and other eye irritants.",
            "Have recurring or unusual squinting checked by a veterinarian."
        )
    ),
    EyeCondition(
        "cloudy", "Cloudy Eyes", "A hazy, milky, or grayish appearance that makes the eye look less clear than usual.",
        "May indicate corneal damage, inflammation, infection, cataracts, or other eye conditions. Sudden or severe cloudiness should be evaluated by a veterinarian.",
        R.drawable.eye_cloudy_dog, R.drawable.eye_cloudy_cat, -0.75f, -0.64f,
        R.drawable.eye_problem_card_cloudy, "Give your pet's eyes the care they need.",
        listOf(
            "Prevent eye injuries by avoiding rough play and hazardous objects.",
            "Keep the pet's eyes and surrounding area clean.",
            "Protect pets from excessive dust, smoke, and other eye irritants."
        )
    )
)

/* ------------------------------------------------------------------ */
/* Shared page scaffolding                                             */
/* ------------------------------------------------------------------ */

/** Back button + centred title header, then a list (Figma "EYE CARE 6 / 16"). */
@Composable
private fun EyeCareListPage(
    title: String,
    onBack: () -> Unit,
    subtitle: String? = null,
    titleColor: Color = MaterialTheme.colorScheme.onBackground,
    centeredHeader: Boolean = true,
    header: (@Composable () -> Unit)? = null,
    content: @Composable () -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background),
        contentPadding =
            PaddingValues(start = 20.dp, end = 20.dp, top = 16.dp, bottom = 24.dp + LocalFloatingNavClearance.current)
    ) {
        item {
            if (centeredHeader) {
                Box(Modifier.fillMaxWidth().height(52.dp)) {
                    ClayBackButton(onBack = onBack, modifier = Modifier.align(Alignment.CenterStart))
                    Text(
                        title,
                        style = TextStyle(fontFamily = PoppinsFontFamily, fontWeight = FontWeight.Bold, fontSize = 22.sp),
                        color = titleColor,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.align(Alignment.Center).padding(horizontal = 56.dp)
                    )
                }
            } else {
                ClayBackButton(onBack = onBack)
                Spacer(Modifier.height(14.dp))
                Text(
                    title,
                    style = TextStyle(fontFamily = PoppinsFontFamily, fontWeight = FontWeight.Bold, fontSize = 27.sp, lineHeight = 35.sp),
                    color = titleColor
                )
            }
            if (subtitle != null) {
                Text(
                    subtitle,
                    style = TextStyle(fontFamily = PoppinsFontFamily, fontSize = 16.sp, lineHeight = 24.sp),
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = if (centeredHeader) TextAlign.Center else TextAlign.Start,
                    modifier = Modifier.fillMaxWidth().padding(top = 6.dp)
                )
            }
            if (header != null) {
                Spacer(Modifier.height(16.dp))
                header()
            }
            Spacer(Modifier.height(18.dp))
            content()
        }
    }
}

@Composable
private fun EyeMenuCard(
    title: String,
    subtitle: String,
    @DrawableRes imageRes: Int,
    circleImage: Boolean,
    onClick: () -> Unit
) {
    ClayCard(onClick = onClick, modifier = Modifier.fillMaxWidth().heightIn(min = 104.dp), shape = RoundedCornerShape(26.dp)) {
        Row(Modifier.fillMaxWidth().padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            StrokedIcon(
                iconRes = imageRes,
                showStroke = !circleImage && isDarkAppearance(),
                contentDescription = null,
                contentScale = if (circleImage) ContentScale.Crop else ContentScale.Fit,
                modifier = if (circleImage) Modifier.size(66.dp).clip(CircleShape) else Modifier.size(64.dp)
            )
            Column(Modifier.weight(1f).padding(horizontal = 14.dp)) {
                Text(
                    title,
                    style = TextStyle(fontFamily = PoppinsFontFamily, fontWeight = FontWeight.Bold, fontSize = 17.sp),
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    subtitle,
                    style = TextStyle(fontFamily = PoppinsFontFamily, fontSize = 14.sp, lineHeight = 20.sp),
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(top = 4.dp)
                )
            }
            ClayChevron()
        }
    }
}

/* ------------------------------------------------------------------ */
/* Menu + problem list                                                 */
/* ------------------------------------------------------------------ */

@Composable
fun EyeCareMenuScreen(
    initialPet: PetType,
    onBack: () -> Unit,
    onOpenProblems: (PetType) -> Unit,
    onOpenVet: () -> Unit
) {
    // The pet is chosen with the Dog/Cat toggle in Learn & Pet Care.
    val pet = initialPet
    EyeCareListPage(
        title = "Eye Care",
        onBack = onBack,
        subtitle = "Learn to spot eye problems in ${pet.displayName.lowercase()}s and know when to get help."
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
            EyeMenuCard("Common Eye Problems", "Signs and conditions to watch for in ${pet.displayName.lowercase()}s.", R.drawable.ic_eye_problems, false) { onOpenProblems(pet) }
            EyeMenuCard("When to See a Vet", "Warning signs that need professional care.", R.drawable.ic_visit_vet, false, onOpenVet)
        }
    }
}

@Composable
fun CommonEyeProblemsScreen(initialPet: PetType, onBack: () -> Unit, onOpenCondition: (String, PetType) -> Unit) {
    val pet = initialPet
    EyeCareListPage(
        title = "Common Eye Problems",
        subtitle = "Learn to spot common eye issues in ${pet.displayName.lowercase()}s.",
        onBack = onBack,
        centeredHeader = false
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
            conditions.forEach { condition ->
                EyeMenuCard(condition.name, condition.summary, condition.cardImage, true) {
                    onOpenCondition(condition.id, pet)
                }
            }
        }
    }
}

/* ------------------------------------------------------------------ */
/* Condition detail (dog / cat photos + sliding card)                  */
/* ------------------------------------------------------------------ */

@Composable
fun EyeConditionDetailScreen(id: String, petType: PetType, onBack: () -> Unit, onViewTips: () -> Unit) {

    val condition = conditions.firstOrNull { it.id == id } ?: return
    val photos =
        listOf(
            Triple(condition.dogImage, condition.dogFocus, "Dog with ${condition.name.lowercase()}"),
            Triple(condition.catImage, condition.catFocus, "Cat with ${condition.name.lowercase()}")
        )
    // Both photos stay swipeable; it opens on the pet chosen in Learn & Pet Care.
    val pagerState = rememberPagerState(initialPage = if (petType == PetType.CAT) 1 else 0, pageCount = { photos.size })
    val cardState = remember(id) { MutableTransitionState(false).apply { targetState = true } }

    BoxWithConstraints(modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) {

        // Photo area reaches a little behind the card so its rounded corners show photo.
        val photoHeight = max(maxWidth * 4f / 3f, maxHeight - VisionInfoCardHeight + 48.dp)
        // Part of the photo hidden behind the card, so the dots stay visible above it.
        val dotsBottomPadding = photoHeight - (maxHeight - VisionInfoCardHeight) + 14.dp

        Box(modifier = Modifier.fillMaxWidth().height(photoHeight).align(Alignment.TopCenter)) {

            HorizontalPager(state = pagerState, modifier = Modifier.fillMaxSize()) { page ->
                val (res, focus, description) = photos[page]
                Image(
                    painter = painterResource(res),
                    contentDescription = description,
                    contentScale = ContentScale.Crop,
                    alignment = BiasAlignment(focus, 0f),
                    modifier = Modifier.fillMaxSize()
                )
            }

            // Shows there is another photo to swipe to (dog ↔ cat), just above the card.
            PhotoPageDots(
                count = photos.size,
                current = pagerState.currentPage,
                modifier =
                    Modifier
                        .align(Alignment.BottomCenter)
                        .padding(bottom = dotsBottomPadding)
            )
        }

        ClayBackButton(onBack = onBack, modifier = Modifier.align(Alignment.TopStart).padding(start = 16.dp, top = 16.dp))

        AnimatedVisibility(
            visibleState = cardState,
            enter =
                slideInVertically(
                    animationSpec = tween(550, delayMillis = 150, easing = FastOutSlowInEasing),
                    initialOffsetY = { fullHeight -> fullHeight }
                ),
            modifier = Modifier.align(Alignment.BottomCenter)
        ) {
            VisionInfoCard(
                title = condition.name,
                body = condition.explanation,
                buttonText = "View Tips",
                onButtonClick = onViewTips
            )
        }
    }
}

/* ------------------------------------------------------------------ */
/* Tips                                                                */
/* ------------------------------------------------------------------ */

@Composable
fun EyeConditionTipsScreen(id: String, onBack: () -> Unit) {

    val condition = conditions.firstOrNull { it.id == id } ?: return
    val badgeColors = listOf(Color(0xFFB1D7FD), Color(0xFFFFF0C2), Color(0xFFDDF3E2))

    EyeCareListPage(title = condition.name, subtitle = condition.tipsSubtitle, onBack = onBack) {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            condition.tips.forEachIndexed { index, tip ->
                ClayCard(color = PetVisionFeatureColors.InfoCard, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(24.dp)) {
                    Row(Modifier.padding(horizontal = 16.dp, vertical = 16.dp), verticalAlignment = Alignment.CenterVertically) {
                        ClayIconTile(color = badgeColors[index % badgeColors.size], shape = CircleShape, modifier = Modifier.size(40.dp)) {
                            Text(
                                "${index + 1}",
                                style = TextStyle(fontFamily = PoppinsFontFamily, fontWeight = FontWeight.Bold, fontSize = 16.sp),
                                color = StoryAccent
                            )
                        }
                        Text(
                            tip,
                            style = TextStyle(fontFamily = PoppinsFontFamily, fontSize = 16.sp, lineHeight = 23.sp),
                            color = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.weight(1f).padding(start = 14.dp)
                        )
                    }
                }
            }
            EyeCareNote()
        }
    }
}

/* ------------------------------------------------------------------ */
/* When to See a Vet                                                   */
/* ------------------------------------------------------------------ */

// Figma: text-only cards (no icons), every heading in the palette orange.
private data class VetLevel(val title: String, val detail: String)

private val VetOrange = Color(0xFFF86F03)

private val vetLevels =
    listOf(
        VetLevel("Go Right Away", "Eye injury, bulging eye, or sudden cloudiness. Seek emergency care immediately."),
        VetLevel("Within 24 Hours", "Squinting, pawing at the eye, or thick, colored discharge."),
        VetLevel("Book a Visit", "Redness or watery eyes lasting over 2 days, or symptoms that keep coming back."),
        VetLevel("Watch at Home", "Mild, clear tearing with no signs of pain. Call your vet if it gets worse.")
    )

@Composable
fun WhenToVisitVetScreen(onBack: () -> Unit) {
    EyeCareListPage(
        title = "When to See a Vet",
        subtitle = "Some eye issues can wait, while others need urgent care. Use this guide to know when to act.",
        titleColor = VetOrange,
        centeredHeader = false,
        onBack = onBack
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            vetLevels.forEach { level ->
                ClayCard(color = PetVisionFeatureColors.InfoCard, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(20.dp)) {
                    Column(Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 16.dp)) {
                        Text(
                            level.title,
                            style = TextStyle(fontFamily = PoppinsFontFamily, fontWeight = FontWeight.Bold, fontSize = 18.sp),
                            color = VetOrange
                        )
                        Text(
                            level.detail,
                            style = TextStyle(fontFamily = PoppinsFontFamily, fontSize = 14.sp, lineHeight = 20.sp),
                            color = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.padding(top = 3.dp)
                        )
                    }
                }
            }
        }
    }
}

/** Pet-care disclaimer shown under eye-care guidance. */
@Composable
private fun EyeCareNote() {
    Text(
        "This guide is general information, not a diagnosis. When in doubt, contact your veterinarian.",
        style = TextStyle(fontFamily = PoppinsFontFamily, fontSize = 12.sp, lineHeight = 17.sp),
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = Modifier.padding(start = 4.dp, top = 6.dp)
    )
}
