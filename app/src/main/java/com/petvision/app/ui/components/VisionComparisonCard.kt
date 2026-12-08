package com.petvision.app.ui.components

import com.petvision.app.ui.components.ClayCard
import android.graphics.Color as AndroidColor
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.petvision.app.data.model.PetType
import com.petvision.app.domain.vision.CatVisionSimulator
import com.petvision.app.domain.vision.DogVisionSimulator
import com.petvision.app.domain.vision.VisionSimulator

private data class ComparisonColor(
    val name: String,
    val argb: Int
)

@Composable
fun VisionComparisonCard(
    petType: PetType,
    modifier: Modifier = Modifier,
    containerColor: Color = MaterialTheme.colorScheme.surfaceVariant
) {
    val simulator: VisionSimulator? =
        remember(petType) {
            when (petType) {
                PetType.DOG ->
                    DogVisionSimulator()

                PetType.CAT ->
                    CatVisionSimulator()

                PetType.RABBIT,
                PetType.HAMSTER ->
                    null
            }
        }

    if (simulator == null) {
        return
    }

    val colors =
        remember {
            listOf(
                ComparisonColor(
                    name = "Red",
                    argb =
                        AndroidColor.rgb(
                            255,
                            0,
                            0
                        )
                ),
                ComparisonColor(
                    name = "Green",
                    argb =
                        AndroidColor.rgb(
                            0,
                            255,
                            0
                        )
                ),
                ComparisonColor(
                    name = "Blue",
                    argb =
                        AndroidColor.rgb(
                            0,
                            0,
                            255
                        )
                ),
                ComparisonColor(
                    name = "Yellow",
                    argb =
                        AndroidColor.rgb(
                            255,
                            255,
                            0
                        )
                )
            )
        }

    ClayCard(
        modifier =
            modifier.fillMaxWidth(),
        shape =
            RoundedCornerShape(20.dp),
        color = containerColor
    ) {
        Column(
            modifier =
                Modifier.padding(18.dp)
        ) {
            Text(
                text =
                    "🎨 Human vs ${petType.displayName}",
                style =
                    MaterialTheme.typography.titleMedium,
                fontWeight =
                    FontWeight.Bold
            )

            Text(
                text =
                    "Controlled color examples using the same RGB transformation as the live Pet Vision camera.",
                style =
                    MaterialTheme.typography.bodyMedium,
                color =
                    MaterialTheme.colorScheme.onSurfaceVariant,
                modifier =
                    Modifier.padding(
                        top = 4.dp,
                        bottom = 16.dp
                    )
            )

            colors.forEachIndexed { index, item ->
                ComparisonRow(
                    name = item.name,
                    sourceColor =
                        Color(item.argb),
                    transformedColor =
                        Color(
                            simulator.transformColor(
                                item.argb
                            )
                        ),
                    petLabel =
                        petType.displayName
                )

                if (index != colors.lastIndex) {
                    Spacer(
                        modifier =
                            Modifier.height(12.dp)
                    )
                }
            }

            Text(
                text =
                    "These swatches demonstrate the application's transformation behavior and should not be interpreted as an exact representation of subjective animal vision.",
                style =
                    MaterialTheme.typography.bodySmall,
                color =
                    MaterialTheme.colorScheme.onSurfaceVariant,
                modifier =
                    Modifier.padding(
                        top = 16.dp
                    )
            )
        }
    }
}

@Composable
private fun ComparisonRow(
    name: String,
    sourceColor: Color,
    transformedColor: Color,
    petLabel: String
) {
    Column {
        Text(
            text = name,
            style =
                MaterialTheme.typography.labelLarge,
            fontWeight =
                FontWeight.SemiBold
        )

        Spacer(
            modifier =
                Modifier.height(7.dp)
        )

        Row(
            modifier =
                Modifier.fillMaxWidth(),
            horizontalArrangement =
                Arrangement.spacedBy(10.dp)
        ) {
            ComparisonSwatch(
                label = "Human",
                color = sourceColor,
                modifier =
                    Modifier.weight(1f)
            )

            ComparisonSwatch(
                label = petLabel,
                color = transformedColor,
                modifier =
                    Modifier.weight(1f)
            )
        }
    }
}

@Composable
private fun ComparisonSwatch(
    label: String,
    color: Color,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
    ) {
        Surface(
            modifier =
                Modifier
                    .fillMaxWidth()
                    .height(64.dp),
            shape =
                RoundedCornerShape(14.dp),
            color = color,
            border =
                BorderStroke(
                    width = 1.dp,
                    color =
                        MaterialTheme.colorScheme.outline
                )
        ) {}

        Text(
            text = label,
            style =
                MaterialTheme.typography.labelMedium,
            color =
                MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign =
                TextAlign.Center,
            modifier =
                Modifier
                    .fillMaxWidth()
                    .padding(
                        top = 5.dp
                    )
        )
    }
}