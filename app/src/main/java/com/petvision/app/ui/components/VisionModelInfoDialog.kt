package com.petvision.app.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.petvision.app.domain.vision.ValidationStatus
import com.petvision.app.domain.vision.VisionModelInfo

@Composable
fun VisionModelInfoDialog(
    modelInfo: VisionModelInfo,
    onDismiss: () -> Unit
) {

    AlertDialog(

        onDismissRequest =
            onDismiss,

        title = {

            Text(
                text =
                    modelInfo.name
            )
        },

        text = {

            Column(
                modifier =
                    Modifier
                        .verticalScroll(
                            rememberScrollState()
                        )
            ) {

                Text(
                    text =
                        modelInfo.description,
                    style =
                        MaterialTheme
                            .typography
                            .bodyMedium
                )

                Spacer(
                    modifier =
                        Modifier.height(
                            16.dp
                        )
                )

                Text(
                    text =
                        "Validation Status",
                    style =
                        MaterialTheme
                            .typography
                            .titleSmall,
                    fontWeight =
                        FontWeight.Bold
                )

                Text(
                    text =
                        validationLabel(
                            modelInfo
                                .validationStatus
                        ),
                    style =
                        MaterialTheme
                            .typography
                            .bodyMedium,
                    color =
                        MaterialTheme
                            .colorScheme
                            .primary
                )

                Spacer(
                    modifier =
                        Modifier.height(
                            18.dp
                        )
                )

                Text(
                    text =
                        "Scientific Basis",
                    style =
                        MaterialTheme
                            .typography
                            .titleSmall,
                    fontWeight =
                        FontWeight.Bold
                )

                modelInfo
                    .scientificBasis
                    .forEach {

                        Text(
                            text =
                                "• $it",
                            style =
                                MaterialTheme
                                    .typography
                                    .bodySmall
                        )

                        Spacer(
                            modifier =
                                Modifier.height(
                                    6.dp
                                )
                        )
                    }

                Spacer(
                    modifier =
                        Modifier.height(
                            12.dp
                        )
                )

                Text(
                    text =
                        "Current Limitations",
                    style =
                        MaterialTheme
                            .typography
                            .titleSmall,
                    fontWeight =
                        FontWeight.Bold
                )

                modelInfo
                    .limitations
                    .forEach {

                        Text(
                            text =
                                "• $it",
                            style =
                                MaterialTheme
                                    .typography
                                    .bodySmall
                        )

                        Spacer(
                            modifier =
                                Modifier.height(
                                    6.dp
                                )
                        )
                    }

                Spacer(
                    modifier =
                        Modifier.height(
                            12.dp
                        )
                )

                Text(
                    text =
                        "References",
                    style =
                        MaterialTheme
                            .typography
                            .titleSmall,
                    fontWeight =
                        FontWeight.Bold
                )

                modelInfo
                    .references
                    .forEach { reference ->

                        Spacer(
                            modifier =
                                Modifier.height(
                                    8.dp
                                )
                        )

                        Text(
                            text =
                                "${reference.authors} (${reference.year})",
                            style =
                                MaterialTheme
                                    .typography
                                    .bodySmall,
                            fontWeight =
                                FontWeight.SemiBold
                        )

                        Text(
                            text =
                                reference.title,
                            style =
                                MaterialTheme
                                    .typography
                                    .bodySmall
                        )

                        Text(
                            text =
                                "${reference.source} • ${reference.identifier}",
                            style =
                                MaterialTheme
                                    .typography
                                    .labelSmall,
                            color =
                                MaterialTheme
                                    .colorScheme
                                    .onSurfaceVariant
                        )
                    }
            }
        },

        confirmButton = {

            TextButton(
                onClick =
                    onDismiss
            ) {

                Text(
                    text =
                        "Close"
                )
            }
        }
    )
}

private fun validationLabel(
    status: ValidationStatus
): String {

    return when (
        status
    ) {

        ValidationStatus
            .RESEARCH_SUPPORTED_CONCEPT ->

            "Research-Supported Concept"

        ValidationStatus
            .EXPERIMENTAL_APPROXIMATION ->

            "Experimental Approximation"

        ValidationStatus
            .EXPERT_VALIDATED ->

            "Expert Validated"
    }
}