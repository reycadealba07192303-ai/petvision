package com.petvision.app.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val LightColorScheme =
    lightColorScheme(

        primary = PaletteNavy,
        onPrimary = PaletteWhite,

        primaryContainer = PaletteSkyLight,
        onPrimaryContainer = PaletteNavy,

        secondary = PaletteYellow,
        onSecondary = PaletteBrown,

        secondaryContainer = PaletteYellow,
        onSecondaryContainer = PaletteBrown,

        tertiary = PaletteOrange,
        onTertiary = PaletteWhite,

        tertiaryContainer = PaletteSky,
        onTertiaryContainer = PaletteInk,

        background = PetBackgroundLight,
        onBackground = PetTextPrimaryLight,

        surface = PetSurfaceLight,
        onSurface = PetTextPrimaryLight,

        surfaceVariant = PetSurfaceVariantLight,
        onSurfaceVariant = PetTextSecondaryLight,

        outline = PaletteGrey,
        outlineVariant = PetOutlineVariantLight,

        error = ColorTokens.Error,
        onError = PetSurfaceLight,

        errorContainer = PetErrorLight,
        onErrorContainer = ColorTokens.ErrorDark
    )

private val DarkColorScheme =
    darkColorScheme(

        primary = PetGreenDarkTheme,
        onPrimary = ColorTokens.DarkGreenText,

        primaryContainer = PetGreenContainerDark,
        onPrimaryContainer = ColorTokens.GreenContainerText,

        secondary = PetYellowDarkTheme,
        onSecondary = ColorTokens.DarkSecondaryText,

        secondaryContainer = ColorTokens.DarkYellowContainer,
        onSecondaryContainer = ColorTokens.DarkYellowText,

        tertiary = PetBlueDarkTheme,
        onTertiary = ColorTokens.DarkBlueText,

        tertiaryContainer = ColorTokens.DarkBlueContainer,
        onTertiaryContainer = ColorTokens.DarkBlueContainerText,

        background = PetBackgroundDark,
        onBackground = PetTextPrimaryDark,

        surface = PetSurfaceDark,
        onSurface = PetTextPrimaryDark,

        surfaceVariant = PetSurfaceVariantDark,
        onSurfaceVariant = PetTextSecondaryDark,

        outline = PetOutlineDark,
        outlineVariant = PetOutlineVariantDark,

        error = ColorTokens.ErrorDarkTheme,
        onError = ColorTokens.ErrorOnDark,

        errorContainer = PetErrorDark,
        onErrorContainer = ColorTokens.ErrorContainerTextDark
    )

@Composable
fun PetVisionTheme(
    darkTheme: Boolean =
        isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {

    val colorScheme =
        if (darkTheme) {
            DarkColorScheme
        } else {
            LightColorScheme
        }

    val view =
        LocalView.current

    if (!view.isInEditMode) {

        SideEffect {

            val window =
                (view.context as Activity).window

            /*
             * Status bar belongs visually to the screen background.
             */
            window.statusBarColor =
                colorScheme.background.toArgb()

            /*
             * IMPORTANT:
             *
             * The Android system-navigation region should visually
             * continue our Compose bottom navigation bar.
             *
             * Using surface here removes the apparent gap at the
             * bottom on emulators and physical devices that reserve
             * navigation-bar space.
             */
            window.navigationBarColor =
                colorScheme.surface.toArgb()

            val insetsController =
                WindowCompat.getInsetsController(
                    window,
                    view
                )

            insetsController
                .isAppearanceLightStatusBars =
                !darkTheme

            insetsController
                .isAppearanceLightNavigationBars =
                !darkTheme
        }
    }

    MaterialTheme(
        colorScheme =
            colorScheme,
        typography =
            PetVisionTypography,
        shapes =
            PetVisionShapes,
        content =
            content
    )
}

private object ColorTokens {

    val Error =
        androidx.compose.ui.graphics.Color(
            0xFFB3261E
        )

    val ErrorDark =
        androidx.compose.ui.graphics.Color(
            0xFF410002
        )

    val DarkGreenText =
        androidx.compose.ui.graphics.Color(
            0xFF06210F
        )

    val GreenContainerText =
        androidx.compose.ui.graphics.Color(
            0xFFB6F2C8
        )

    val DarkSecondaryText =
        androidx.compose.ui.graphics.Color(
            0xFF2B2100
        )

    val DarkYellowContainer =
        androidx.compose.ui.graphics.Color(
            0xFF514400
        )

    val DarkYellowText =
        androidx.compose.ui.graphics.Color(
            0xFFFFE58A
        )

    val DarkBlueText =
        androidx.compose.ui.graphics.Color(
            0xFF003258
        )

    val DarkBlueContainer =
        androidx.compose.ui.graphics.Color(
            0xFF174C73
        )

    val DarkBlueContainerText =
        androidx.compose.ui.graphics.Color(
            0xFFCFE8FF
        )

    val ErrorDarkTheme =
        androidx.compose.ui.graphics.Color(
            0xFFFFB4AB
        )

    val ErrorOnDark =
        androidx.compose.ui.graphics.Color(
            0xFF690005
        )

    val ErrorContainerTextDark =
        androidx.compose.ui.graphics.Color(
            0xFFFFDAD6
        )
}