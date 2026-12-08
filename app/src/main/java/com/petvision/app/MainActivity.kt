package com.petvision.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Density
import com.petvision.app.ui.navigation.PetVisionNavigation
import com.petvision.app.ui.theme.PetVisionTheme
import com.petvision.app.util.AppPreferences

class MainActivity : ComponentActivity() {

    override fun onCreate(
        savedInstanceState: Bundle?
    ) {

        super.onCreate(
            savedInstanceState
        )

        setContent {

            var largeTextEnabled by remember {

                mutableStateOf(
                    AppPreferences
                        .isLargeTextEnabled(
                            this
                        )
                )
            }

            // The app opens in the light appearance until the user turns on
            // Dark Mode in Settings (it no longer follows the phone's dark theme).
            var darkModeEnabled by remember {

                mutableStateOf(
                    AppPreferences
                        .isDarkModeEnabled(
                            context = this,
                            defaultValue = false
                        )
                )
            }

            val showOnboardingOnStart =
                remember {

                    !AppPreferences
                        .hasCompletedOnboarding(
                            this
                        )
                }

            val currentDensity =
                LocalDensity.current

            val preferredFontScale =
                if (largeTextEnabled) {

                    currentDensity
                        .fontScale
                        .coerceAtLeast(
                            1.15f
                        )

                } else {

                    currentDensity.fontScale
                }

            CompositionLocalProvider(
                LocalDensity provides
                        Density(
                            density =
                                currentDensity.density,
                            fontScale =
                                preferredFontScale
                        )
            ) {

                PetVisionTheme(
                    darkTheme =
                        darkModeEnabled
                ) {

                    Surface(
                        modifier =
                            Modifier.fillMaxSize()
                    ) {

                        PetVisionNavigation(
                            largeTextEnabled =
                                largeTextEnabled,
                            onLargeTextChanged = { enabled ->

                                largeTextEnabled =
                                    enabled

                                AppPreferences
                                    .setLargeTextEnabled(
                                        context =
                                            this,
                                        enabled =
                                            enabled
                                    )
                            },
                            darkModeEnabled =
                                darkModeEnabled,
                            onDarkModeChanged = { enabled ->

                                darkModeEnabled =
                                    enabled

                                AppPreferences
                                    .setDarkModeEnabled(
                                        context =
                                            this,
                                        enabled =
                                            enabled
                                    )
                            },
                            showOnboardingOnStart =
                                showOnboardingOnStart,
                            onOnboardingCompleted = {

                                AppPreferences
                                    .setOnboardingCompleted(
                                        this
                                    )
                            }
                        )
                    }
                }
            }
        }
    }
}