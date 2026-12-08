package com.petvision.app.ui.screens.quiz

import com.petvision.app.ui.components.StrokedIcon

import com.petvision.app.ui.components.ClayChevron
import com.petvision.app.ui.components.FloatingNavSpacer
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import com.petvision.app.ui.components.ClayCard
import androidx.annotation.DrawableRes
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
import androidx.compose.foundation.shape.RoundedCornerShape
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
import com.petvision.app.R

private val QuizBackground = Color(0xFFB1D7FD)
private val QuizTitleColor = Color(0xFF181712)
private val QuizDescriptionColor = Color(0xFF181712)

@Composable
fun QuizAndActivitiesScreen(
    onOpenDailyQuiz: () -> Unit,
    onOpenFunActivities: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp)
    ) {
        Spacer(modifier = Modifier.height(28.dp))

        Text(
            text = "Quiz & Activities",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground
        )

        Text(
            text = "Learn while having fun!",
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(top = 2.dp, bottom = 20.dp)
        )

        QuizActivityCard(
            title = "Daily Quiz",
            description = "Answer and earn points!",
            imageRes = R.drawable.ic_quiz,
            onClick = onOpenDailyQuiz
        )

        Spacer(modifier = Modifier.height(16.dp))

        QuizActivityCard(
            title = "Fun Activities",
            description = "Bonding experience with your pets.",
            imageRes = R.drawable.nav_activities,
            onClick = onOpenFunActivities
        )

        Spacer(modifier = Modifier.height(24.dp))

        FloatingNavSpacer()
    }
}

@Composable
private fun QuizActivityCard(
    title: String,
    description: String,
    @DrawableRes imageRes: Int,
    onClick: () -> Unit
) {
    ClayCard(
        modifier = Modifier
            .fillMaxWidth()
            .height(112.dp),
        onClick = onClick,
        shape = RoundedCornerShape(26.dp),
        color = MaterialTheme.colorScheme.surface
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            StrokedIcon(iconRes = imageRes,
                contentDescription = null,
                contentScale = ContentScale.Fit,
                modifier = Modifier.size(64.dp)
            )

            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(start = 16.dp)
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
                    modifier = Modifier.padding(top = 6.dp)
                )
            }

            ClayChevron(modifier = Modifier.padding(start = 4.dp))
        }
    }
}
