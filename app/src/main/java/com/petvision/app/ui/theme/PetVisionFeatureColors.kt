package com.petvision.app.ui.theme

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.material3.MaterialTheme

object PetVisionFeatureColors {

    val CameraContainer: Color
        @Composable
        get() =
            if (
                MaterialTheme
                    .colorScheme
                    .background ==
                PetBackgroundDark
            ) {
                PetGreenContainerDark
            } else {
                PetGreenLight
            }

    val LearnContainer: Color
        @Composable
        get() =
            if (
                MaterialTheme
                    .colorScheme
                    .background ==
                PetBackgroundDark
            ) {
                Color(
                    0xFF514400
                )
            } else {
                PetYellow
            }

    val CareContainer: Color
        @Composable
        get() =
            if (
                MaterialTheme
                    .colorScheme
                    .background ==
                PetBackgroundDark
            ) {
                Color(
                    0xFF5D3038
                )
            } else {
                PetCoral
            }

    val QuizContainer: Color
        @Composable
        get() =
            if (
                MaterialTheme
                    .colorScheme
                    .background ==
                PetBackgroundDark
            ) {
                Color(
                    0xFF3C3566
                )
            } else {
                PetPurple
            }

    val InfoContainer: Color
        @Composable
        get() =
            if (
                MaterialTheme
                    .colorScheme
                    .background ==
                PetBackgroundDark
            ) {
                Color(
                    0xFF174C73
                )
            } else {
                PetBlue
            }

    /** Info / content cards (Learn and Quiz & Activities): palette light blue #D2E8FF. */
    val InfoCard: Color
        @Composable
        get() =
            if (
                MaterialTheme
                    .colorScheme
                    .background ==
                PetBackgroundDark
            ) {
                MaterialTheme.colorScheme.surface
            } else {
                PaletteSkyLight
            }
}
