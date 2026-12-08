package com.petvision.app.ui.screens.learn

import com.petvision.app.ui.theme.PetVisionFeatureColors
import com.petvision.app.ui.components.StrokedIcon

import androidx.activity.compose.BackHandler
import androidx.annotation.DrawableRes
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.BiasAlignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.petvision.app.R
import com.petvision.app.data.model.PetType
import com.petvision.app.ui.components.ClayBackButton
import com.petvision.app.ui.components.ClayCard
import com.petvision.app.ui.components.ClayChevron
import com.petvision.app.ui.components.ClayDefaults
import com.petvision.app.ui.components.ClayDepth
import com.petvision.app.ui.components.FloatingNavSpacer
import com.petvision.app.ui.components.PhotoInfoScreen
import com.petvision.app.ui.components.VisionComparisonCard
import com.petvision.app.ui.components.clay
import com.petvision.app.ui.theme.PoppinsFontFamily

/*
 * Learn & Care → Colors & Contrast, following the Figma "LEARN AND CARE - COLOR &
 * CONTRAST" flow, in the app's clay style:
 *   Menu → Color Perception (photo + points) → Learn more → [Human vs pet swatches,
 *   Misconceptions]
 *   Menu → Why contrast matters? (photo + card) → Learn more → [It matters because…,
 *   four topic pages]
 */

private val MenuBackground = Color(0xFFB1D7FD)
private val MenuTitle = Color(0xFF181712)
private val MenuDescription = Color(0xFF181712)

private data class ColorLesson(val title: String, val description: String, @DrawableRes val iconRes: Int)

