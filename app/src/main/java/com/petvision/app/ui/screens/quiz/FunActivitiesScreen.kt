package com.petvision.app.ui.screens.quiz

import androidx.activity.compose.BackHandler
import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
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
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.petvision.app.R
import com.petvision.app.ui.components.ClayBackButton
import com.petvision.app.ui.components.ClayCard
import com.petvision.app.ui.components.ClayChevron
import com.petvision.app.ui.components.PhotoInfoScreen
import com.petvision.app.ui.screens.learn.RoundedPhotoHeader
import com.petvision.app.ui.screens.learn.StoryBodyStyle
import com.petvision.app.ui.screens.learn.StoryButton
import com.petvision.app.ui.screens.learn.StoryPager
import com.petvision.app.ui.screens.learn.StoryTitlePill
import com.petvision.app.ui.theme.PoppinsFontFamily

/*
 * Fun Activities (Figma "ACTIVITIES 3–8"): intro photo card → list of activities as
 * yellow clay cards → swipeable detail pages (photo, title pill, description card).
 */

private val ActivitiesBlue = Color(0xFFB1D7FD)
private val ActivitiesInk = Color(0xFF181712)
private val ActivityYellow = Color(0xFFFFE14F)

// Detail page cards (title pill + description), Figma "This or That": palette #D2E8FF
// instead of white, still clay.
private val ActivityCardBlue = Color(0xFFD2E8FF)

private data class FunActivity(
    val title: String,
    val description: String,
    @DrawableRes val imageRes: Int,
    val imageDescription: String
)

private val funActivities = listOf(
    FunActivity(
        "This or That?",
        "Give your pet two fun options and discover which they prefer. From favorite toys to tasty treats, this activity lets you explore your pet’s preferences while enjoying playful moments.",
        R.drawable.activity_this_or_that,
        "Grey cat resting beside a golden retriever"
    ),
    FunActivity(
        "Hide-and-Seek",
        "Play hide-and-seek with your pet by hiding in safe spots and encouraging them to find you. It stimulates their senses through exploration and play.",
        R.drawable.activity_hide_and_seek,
        "Cat hiding under a sofa"
    ),
    FunActivity(
        "Walk Together",
        "Taking walks helps you spend time with your dog and provides them with the exercise they need. By taking walks with your pets, they get to use their different senses.",
        R.drawable.activity_walk_together,
        "Cat and dog walking together on a path"
    ),
    FunActivity(
        "Create Memories",
        "Bonding with your pets can also be recorded in photos or video. You can take the opportunity to capture your pet at play, perform tricks, and bonding time with you.",
        R.drawable.activity_create_memories,
        "Cat and dog cuddling in a dog house"
    )
)

private enum class ActivitiesStage { INTRO, LIST, DETAIL }

@Composable
fun FunActivitiesScreen(onBack: () -> Unit) {

    var stage by rememberSaveable { mutableStateOf(ActivitiesStage.INTRO) }
    var openedIndex by rememberSaveable { mutableStateOf(0) }

    BackHandler(enabled = stage != ActivitiesStage.INTRO) {
        stage = if (stage == ActivitiesStage.DETAIL) ActivitiesStage.LIST else ActivitiesStage.INTRO
    }

    when (stage) {

        ActivitiesStage.INTRO ->
            PhotoInfoScreen(
                photoRes = R.drawable.activities_intro,
                morePhotos = listOf(R.drawable.activities_intro_2),
                photoDescription = "Golden retriever and cat resting together",
                title = "Fun Activities",
                body = "Create special bonding moments with your pet!",
                onBack = onBack,
                onButtonClick = { stage = ActivitiesStage.LIST }
            )

        ActivitiesStage.LIST ->
            ActivitiesList(
                onBack = { stage = ActivitiesStage.INTRO },
                onOpen = { index ->
                    openedIndex = index
                    stage = ActivitiesStage.DETAIL
                }
            )

        ActivitiesStage.DETAIL ->
            StoryPager(
                pageCount = funActivities.size,
                initialPage = openedIndex,
                // As in the Figma "This or That" frame: arrows only, no page dots.
                showDots = false,
                onExit = { stage = ActivitiesStage.LIST }
            ) { page, _ ->
                ActivityDetailPage(
                    activity = funActivities[page],
                    isLast = page == funActivities.lastIndex,
                    onDone = { stage = ActivitiesStage.LIST }
                )
            }
    }
}

@Composable
private fun ActivitiesList(onBack: () -> Unit, onOpen: (Int) -> Unit) {

    Column(
        modifier =
            Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {

        Spacer(Modifier.height(2.dp))

        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(top = 14.dp)) {
            ClayBackButton(onBack = onBack)
            Text(
                "Fun Activities",
                style = TextStyle(fontFamily = PoppinsFontFamily, fontWeight = FontWeight.Bold, fontSize = 26.sp),
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.padding(start = 14.dp)
            )
        }

        Text(
            "Pick an activity to try with your pet today.",
            style = StoryBodyStyle,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(start = 4.dp, bottom = 4.dp)
        )

        funActivities.forEachIndexed { index, activity ->
            ClayCard(
                onClick = { onOpen(index) },
                color = ActivityYellow,
                shape = RoundedCornerShape(28.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Image(
                        painter = painterResource(activity.imageRes),
                        contentDescription = null,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.size(70.dp).clip(CircleShape)
                    )
                    Column(modifier = Modifier.weight(1f).padding(horizontal = 14.dp)) {
                        Text(
                            activity.title,
                            style = TextStyle(fontFamily = PoppinsFontFamily, fontWeight = FontWeight.Bold, fontSize = 19.sp),
                            color = ActivitiesInk
                        )
                        Text(
                            "Activity ${index + 1} of ${funActivities.size}",
                            style = TextStyle(fontFamily = PoppinsFontFamily, fontSize = 14.sp),
                            color = Color(0xFF63410D),
                            modifier = Modifier.padding(top = 2.dp)
                        )
                    }
                    ClayChevron(background = MaterialTheme.colorScheme.surface)
                }
            }
        }

        Spacer(Modifier.height(24.dp))
    }
}

@Composable
private fun ActivityDetailPage(activity: FunActivity, isLast: Boolean, onDone: () -> Unit) {

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {

        val photoHeight = maxHeight * 0.42f

        Column(modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {

            RoundedPhotoHeader(
                photoRes = activity.imageRes,
                description = activity.imageDescription,
                height = photoHeight
            )

            Column(
                modifier = Modifier.padding(start = 20.dp, end = 20.dp, top = 22.dp, bottom = 32.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                val isDark = MaterialTheme.colorScheme.background.luminance() < 0.5f
                val cardColor = if (isDark) MaterialTheme.colorScheme.surface else ActivityCardBlue

                StoryTitlePill(activity.title, color = cardColor)

                ClayCard(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(26.dp), color = cardColor) {
                    Text(
                        activity.description,
                        style = StoryBodyStyle,
                        color = if (isDark) MaterialTheme.colorScheme.onSurfaceVariant else ActivitiesInk,
                        modifier = Modifier.padding(18.dp)
                    )
                }

                if (isLast) {
                    Spacer(Modifier.height(4.dp))
                    StoryButton(text = "Done", onClick = onDone, showChevron = false, modifier = Modifier.align(Alignment.CenterHorizontally))
                }
            }
        }
    }
}
