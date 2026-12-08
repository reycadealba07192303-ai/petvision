package com.petvision.app.ui.navigation

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.core.tween
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import com.petvision.app.ui.screens.health.HealthScreen
import com.petvision.app.ui.screens.health.DailyHydrationScreen
import com.petvision.app.ui.screens.health.ProperNutritionScreen
import com.petvision.app.ui.screens.health.DailyExerciseScreen

/** Destinations extracted without changing their route or callback behavior. */
internal fun NavGraphBuilder.healthDestinations(navController: NavHostController) {
        composable(PetVisionRoute.Health.route, arguments = listOf(petArgument())) { entry ->
            HealthScreen(
                initialPet = entry.petArg(),
                onBack = { navController.popBackStack() },
                onOpenHydration = { pet -> navController.navigate(PetVisionRoute.DailyHydration.createRoute(pet.name)) },
                onOpenNutrition = { pet -> navController.navigate(PetVisionRoute.ProperNutrition.createRoute(pet.name)) },
                onOpenExercise = { pet -> navController.navigate(PetVisionRoute.DailyExercise.createRoute(pet.name)) }
            )
        }

        composable(
            PetVisionRoute.DailyHydration.route,
            arguments = listOf(petArgument()),
            enterTransition = { healthDetailEnter() },
            popExitTransition = { healthDetailPopExit() }
        ) { entry ->
            DailyHydrationScreen(petType = entry.petArg(), onBack = { navController.popBackStack() })
        }
        composable(
            PetVisionRoute.ProperNutrition.route,
            arguments = listOf(petArgument()),
            enterTransition = { healthDetailEnter() },
            popExitTransition = { healthDetailPopExit() }
        ) { entry ->
            ProperNutritionScreen(petType = entry.petArg(), onBack = { navController.popBackStack() })
        }
        composable(
            PetVisionRoute.DailyExercise.route,
            arguments = listOf(petArgument()),
            enterTransition = { healthDetailEnter() },
            popExitTransition = { healthDetailPopExit() }
        ) { entry ->
            DailyExerciseScreen(petType = entry.petArg(), onBack = { navController.popBackStack() })
        }
}

/*
 * Health detail pages slide in fully opaque instead of the default cross-fade, so the
 * blue Health menu never shows through them mid-transition (most visible on the yellow
 * Proper Nutrition page).
 */
private fun AnimatedContentTransitionScope<NavBackStackEntry>.healthDetailEnter(): EnterTransition =
    slideIntoContainer(AnimatedContentTransitionScope.SlideDirection.Left, animationSpec = tween(350))

private fun AnimatedContentTransitionScope<NavBackStackEntry>.healthDetailPopExit(): ExitTransition =
    slideOutOfContainer(AnimatedContentTransitionScope.SlideDirection.Right, animationSpec = tween(350))
