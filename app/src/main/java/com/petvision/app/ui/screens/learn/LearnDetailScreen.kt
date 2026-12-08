package com.petvision.app.ui.screens.learn

import com.petvision.app.ui.theme.PetVisionFeatureColors
import com.petvision.app.ui.components.ChevronIcon
import androidx.compose.foundation.layout.PaddingValues
import com.petvision.app.ui.components.ClayButton
import com.petvision.app.ui.components.ClayCard
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.size
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.petvision.app.R
import com.petvision.app.data.model.LearningTopic
import com.petvision.app.data.model.MythFactItem
import com.petvision.app.data.repository.LearnExtensionRepository
import com.petvision.app.ui.components.BackLabel
import com.petvision.app.ui.components.VisionComparisonCard

@Composable
fun LearnDetailScreen(
    topic: LearningTopic,
    onBack: () -> Unit,
    onOpenQuiz: () -> Unit
) {

    if (topic.id == "dog_color" || topic.id == "cat_color") {
        HowPetsSeeScreen(petType = topic.petType, onBack = onBack)
        return
    }

    val extension =
        LearnExtensionRepository.getExtension(
            topic.id
        )

    val showColorComparison =
        topic.id == "dog_color" ||
                topic.id == "cat_color"

    LazyColumn(
        modifier =
            Modifier
                .fillMaxSize(),
        contentPadding =
            PaddingValues(
                horizontal = 20.dp
            )
    ) {

        item {

            BackLabel(
                onBack = onBack
            )

            Text(
                text =
                    "${topic.petType.emoji} ${topic.petType.displayName} Vision",
                style =
                    MaterialTheme
                        .typography
                        .labelLarge,
                color =
                    MaterialTheme
                        .colorScheme
                        .primary,
                fontWeight =
                    FontWeight.SemiBold
            )

            Spacer(
                modifier =
                    Modifier.height(
                        6.dp
                    )
            )

            Text(
                text =
                    "${topic.emoji} ${topic.title}",
                style =
                    MaterialTheme
                        .typography
                        .headlineMedium,
                fontWeight =
                    FontWeight.Bold
            )

            Text(
                text =
                    topic.introduction,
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
                        top = 10.dp,
                        bottom = 22.dp
                    )
            )
        }

        topic.sections.forEachIndexed {
                index,
                section ->

            item {

                Text(
                    text =
                        section.title,
                    style =
                        MaterialTheme
                            .typography
                            .titleLarge,
                    fontWeight =
                        FontWeight.Bold,
                    modifier =
                        Modifier.padding(
                            top = 10.dp,
                            bottom = 6.dp
                        )
                )

                Text(
                    text =
                        section.content,
                    style =
                        MaterialTheme
                            .typography
                            .bodyLarge,
                    color =
                        MaterialTheme
                            .colorScheme
                            .onSurfaceVariant
                )

                Spacer(
                    modifier =
                        Modifier.height(
                            18.dp
                        )
                )

                if (
                    showColorComparison &&
                    index == 1
                ) {

                    VisionComparisonCard(
                        petType =
                            topic.petType
                    )

                    Spacer(
                        modifier =
                            Modifier.height(
                                24.dp
                            )
                    )
                }
            }
        }

        if (
            extension != null
        ) {

            item {

                Spacer(
                    modifier =
                        Modifier.height(
                            8.dp
                        )
                )

                Text(
                    text =
                        "🧠 Myth vs Fact",
                    style =
                        MaterialTheme
                            .typography
                            .titleLarge,
                    fontWeight =
                        FontWeight.Bold
                )

                Text(
                    text =
                        "Common misconceptions about this part of ${topic.petType.displayName.lowercase()} vision.",
                    style =
                        MaterialTheme
                            .typography
                            .bodyMedium,
                    color =
                        MaterialTheme
                            .colorScheme
                            .onSurfaceVariant,
                    modifier =
                        Modifier.padding(
                            top = 4.dp,
                            bottom = 8.dp
                        )
                )
            }

            extension
                .mythsAndFacts
                .forEach { item ->

                    item {

                        MythFactCard(
                            item =
                                item
                        )
                    }
                }

            item {

                Spacer(
                    modifier =
                        Modifier.height(
                            24.dp
                        )
                )

                PracticalTipsCard(
                    petName =
                        topic.petType.displayName,
                    tips =
                        extension.practicalTips
                )

                Spacer(
                    modifier =
                        Modifier.height(
                            28.dp
                        )
                )
            }
        }

        item {

            ClayCard(color = PetVisionFeatureColors.InfoCard, 
                modifier =
                    Modifier.fillMaxWidth()
            ) {

                Column(
                    modifier =
                        Modifier.padding(
                            18.dp
                        )
                ) {

                    Text(
                        text =
                            "✅ Key Takeaways",
                        style =
                            MaterialTheme
                                .typography
                                .titleMedium,
                        fontWeight =
                            FontWeight.Bold
                    )

                    Spacer(
                        modifier =
                            Modifier.height(
                                8.dp
                            )
                    )

                    topic
                        .keyTakeaways
                        .forEach { takeaway ->

                            Row(
                                modifier =
                                    Modifier
                                        .fillMaxWidth()
                                        .padding(
                                            vertical = 4.dp
                                        ),
                                verticalAlignment =
                                    Alignment.Top
                            ) {

                                Text(
                                    text =
                                        "•"
                                )

                                Text(
                                    text =
                                        takeaway,
                                    style =
                                        MaterialTheme
                                            .typography
                                            .bodyMedium,
                                    modifier =
                                        Modifier.padding(
                                            start = 8.dp
                                        )
                                )
                            }
                        }
                }
            }

            Spacer(
                modifier =
                    Modifier.height(
                        28.dp
                    )
            )

            Text(
                text =
                    "📚 References",
                style =
                    MaterialTheme
                        .typography
                        .titleLarge,
                fontWeight =
                    FontWeight.Bold
            )

            Text(
                text =
                    "Scientific sources supporting this educational topic.",
                style =
                    MaterialTheme
                        .typography
                        .bodyMedium,
                color =
                    MaterialTheme
                        .colorScheme
                        .onSurfaceVariant,
                modifier =
                    Modifier.padding(
                        top = 4.dp,
                        bottom = 4.dp
                    )
            )
        }

        topic.references.forEach { reference ->

            item {

                ClayCard(color = PetVisionFeatureColors.InfoCard, 
                    modifier =
                        Modifier
                            .fillMaxWidth()
                            .padding(
                                vertical = 6.dp
                            )
                ) {

                    Column(
                        modifier =
                            Modifier.padding(
                                14.dp
                            )
                    ) {

                        Text(
                            text =
                                "${reference.authors} (${reference.year})",
                            style =
                                MaterialTheme
                                    .typography
                                    .titleSmall,
                            fontWeight =
                                FontWeight.Bold
                        )

                        Text(
                            text =
                                reference.title,
                            style =
                                MaterialTheme
                                    .typography
                                    .bodyMedium,
                            modifier =
                                Modifier.padding(
                                    top = 4.dp
                                )
                        )

                        Text(
                            text =
                                reference.source,
                            style =
                                MaterialTheme
                                    .typography
                                    .bodySmall,
                            color =
                                MaterialTheme
                                    .colorScheme
                                    .onSurfaceVariant,
                            modifier =
                                Modifier.padding(
                                    top = 4.dp
                                )
                        )

                        Text(
                            text =
                                reference.identifier,
                            style =
                                MaterialTheme
                                    .typography
                                    .labelSmall,
                            color =
                                MaterialTheme
                                    .colorScheme
                                    .onSurfaceVariant,
                            modifier =
                                Modifier.padding(
                                    top = 3.dp
                                )
                        )
                    }
                }
            }
        }

        item {

            Spacer(
                modifier =
                    Modifier.height(
                        30.dp
                    )
            )

            HorizontalDivider()

            Spacer(
                modifier =
                    Modifier.height(
                        24.dp
                    )
            )

            QuizCallToAction(
                onOpenQuiz =
                    onOpenQuiz
            )

            Spacer(
                modifier =
                    Modifier.height(
                        36.dp
                    )
            )
        }
    }
}

