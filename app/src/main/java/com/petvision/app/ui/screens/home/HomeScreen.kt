package com.petvision.app.ui.screens.home

import com.petvision.app.ui.components.StrokedIcon

import com.petvision.app.ui.components.ClayButton
import com.petvision.app.ui.components.ClayCard
import com.petvision.app.ui.components.ClayChevron
import com.petvision.app.ui.components.FloatingNavSpacer
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.petvision.app.R

/*
 * Home screen colors follow the blue "Home" mockup rather than the global
 * green theme, so they are defined locally to this screen.
 */
private val HomeBackground = Color(0xFFB1D7FD)
private val HomeCardSurface = Color(0xFFFFFFFF)
private val HomeTitleColor = Color(0xFF181712)
private val HomeSubtitleColor = Color(0xFF3C4A63)
private val DidYouKnowTitleColor = Color(0xFF1C5BA6)
private val DidYouKnowBodyColor = Color(0xFF2E6CB8)
private val DidYouKnowButtonColor = Color(0xFF135496)
private val CardTitleColor = Color(0xFF181712)
private val CardDescriptionColor = Color(0xFF181712)

@Composable
fun HomeScreen(
    onOpenCamera: () -> Unit,
    onOpenEyeCare: () -> Unit,
    onOpenQuiz: () -> Unit,
    onOpenLearn: () -> Unit
) {

    Column(
        modifier =
            Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
    ) {

        Spacer(modifier = Modifier.height(28.dp))

        Text(
            text = "Hello Pet Lover!",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground
        )

        Text(
            text = "What do you like to do today?",
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(top = 2.dp, bottom = 18.dp)
        )

        DidYouKnowCard(onLearnMore = onOpenLearn)

        Spacer(modifier = Modifier.height(18.dp))

        HomeFeatureCard(
            title = "Pet Vision Camera",
            description = "See through your pet's eyes.",
            iconRes = R.drawable.nav_camera,
            onClick = onOpenCamera
        )

        Spacer(modifier = Modifier.height(16.dp))

        HomeFeatureCard(
            title = "Eye Care",
            description = "Signs, prevention and veterinary care.",
            iconRes = R.drawable.ic_eye_care,
            onClick = onOpenEyeCare
        )

        Spacer(modifier = Modifier.height(16.dp))

        HomeFeatureCard(
            title = "Quiz & Activity",
            description = "Test what you know about pet vision.",
            iconRes = R.drawable.nav_activities,
            onClick = onOpenQuiz
        )

        Spacer(modifier = Modifier.height(24.dp))

        FloatingNavSpacer()
    }
}

@Composable
private fun DidYouKnowCard(
    onLearnMore: () -> Unit
) {

    ClayCard(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(26.dp),
        color = MaterialTheme.colorScheme.surface
    ) {

        Column(
            modifier =
                Modifier
                    .fillMaxWidth()
                    .padding(20.dp)
        ) {

            Text(
                text = "Did you know?",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )

            Text(
                text =
                    "Dogs see mostly blue and yellow, so a red ball " +
                        "can look dull to them on green grass.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(top = 8.dp, bottom = 16.dp)
            )

            ClayButton(
                onClick = onLearnMore,
                shape = RoundedCornerShape(14.dp),
                containerColor = DidYouKnowButtonColor,
                contentColor = Color.White
            ) {

                Text(
                    text = "Learn more",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
private fun HomeFeatureCard(
    title: String,
    description: String,
    iconRes: Int,
    onClick: () -> Unit
) {

    ClayCard(
        modifier =
            Modifier
                .fillMaxWidth()
                .height(112.dp),
        onClick = onClick,
        shape = RoundedCornerShape(26.dp),
        color = MaterialTheme.colorScheme.surface
    ) {

        Row(
            modifier =
                Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            StrokedIcon(iconRes = iconRes,
                contentDescription = null,
                contentScale = ContentScale.Fit,
                modifier = Modifier.size(72.dp)
            )

            Column(
                modifier =
                    Modifier
                        .weight(1f)
                        .padding(start = 16.dp, end = 8.dp)
            ) {

                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Text(
                    text = description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(top = 4.dp)
                )
            }

            ClayChevron()
        }
    }
}