@Composable
fun ColorsContrastMenuScreen(petType: PetType, onBack: () -> Unit, onOpenLesson: (String) -> Unit) {

    val lessons =
        listOf(
            ColorLesson("Color Perception", "How pets see different colors.", R.drawable.ic_color_perception),
            ColorLesson("Why Contrast Matters", "How contrast helps pets notice objects.", R.drawable.ic_colors_contrast)
        )

    LazyColumn(
        modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(horizontal = 20.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {

        item {
            Spacer(Modifier.height(16.dp))
            ClayBackButton(onBack = onBack)
            Spacer(Modifier.height(14.dp))
            Text(
                "Colors & Contrast",
                style = TextStyle(fontFamily = PoppinsFontFamily, fontWeight = FontWeight.Bold, fontSize = 26.sp, lineHeight = 34.sp),
                color = MaterialTheme.colorScheme.onBackground
            )
            Text(
                "Learn how ${petType.displayName.lowercase()}s perceive colors and how contrast helps them notice objects.",
                style = TextStyle(fontFamily = PoppinsFontFamily, fontSize = 16.sp, lineHeight = 24.sp),
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(top = 4.dp, bottom = 8.dp)
            )
        }

        items(lessons.size) { index ->
            val lesson = lessons[index]
            ClayCard(
                onClick = { onOpenLesson(index.toString()) },
                modifier = Modifier.fillMaxWidth().heightIn(min = 104.dp),
                shape = RoundedCornerShape(26.dp)
            ) {
                Row(Modifier.fillMaxWidth().padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                    StrokedIcon(iconRes = lesson.iconRes,
                        contentDescription = null,
                        contentScale = ContentScale.Fit,
                        modifier = Modifier.size(64.dp)
                    )
                    Column(Modifier.weight(1f).padding(start = 14.dp, end = 8.dp)) {
                        Text(
                            lesson.title,
                            style = TextStyle(fontFamily = PoppinsFontFamily, fontWeight = FontWeight.Bold, fontSize = 18.sp),
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            lesson.description,
                            style = TextStyle(fontFamily = PoppinsFontFamily, fontSize = 15.sp, lineHeight = 21.sp),
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(top = 4.dp)
                        )
                    }
                    ClayChevron()
                }
            }
        }

        item { Spacer(Modifier.height(24.dp)) }
        item { FloatingNavSpacer() }
    }
}

@Composable
fun ColorsContrastLessonScreen(petType: PetType, lessonId: String, onBack: () -> Unit, onLearnMore: () -> Unit) {

    if (lessonId == "1") {

        var showArticle by rememberSaveable(petType, lessonId) { mutableStateOf(false) }
        BackHandler(enabled = showArticle) { showArticle = false }

        if (showArticle) {
            ContrastArticle(petType = petType, onBack = { showArticle = false }, onFinish = onBack)
        } else {
            val isCat = petType == PetType.CAT
            PhotoInfoScreen(
                photoRes = if (isCat) R.drawable.contrast_intro_cat else R.drawable.contrast_intro_dog,
                photoDescription = if (isCat) "Two kittens playing in sunlight and shadow" else "Two dogs looking down from a rock",
                // Two lines, as in the design.
                title = if (isCat) "Why contrast\nmatters in cats?" else "Why contrast\nmatters in dogs?",
                body = null,
                buttonText = "Learn more",
                onBack = onBack,
                onButtonClick = { showArticle = true },
                photoAlignment = if (isCat) Alignment.Center else BiasAlignment(0f, 0.6f)
            )
        }
        return
    }

    ColorPerceptionScreen(petType = petType, onBack = onBack, onLearnMore = onLearnMore)
}

/* ------------------------------------------------------------------ */
/* Color Perception                                                    */
/* ------------------------------------------------------------------ */

private data class VisionPoint(val title: String, val detail: String, @DrawableRes val iconRes: Int, val tile: Color)

private fun colorPerceptionPoints(dog: Boolean): List<VisionPoint> =
    if (dog) {
        listOf(
            VisionPoint("Dichromatic Vision", "Dogs have two main cone classes involved in color discrimination.", R.drawable.ic_dog_eyes, Color(0xFFB1D7FD)),
            VisionPoint("Color Discrimination", "Blue and yellow-like differences may be easier to distinguish than red-green differences.", R.drawable.ic_colors_contrast, Color(0xFFFFE0EA)),
            VisionPoint("Low-Light Vision", "Rod-rich retinas and other adaptations help in dim lighting.", R.drawable.ic_quiz, Color(0xFFFFF0C2)),
            VisionPoint("Visual Distance", "Fine detail can be harder to resolve than it is for humans with normal vision.", R.drawable.ic_contrast, Color(0xFFDDF3E2))
        )
    } else {
        listOf(
            VisionPoint("Dichromatic Vision", "Cats have two types of cone photoreceptors, allowing them to perceive a limited range of colors.", R.drawable.ic_cat_eyes, Color(0xFFDDF3E2)),
            VisionPoint("Color Discrimination", "Cats can distinguish certain blue and yellow hues but have difficulty distinguishing red and green.", R.drawable.ic_colors_contrast, Color(0xFFFFE0EA)),
            VisionPoint("Low-Light Vision", "Their rod-rich retinas help them see in dim lighting conditions.", R.drawable.ic_quiz, Color(0xFFFFF0C2)),
            VisionPoint("Visual Distance", "Cats have limited visual clarity at certain distances, but they are well adapted to detecting nearby movement and seeing in low-light conditions.", R.drawable.ic_contrast, Color(0xFFB1D7FD))
        )
    }

@Composable
private fun ColorPerceptionScreen(petType: PetType, onBack: () -> Unit, onLearnMore: () -> Unit) {

    val dog = petType != PetType.CAT

    BoxWithConstraints(modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) {

        val photoHeight = maxHeight * 0.36f

        Column(modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {

            RoundedPhotoHeader(
                // TODO(design asset): color_perception_cat is a low-resolution crop taken from
                // the Figma screenshot; replace it with the original photo when available.
                photoRes = if (dog) R.drawable.color_perception_dog else R.drawable.color_perception_cat,
                description = if (dog) "Golden retriever rolling with a ball" else "Kitten playing with a pink feather toy",
                height = photoHeight,
                alignment = if (dog) BiasAlignment(-0.35f, 0f) else Alignment.Center
            )

            Column(
                modifier = Modifier.padding(start = 20.dp, end = 20.dp, top = 22.dp, bottom = 32.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                Text("Color Perception", style = StoryTitleStyle, color = MaterialTheme.colorScheme.onBackground, modifier = Modifier.padding(start = 4.dp))

                Text(
                    text =
                        if (dog) {
                            "Dogs primarily distinguish blue and yellow-like colors. Red, green, and orange may appear less distinct, so dogs also rely on brightness, contrast, and movement."
                        } else {
                            "Cats see blue and yellow well, but colors such as red and green are less visible. They rely more on brightness, contrast, and movement to identify objects."
                        },
                    style = StoryBodyStyle,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(start = 4.dp, bottom = 4.dp)
                )

                colorPerceptionPoints(dog).forEachIndexed { index, point ->
                    StoryInfoRow(number = index + 1, title = point.title, detail = point.detail, iconRes = point.iconRes, tileColor = point.tile)
                }

                Spacer(Modifier.height(8.dp))

                StoryButton(text = "Learn more", onClick = onLearnMore, modifier = Modifier.align(Alignment.CenterHorizontally))
            }
        }

        ClayBackButton(
            onBack = onBack,
            modifier = Modifier.align(Alignment.TopStart).padding(start = 16.dp, top = 16.dp)
        )
    }
}

/** Learn more from Color Perception: Human vs pet swatches, then misconceptions. */
@Composable
fun ColorsContrastComparisonScreen(petType: PetType, onBack: () -> Unit) {

    val dog = petType != PetType.CAT

    StoryPager(pageCount = 2, onExit = onBack, topScrim = { it == 0 }) { page, goNext ->

        BoxWithConstraints(modifier = Modifier.fillMaxSize()) {

            if (page == 0) {

                Column(
                    modifier =
                        Modifier
                            .fillMaxSize()
                            .verticalScroll(rememberScrollState())
                            .padding(start = 20.dp, end = 20.dp, top = 84.dp, bottom = 32.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Text("How colors may look", style = StoryTitleStyle, color = MaterialTheme.colorScheme.onBackground)
                    Text(
                        text =
                            if (dog) {
                                "Dogs mainly see blues and yellows. Reds, greens, and oranges may look less distinct, so objects can appear less vivid to them."
                            } else {
                                "Cats mainly see blues and yellows. Reds and greens may look less distinct, so objects can appear less vivid to them."
                            },
                        style = StoryBodyStyle,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    VisionComparisonCard(petType = petType, containerColor = MaterialTheme.colorScheme.surface)
                    Spacer(Modifier.height(4.dp))
                    StoryButton(text = "Myths & facts", onClick = goNext, modifier = Modifier.align(Alignment.CenterHorizontally))
                }

            } else {

                val photoHeight = maxHeight * 0.48f

                Column(modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {

                    FadedPhoto(
                        photoRes = if (dog) R.drawable.color_misconceptions_dog else R.drawable.color_misconceptions_cat,
                        description = if (dog) "Dog jumping to catch a ball" else "Fluffy cat playing with a toy",
                        height = photoHeight,
                        fadeColor = StoryBlue
                    )

                    Column(
                        modifier = Modifier.padding(start = 20.dp, end = 20.dp, top = 4.dp, bottom = 32.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            text =
                                if (dog) {
                                    "Dogs rely on their ability to detect movement and see in low-light conditions, while their color perception and visual sharpness differ from those of humans."
                                } else {
                                    "Cats rely on their ability to see in low light and detect movement, while their color perception and visual sharpness differ from those of humans."
                                },
                            style = StoryBodyStyle,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )

                        Text(
                            "Misconceptions about ${petType.displayName} Vision",
                            style = TextStyle(fontFamily = PoppinsFontFamily, fontWeight = FontWeight.Bold, fontSize = 21.sp, lineHeight = 28.sp),
                            color = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.padding(top = 6.dp)
                        )

                        // Plain text, as in the design (no cards or "Myth" tags).
                        misconceptions(dog).forEach { myth ->
                            Text(myth, style = StoryBodyStyle, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }

                        Spacer(Modifier.height(4.dp))
                        StoryButton(text = "Done", onClick = onBack, showChevron = false, modifier = Modifier.align(Alignment.CenterHorizontally))
                    }
                }
            }
        }
    }
}

private fun misconceptions(dog: Boolean): List<String> =
    if (dog) {
        listOf(
            "Dogs can only see in black and white.",
            "Dogs see colors exactly as humans do.",
            "Dogs cannot see colors at all.",
            "Dogs easily distinguish every shade of red, green, and orange.",
            "Dogs can see everything clearly in total darkness."
        )
    } else {
        listOf(
            "Cats can only see in black and white.",
            "Cats see colors exactly the same way humans do.",
            "Cats cannot see red, green, or orange at all.",
            "Cats have poor vision because they see fewer colors.",
            "Cats see everything clearly in the dark."
        )
    }

/* ------------------------------------------------------------------ */
/* Why Contrast Matters                                                */
/* ------------------------------------------------------------------ */

private data class ContrastTopic(
    val title: String,
    val bullets: List<String>,
    @DrawableRes val photoRes: Int,
    val photoDescription: String,
    /** Extra photos swiped to inside the header (with page dots). */
    val morePhotos: List<Int> = emptyList()
)

private fun contrastTopics(dog: Boolean): List<ContrastTopic> =
    if (dog) {
        listOf(
            ContrastTopic(
                "Object Visibility",
                listOf(
                    "Contrast refers to the visual difference between an object and its background.",
                    "When a toy stands out from the surface beneath it, it may be easier for dogs to locate."
                ),
                R.drawable.contrast_visibility_dog,
                "Dog leaping to catch a yellow flying disc",
                morePhotos = listOf(R.drawable.contrast_visibility_dog_2)
            ),
            ContrastTopic(
                "Color Differences",
                listOf(
                    "Dogs can distinguish some shades of blue and yellow, but they have more difficulty with reds and greens than humans do."
                ),
                R.drawable.contrast_colors_dog,
                "Dog sniffing colorful chew toys"
            ),
            ContrastTopic(
                "Light and Dark",
                listOf(
                    "Contrast is not only about color but also involves differences in brightness.",
                    "A light-colored object on a dark surface, or a dark object on a light surface, may be easier to see because the object stands out from its background."
                ),
                R.drawable.contrast_light_dark_dog,
                "Dog resting its head on a dark blanket",
                morePhotos = listOf(R.drawable.contrast_light_dark_dog_2)
            ),
            ContrastTopic(
                "Recognizing Environment",
                listOf(
                    "Differences in brightness and patterns may help dogs detect changes in their surroundings, such as the edge of a step or an object on the floor.",
                    "Lighting, distance, movement, and individual eyesight also affect visibility."
                ),
                R.drawable.contrast_environment_dog,
                "Beagle sniffing the grass",
                morePhotos = listOf(R.drawable.contrast_environment_dog_2)
            )
        )
    } else {
        listOf(
            ContrastTopic(
                "Object Visibility",
                listOf(
                    "Cats distinguish certain blue and yellow hues but have difficulty distinguishing red and green.",
                    "When a toy stands out clearly from the surface beneath it, a cat may find it easier to locate."
                ),
                R.drawable.contrast_visibility_cat,
                "Cat batting at a toy mouse"
            ),
            ContrastTopic(
                "Color Differences",
                listOf(
                    "Cats can perceive some blue and yellow hues, but they do not distinguish the full range of colors that humans can.",
                    "Red and green differences may be less distinct."
                ),
                R.drawable.contrast_colors_cat,
                "Cat looking at colorful toy mice"
            ),
            ContrastTopic(
                "Light and Dark",
                listOf(
                    "Cats have adaptations that support vision in dim conditions, but they still need some light.",
                    "Low-light vision does not mean that cats can see clearly in complete darkness, and a lack of light can make objects harder to distinguish."
                ),
                R.drawable.key_points_cat,
                "Black cat lying on a sofa"
            ),
            ContrastTopic(
                "Detecting Movement",
                listOf(
                    "Cats are sensitive to movement, which helps them detect potential prey and respond to activity.",
                    "A moving toy may attract a cat's attention more readily than a stationary object, especially when the movement stands out against the background."
                ),
                R.drawable.contrast_movement_cat,
                "Cat reaching for a toy on a scratching post"
            )
        )
    }

/** "It matters because…" followed by the four contrast topic pages. */
@Composable
private fun ContrastArticle(petType: PetType, onBack: () -> Unit, onFinish: () -> Unit) {

    val dog = petType != PetType.CAT
    val topics = contrastTopics(dog)

    StoryPager(pageCount = topics.size + 1, onExit = onBack) { page, _ ->

        BoxWithConstraints(modifier = Modifier.fillMaxSize()) {

            val pageHeight = maxHeight

            if (page == 0) {

                Box(modifier = Modifier.fillMaxSize().background(if (MaterialTheme.colorScheme.background.luminance() < 0.5f) MaterialTheme.colorScheme.background else StoryYellow)) {

                    FadedPhoto(
                        photoRes = if (dog) R.drawable.contrast_matters_dog else R.drawable.contrast_matters_cat,
                        description = if (dog) "Dog holding a plush toy" else "Kitten climbing a scratching post",
                        height = pageHeight * 0.72f,
                        fadeColor = StoryYellow
                    )

                    Column(
                        modifier =
                            Modifier
                                .align(Alignment.BottomStart)
                                .fillMaxWidth()
                                .padding(start = 24.dp, end = 24.dp, bottom = pageHeight * 0.10f),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text("It matters because…", style = StoryTitleStyle, color = MaterialTheme.colorScheme.onBackground)
                        Text(
                            text =
                                if (dog) {
                                    "Dogs rely on their vision, sense of smell, and hearing to understand their environment. Their vision differs from humans and can affect how they distinguish toys, objects, and surroundings."
                                } else {
                                    "Cats rely on their vision, hearing, and sense of smell to understand their environment. Their vision is adapted for detecting movement and seeing in dim light."
                                },
                            style = StoryBodyStyle,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        // No button here: the › arrow at the top moves to the next page.
                    }
                }

            } else {

                val topic = topics[page - 1]
                val isLast = page == topics.size

                Column(modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {

                    RoundedPhotoHeader(
                        photoRes = topic.photoRes,
                        description = topic.photoDescription,
                        height = pageHeight * 0.48f,
                        morePhotos = topic.morePhotos
                    )

                    Column(
                        modifier = Modifier.padding(start = 20.dp, end = 20.dp, top = 22.dp, bottom = 32.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        StoryTitlePill(topic.title)
                        StoryBulletCard(topic.bullets)
                        if (isLast) {
                            Spacer(Modifier.height(4.dp))
                            StoryButton(text = "Done", onClick = onFinish, showChevron = false, modifier = Modifier.align(Alignment.CenterHorizontally))
                        }
                    }
                }
            }
        }
    }
}
