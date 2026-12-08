package com.petvision.app.ui.screens.health

import com.petvision.app.ui.components.StrokedIcon

import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.runtime.LaunchedEffect
import kotlinx.coroutines.delay
import com.petvision.app.data.model.PetType
import com.petvision.app.ui.components.ClayBackButton
import com.petvision.app.ui.components.ClayCard
import com.petvision.app.ui.components.ClayChevron
import com.petvision.app.ui.components.FloatingNavSpacer
import com.petvision.app.ui.components.clay
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.petvision.app.R

private val HealthBackground = Color(0xFFB1D7FD)
private val HealthTitleColor = Color(0xFF181712)
private val HealthDescriptionColor = Color(0xFF181712)

@Composable
fun HealthScreen(
    initialPet: PetType,
    onBack: () -> Unit,
    onOpenHydration: (PetType) -> Unit,
    onOpenNutrition: (PetType) -> Unit,
    onOpenExercise: (PetType) -> Unit
) {
    // The pet is chosen with the Dog/Cat toggle in Learn & Pet Care.
    val pet = initialPet
    val images = listOf(R.drawable.health_banner_art1, R.drawable.health_banner_art2)
    // Endless loop with no page dots: a very large virtual page count, starting in the
    // middle, so the illustrations always slide forward (1 → 2 → 1 → 2 …) and can be
    // swiped either way without reaching an end.
    val loopPageCount = Int.MAX_VALUE
    val loopStartPage = (loopPageCount / 2).let { it - it % images.size }
    val pagerState = rememberPagerState(initialPage = loopStartPage, pageCount = { loopPageCount })
    Column(
        modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background).verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp)
    ) {
        Spacer(Modifier.height(16.dp))
        Box(Modifier.fillMaxWidth().height(52.dp)) {
            ClayBackButton(onBack = onBack, modifier = Modifier.align(Alignment.CenterStart))
            Text("Health", style = MaterialTheme.typography.headlineMedium, color = MaterialTheme.colorScheme.onBackground,
                fontWeight = FontWeight.Bold, modifier = Modifier.align(Alignment.Center))
        }
        Spacer(Modifier.height(20.dp))
        // Banner as in the design: gradient paws behind, pets standing on the card's bottom edge.
        // The two pet illustrations alternate automatically (and can be swiped).
        // Restarts after every page change, so a manual swipe also gets the full 4 s.
        LaunchedEffect(pagerState.settledPage) {
            delay(4000)
            pagerState.animateScrollToPage(pagerState.currentPage + 1)
        }
        BoxWithConstraints(
            Modifier.fillMaxWidth().height(210.dp).clay(shape = RoundedCornerShape(26.dp), color = MaterialTheme.colorScheme.surface)
        ) {
            Image(painter = painterResource(R.drawable.health_banner_paw_big), contentDescription = null,
                contentScale = ContentScale.Fit,
                modifier = Modifier.align(Alignment.CenterStart).padding(start = maxWidth * 0.05f).width(maxWidth * 0.33f))
            Image(painter = painterResource(R.drawable.health_banner_paw_small), contentDescription = null,
                contentScale = ContentScale.Fit,
                modifier = Modifier.align(Alignment.CenterEnd).padding(end = maxWidth * 0.07f, top = 40.dp).width(maxWidth * 0.13f))
            HorizontalPager(state = pagerState, modifier = Modifier.fillMaxSize()) { page ->
                val index = page % images.size
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.BottomCenter) {
                    Image(painter = painterResource(images[index]), contentDescription = when(index) {
                        0 -> "Dog and cat health illustration"; else -> "Corgi and cat health illustration"
                    }, contentScale = ContentScale.Fit, alignment = Alignment.BottomCenter,
                        modifier = Modifier.fillMaxHeight().padding(top = 14.dp))
                }
            }
        }
        Spacer(Modifier.height(26.dp))
        HealthMenuCard(R.drawable.ic_hydration, "Daily Hydration", "Fresh water keeps your ${pet.displayName.lowercase()} healthy.") { onOpenHydration(pet) }
        Spacer(Modifier.height(16.dp))
        HealthMenuCard(R.drawable.ic_nutrition, "Proper Nutrition", "Balanced meals help your ${pet.displayName.lowercase()} thrive.") { onOpenNutrition(pet) }
        Spacer(Modifier.height(16.dp))
        HealthMenuCard(R.drawable.ic_exercise, "Daily Exercise", "Play keeps your ${pet.displayName.lowercase()} active.") { onOpenExercise(pet) }
        Spacer(Modifier.height(28.dp))
        FloatingNavSpacer()
    }
}

@Composable
private fun HealthMenuCard(iconRes: Int, title: String, subtitle: String, onClick: () -> Unit) {
    ClayCard(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth().height(104.dp)
    ) {
    Row(
        modifier = Modifier.fillMaxSize().padding(horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        StrokedIcon(iconRes = iconRes, contentDescription = null,
            modifier = Modifier.size(64.dp), contentScale = ContentScale.Fit)
        Column(modifier = Modifier.weight(1f).padding(start = 18.dp)) {
            Text(title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface)
            Text(subtitle, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(top = 6.dp))
        }
        ClayChevron(modifier = Modifier.padding(start = 4.dp))
    }
    }
}