@Composable
private fun MythFactCard(
    item: MythFactItem
) {

    ClayCard(color = PetVisionFeatureColors.InfoCard, 
        modifier =
            Modifier
                .fillMaxWidth()
                .padding(
                    vertical = 6.dp
                )
    ) {

        Column(
            modifier =
                Modifier.padding(
                    16.dp
                )
        ) {

            Text(
                text =
                    "❌ Myth",
                style =
                    MaterialTheme
                        .typography
                        .labelLarge,
                fontWeight =
                    FontWeight.Bold
            )

            Text(
                text =
                    item.myth,
                style =
                    MaterialTheme
                        .typography
                        .bodyMedium,
                modifier =
                    Modifier.padding(
                        top = 4.dp
                    )
            )

            HorizontalDivider(
                modifier =
                    Modifier.padding(
                        vertical = 12.dp
                    )
            )

            Text(
                text =
                    "✅ Fact",
                style =
                    MaterialTheme
                        .typography
                        .labelLarge,
                color =
                    MaterialTheme
                        .colorScheme
                        .primary,
                fontWeight =
                    FontWeight.Bold
            )

            Text(
                text =
                    item.fact,
                style =
                    MaterialTheme
                        .typography
                        .bodyMedium,
                modifier =
                    Modifier.padding(
                        top = 4.dp
                    )
            )
        }
    }
}

