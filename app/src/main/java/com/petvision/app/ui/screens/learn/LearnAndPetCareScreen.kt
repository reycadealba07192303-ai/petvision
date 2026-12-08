package com.petvision.app.ui.screens.learn

import com.petvision.app.ui.components.StrokedIcon

import androidx.compose.runtime.saveable.rememberSaveable
import com.petvision.app.ui.components.ClayPetToggle
import com.petvision.app.ui.components.ClayCard
import com.petvision.app.ui.components.ClayChevron
import com.petvision.app.ui.components.ClayDefaults
import com.petvision.app.ui.components.ClayDepth
import com.petvision.app.ui.components.FloatingNavSpacer
import com.petvision.app.ui.components.clay
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.petvision.app.R
import com.petvision.app.data.model.PetType

private val LearnBackground = Color(0xFFB1D7FD)
private val LearnAccent = Color(0xFF135496)
private val LearnTitleColor = Color(0xFF181712)
private val LearnDescriptionColor = Color(0xFF181712)

@Composable
fun LearnAndPetCareScreen(
    onBack: () -> Unit,
    onOpenHowPetsSee: (PetType) -> Unit,
    onOpenColorsContrast: (PetType) -> Unit,
    onOpenEyeCare: (PetType) -> Unit,
    onOpenHealth: (PetType) -> Unit
) {
    // Saved so the Dog/Cat choice survives going into a topic and coming back.
    var selectedPet by rememberSaveable { mutableStateOf(PetType.DOG) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp)
    ) {
        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Learn & Pet Care",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground
        )

        Text(
            text = "Explore topics about pet vision and helpful guides for your pets.",
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(top = 2.dp, bottom = 16.dp)
        )

        ClayPetToggle(
            selectedPet = selectedPet,
            onSelect = { selectedPet = it },
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 18.dp)
        )

        LearnCareCard(
            title = "How Pets See",
            description = "Understanding their amazing vision",
            imageRes = if (selectedPet == PetType.CAT) R.drawable.ic_cat_eyes else R.drawable.ic_dog_eyes,
            onClick = { onOpenHowPetsSee(selectedPet) }
        )

        Spacer(modifier = Modifier.height(14.dp))

        LearnCareCard(
            title = "Colors & Contrast",
            description = "How pets perceive colors",
            imageRes = R.drawable.ic_colors_contrast,
            onClick = { onOpenColorsContrast(selectedPet) }
        )

        Spacer(modifier = Modifier.height(14.dp))

        LearnCareCard(
            title = "Eye Care",
            description = "Signs, prevention and veterinary care",
            imageRes = R.drawable.ic_eye_care,
            onClick = { onOpenEyeCare(selectedPet) }
        )

        Spacer(modifier = Modifier.height(14.dp))

        LearnCareCard(
            title = "Health",
            description = "Keep your pet active and happy",
            imageRes = R.drawable.ic_health,
            onClick = { onOpenHealth(selectedPet) }
        )

        Spacer(modifier = Modifier.height(24.dp))

        FloatingNavSpacer()
    }
}

@Composable
private fun LearnCareCard(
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
