package com.petvision.app.ui.screens.camera

import com.petvision.app.ui.components.StrokedIcon

import com.petvision.app.ui.components.ClayCard
import com.petvision.app.ui.components.ClayChevron
import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.petvision.app.R
import com.petvision.app.data.model.PetType

private val PetSelectionBackground = Color(0xFFB1D7FD)

/** Icon and text opacity on the unavailable "More Pets" card. */
private const val MORE_PETS_ALPHA = 0.4f

@Composable
fun PetSelectionScreen(
    onBack: () -> Unit,
    onPetSelected: (PetType) -> Unit
) {

    Column(
        modifier =
            Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(
                    horizontal = 24.dp
                )
    ) {

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text =
                "Pet Vision Camera",
            style =
                MaterialTheme
                    .typography
                    .headlineMedium,
            fontWeight =
                FontWeight.Bold
        )

        Text(
            text =
                "Choose a pet to simulate vision",
            style =
                MaterialTheme
                    .typography
                    .bodyLarge,
            color =
                MaterialTheme
                    .colorScheme
                    .onSurfaceVariant,
            modifier =
                Modifier.padding(
                    top = 2.dp,
                    bottom = 22.dp
                )
        )

        PetSelectionCard(
            title =
                "Dog",
            description =
                "See the world like a dog",
            imageRes =
                R.drawable.onboarding_golden_puppy,
            onClick = {
                onPetSelected(
                    PetType.DOG
                )
            }
        )

        Spacer(
            modifier =
                Modifier.height(
                    14.dp
                )
        )

        PetSelectionCard(
            title =
                "Cat",
            description =
                "See the world like a cat",
            imageRes =
                R.drawable.onboarding_orange_cat,
            onClick = {
                onPetSelected(
                    PetType.CAT
                )
            }
        )

        Spacer(
            modifier =
                Modifier.height(
                    14.dp
                )
        )

        MorePetsCard()
    }
}

@Composable
private fun PetSelectionCard(
    title: String,
    description: String,
    @DrawableRes imageRes: Int,
    onClick: () -> Unit
) {

    ClayCard(
        modifier =
            Modifier
                .fillMaxWidth()
                .height(
                    108.dp
                ),
        onClick = onClick,
        shape =
            RoundedCornerShape(
                26.dp
            ),
        color = MaterialTheme.colorScheme.surface
    ) {

        Row(
            modifier =
                Modifier
                    .fillMaxSize()
                    .padding(
                        horizontal = 10.dp,
                        vertical = 10.dp
                    ),
            verticalAlignment =
                Alignment.CenterVertically
        ) {

            StrokedIcon(iconRes = imageRes,
                contentDescription =
                    null,
                contentScale =
                    ContentScale.Fit,
                modifier =
                    Modifier.size(
                        72.dp
                    )
            )

            Column(
                modifier =
                    Modifier
                        .weight(
                            1f
                        )
                        .padding(
                            start = 18.dp
                        )
            ) {

                Text(
                    text =
                        title,
                    style =
                        MaterialTheme
                            .typography
                            .titleLarge,
                    fontWeight =
                        FontWeight.Bold
                )

                Text(
                    text =
                        description,
                    style =
                        MaterialTheme
                            .typography
                            .bodyLarge,
                    color =
                        MaterialTheme
                            .colorScheme
                            .onSurfaceVariant,
                    modifier =
                        Modifier.padding(
                            top = 8.dp
                        )
                )
            }

            ClayChevron(
                modifier =
                    Modifier.padding(
                        end = 8.dp
                    )
            )
        }
    }
}

@Composable
private fun MorePetsCard() {

    ClayCard(
        modifier =
            Modifier
                .fillMaxWidth()
                .height(
                    108.dp
                ),
        shape =
            RoundedCornerShape(
                26.dp
            ),
        color = MaterialTheme.colorScheme.surface
    ) {

        Row(
            modifier =
                Modifier
                    .fillMaxSize()
                    .padding(
                        horizontal = 10.dp,
                        vertical = 10.dp
                    ),
            verticalAlignment =
                Alignment.CenterVertically
        ) {

            StrokedIcon(iconRes = R.drawable.ic_more_pets,
                contentDescription =
                    null,
                contentScale =
                    ContentScale.Fit,
                modifier =
                    Modifier
                        .size(
                            72.dp
                        )
                        // Low opacity: More Pets is not available yet.
                        .alpha(MORE_PETS_ALPHA)
            )

            Column(
                modifier =
                    Modifier
                        .weight(
                            1f
                        )
                        .padding(
                            start = 18.dp
                        )
                        .alpha(MORE_PETS_ALPHA)
            ) {

                Text(
                    text =
                        "More Pets",
                    style =
                        MaterialTheme
                            .typography
                            .titleLarge,
                    fontWeight =
                        FontWeight.Bold
                )

                Text(
                    text =
                        "Coming soon",
                    style =
                        MaterialTheme
                            .typography
                            .bodyLarge,
                    color =
                        MaterialTheme
                            .colorScheme
                            .onSurfaceVariant,
                    modifier =
                        Modifier.padding(
                            top = 8.dp
                        )
                )
            }

            // Shown as in the design; muted because More Pets is not available yet.
            ClayChevron(
                tint =
                    Color(0xFFA9B6C6),
                modifier =
                    Modifier.padding(
                        end = 8.dp
                    )
            )
        }
    }
}