@Composable
private fun PracticalTipsCard(
    petName: String,
    tips: List<String>
) {

    ClayCard(
        modifier =
            Modifier.fillMaxWidth(),
        color = MaterialTheme
                        .colorScheme
                        .primaryContainer
    ) {

        Column(
            modifier =
                Modifier.padding(
                    18.dp
                )
        ) {

            Text(
                text =
                    "🐾 What This Means for $petName Owners",
                style =
                    MaterialTheme
                        .typography
                        .titleMedium,
                fontWeight =
                    FontWeight.Bold
            )

            Text(
                text =
                    "Practical ways to apply what you've learned.",
                style =
                    MaterialTheme
                        .typography
                        .bodyMedium,
                color =
                    MaterialTheme
                        .colorScheme
                        .onPrimaryContainer,
                modifier =
                    Modifier.padding(
                        top = 4.dp,
                        bottom = 8.dp
                    )
            )

            tips.forEach { tip ->

                Row(
                    modifier =
                        Modifier
                            .fillMaxWidth()
                            .padding(
                                vertical = 5.dp
                            ),
                    verticalAlignment =
                        Alignment.Top
                ) {

                    Text(
                        text =
                            "•"
                    )

                    Text(
                        text =
                            tip,
                        style =
                            MaterialTheme
                                .typography
                                .bodyMedium,
                        modifier =
                            Modifier.padding(
                                start = 8.dp
                            )
                    )
                }
            }
        }
    }
}

@Composable
private fun QuizCallToAction(
    onOpenQuiz: () -> Unit
) {

    ClayCard(color = PetVisionFeatureColors.InfoCard, 
        modifier =
            Modifier.fillMaxWidth()
    ) {

        Column(
            modifier =
                Modifier.padding(
                    20.dp
                )
        ) {

            Text(
                text =
                    "🎯 Test Your Knowledge",
                style =
                    MaterialTheme
                        .typography
                        .titleLarge,
                fontWeight =
                    FontWeight.Bold
            )

            Text(
                text =
                    "Think you've got it? Continue to the Pet Vision Quiz and check what you remember.",
                style =
                    MaterialTheme
                        .typography
                        .bodyMedium,
                color =
                    MaterialTheme
                        .colorScheme
                        .onSurfaceVariant,
                modifier =
                    Modifier.padding(
                        top = 6.dp,
                        bottom = 16.dp
                    )
            )

            ClayButton(
                onClick =
                    onOpenQuiz,
                modifier =
                    Modifier.fillMaxWidth()
            ) {

                Text(
                    text =
                        "Start Quiz"
                )

                ChevronIcon(
                    modifier =
                        Modifier.padding(
                            start = 8.dp
                        )
                )
            }
        }
    }
}
