package com.petvision.app.ui.navigation

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.petvision.app.data.model.PetType
import com.petvision.app.ui.components.BottomNavigationBar
import com.petvision.app.ui.components.FloatingNavBarClearance
import com.petvision.app.ui.components.LocalFloatingNavClearance
import com.petvision.app.ui.screens.camera.CameraScreen
import com.petvision.app.ui.screens.camera.PetSelectionScreen
import com.petvision.app.ui.screens.home.HomeScreen
import com.petvision.app.ui.screens.onboarding.GetStartedScreen

@Composable
fun PetVisionNavigation(
    largeTextEnabled: Boolean,
    onLargeTextChanged: (Boolean) -> Unit,
    darkModeEnabled: Boolean,
    onDarkModeChanged: (Boolean) -> Unit,
    showOnboardingOnStart: Boolean,
    onOnboardingCompleted: () -> Unit
) {

    val navController =
        rememberNavController()

    val backStackEntry by
    navController
        .currentBackStackEntryAsState()

    val currentRoute =
        backStackEntry
            ?.destination
            ?.route

    val showBottomNavigation =
        currentRoute !=
                PetVisionRoute.GetStarted.route &&
                currentRoute !=
                PetVisionRoute.Camera.route &&
                currentRoute !=
                PetVisionRoute.LearnDetail.route &&
                currentRoute != PetVisionRoute.LearnOverview.route &&
                currentRoute != PetVisionRoute.ColorsContrastLesson.route &&
                currentRoute != PetVisionRoute.ColorsContrastComparison.route &&
                // Quiz and Fun Activities are full-screen flows with their own back/close buttons.
                currentRoute != PetVisionRoute.Quiz.route &&
                currentRoute != PetVisionRoute.FunActivities.route &&
                // Health detail pages are full-screen photo stories.
                currentRoute != PetVisionRoute.DailyHydration.route &&
                currentRoute != PetVisionRoute.ProperNutrition.route &&
                currentRoute != PetVisionRoute.DailyExercise.route &&
                // Eye condition pages are full-screen photo + card screens.
                currentRoute != PetVisionRoute.EyeCondition.route

    val navigationBarBottom =
        WindowInsets.navigationBars
            .asPaddingValues()
            .calculateBottomPadding()

    // The floating nav bar is drawn over the content, so screens that show it extend
    // behind it (and behind the system nav bar) and add FloatingNavSpacer() at the end.
    val floatingNavClearance =
        if (showBottomNavigation) {
            FloatingNavBarClearance + navigationBarBottom
        } else {
            0.dp
        }

    Scaffold { paddingValues ->

    Box {

    CompositionLocalProvider(
        LocalFloatingNavClearance provides floatingNavClearance
    ) {

        NavHost(
            navController =
                navController,
            startDestination =
                if (showOnboardingOnStart) {
                    PetVisionRoute
                        .GetStarted
                        .route

                } else {
                    PetVisionRoute
                        .Home
                        .route
                },
            modifier =
                Modifier.padding(
                    top = paddingValues.calculateTopPadding(),
                    bottom =
                        if (showBottomNavigation) {
                            0.dp
                        } else {
                            paddingValues.calculateBottomPadding()
                        }
                )
        ) {
            composable(
                PetVisionRoute
                    .GetStarted
                    .route
            ) {
                GetStartedScreen(
                    onGetStarted = {

                        onOnboardingCompleted()

                        navController.navigate(
                            PetVisionRoute
                                .Home
                                .route
                        ) {

                            popUpTo(
                                PetVisionRoute
                                    .GetStarted
                                    .route
                            ) {

                                inclusive = true
                            }

                            launchSingleTop =
                                true
                        }
                    }
                )
            }

            composable(
                PetVisionRoute
                    .Home
                    .route
            ) {

                HomeScreen(
                    onOpenCamera = {

                        navController.navigate(
                            PetVisionRoute
                                .PetSelection
                                .route
                        )
                    },
                    onOpenEyeCare = {

                        navController.navigate(
                            PetVisionRoute
                                .EyeCareMenu
                                .createRoute()
                        )
                    },
                    onOpenQuiz = {

                        navController.navigate(
                            PetVisionRoute
                                .QuizAndActivities
                                .route
                        )
                    },
                    onOpenLearn = {

                        navController.navigate(
                            PetVisionRoute
                                .LearnAndPetCare
                                .route
                        )
                    }
                )
            }

            composable(
                PetVisionRoute
                    .PetSelection
                    .route
            ) {

                PetSelectionScreen(
                    onBack = {

                        navController
                            .popBackStack()
                    },
                    onPetSelected = { petType ->

                        navController.navigate(
                            PetVisionRoute
                                .Camera
                                .createRoute(
                                    petType.name
                                )
                        )
                    }
                )
            }

            composable(
                PetVisionRoute
                    .Camera
                    .route
            ) { entry ->

                val petTypeString =
                    entry.arguments
                        ?.getString(
                            "petType"
                        )
                        ?: PetType.DOG.name

                val petType =
                    try {

                        PetType.valueOf(
                            petTypeString
                        )

                    } catch (
                        exception: Exception
                    ) {

                        PetType.DOG
                    }

                CameraScreen(
                    petType =
                        petType,
                    onBack = {

                        navController
                            .popBackStack()
                    },
                    onOpenVisionInfo = {
                        navController.navigate(
                            PetVisionRoute.LearnOverview.createRoute(petType.name)
                        )
                    }
                )
            }

            learnDestinations(navController)
            healthDestinations(navController)
            quizDestinations(navController)
            settingsDestinations(
                navController = navController,
                largeTextEnabled = largeTextEnabled,
                onLargeTextChanged = onLargeTextChanged,
                darkModeEnabled = darkModeEnabled,
                onDarkModeChanged = onDarkModeChanged
            )
        }
    }

        AnimatedVisibility(
            visible = showBottomNavigation,
            enter = slideInVertically { it } + fadeIn(),
            exit = slideOutVertically { it } + fadeOut(),
            modifier =
                Modifier
                    .align(Alignment.BottomCenter)
                    .navigationBarsPadding()
        ) {

            BottomNavigationBar(
                currentRoute =
                    currentRoute,
                onNavigate = { route ->

                    if (route == PetVisionRoute.Home.route) {

                        // Home is the root of the back stack. Navigating to it with
                        // restoreState would restore the tab stack that was saved under
                        // Home's id (e.g. Camera), so the Home tab seemed to do nothing.
                        // Just pop back to it instead.
                        val poppedToHome =
                            navController.popBackStack(
                                PetVisionRoute.Home.route,
                                inclusive = false,
                                saveState = true
                            )

                        if (!poppedToHome) {
                            navController.navigate(PetVisionRoute.Home.route) {
                                launchSingleTop = true
                            }
                        }

                    } else {

                        navController.navigate(
                            route
                        ) {

                            popUpTo(
                                PetVisionRoute
                                    .Home
                                    .route
                            ) {

                                saveState =
                                    true
                            }

                            launchSingleTop =
                                true

                            restoreState =
                                true
                        }
                    }
                }
            )
        }
    }
    }
}
