package com.petvision.app.ui.navigation

import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavType
import androidx.navigation.navArgument
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import com.petvision.app.data.model.PetType
import com.petvision.app.data.repository.LearnContentRepository
import com.petvision.app.ui.screens.learn.LearnAndPetCareScreen
import com.petvision.app.ui.screens.learn.LearnDetailScreen
import com.petvision.app.ui.screens.learn.ColorsContrastMenuScreen
import com.petvision.app.ui.screens.learn.ColorsContrastLessonScreen
import com.petvision.app.ui.screens.learn.ColorsContrastComparisonScreen
import com.petvision.app.ui.screens.learn.LearnOverviewScreen
import com.petvision.app.ui.screens.learn.EyeCareMenuScreen
import com.petvision.app.ui.screens.learn.CommonEyeProblemsScreen
import com.petvision.app.ui.screens.learn.EyeConditionDetailScreen
import com.petvision.app.ui.screens.learn.EyeConditionTipsScreen
import com.petvision.app.ui.screens.learn.WhenToVisitVetScreen

/** Destinations extracted without changing their route or callback behavior. */
internal fun NavGraphBuilder.learnDestinations(navController: NavHostController) {
        composable(
            PetVisionRoute
                .LearnAndPetCare
                .route
        ) {

            LearnAndPetCareScreen(
                onBack = {
                    navController.popBackStack()
                },
                onOpenHowPetsSee = { pet ->
                    navController.navigate(
                        PetVisionRoute.LearnOverview.createRoute(pet.name)
                    )
                },
                onOpenColorsContrast = { pet ->
                    navController.navigate(PetVisionRoute.ColorsContrastMenu.createRoute(pet.name))
                },
                onOpenEyeCare = { pet ->
                    navController.navigate(PetVisionRoute.EyeCareMenu.createRoute(pet.name))
                },
                onOpenHealth = { pet ->
                    navController.navigate(PetVisionRoute.Health.createRoute(pet.name))
                }
            )
        }

        composable(PetVisionRoute.ColorsContrastMenu.route) { entry ->
            val pet = runCatching { PetType.valueOf(entry.arguments?.getString("petType") ?: "DOG") }.getOrDefault(PetType.DOG)
            ColorsContrastMenuScreen(
                petType = pet,
                onBack = { navController.popBackStack() },
                onOpenLesson = { id -> navController.navigate(PetVisionRoute.ColorsContrastLesson.createRoute(pet.name, id)) }
            )
        }

        composable(PetVisionRoute.ColorsContrastLesson.route) { entry ->
            val pet = runCatching { PetType.valueOf(entry.arguments?.getString("petType") ?: "DOG") }.getOrDefault(PetType.DOG)
            val lessonId = entry.arguments?.getString("lessonId") ?: "0"
            ColorsContrastLessonScreen(
                petType = pet,
                lessonId = lessonId,
                onBack = { navController.popBackStack() },
                onLearnMore = { navController.navigate(PetVisionRoute.ColorsContrastComparison.createRoute(pet.name)) }
            )
        }

        composable(PetVisionRoute.ColorsContrastComparison.route) { entry ->
            val pet = runCatching { PetType.valueOf(entry.arguments?.getString("petType") ?: "DOG") }.getOrDefault(PetType.DOG)
            ColorsContrastComparisonScreen(petType = pet, onBack = { navController.popBackStack() })
        }

        composable(PetVisionRoute.LearnOverview.route) { entry ->
            val pet = runCatching {
                PetType.valueOf(entry.arguments?.getString("petType") ?: "DOG")
            }.getOrDefault(PetType.DOG)
            LearnOverviewScreen(
                petType = pet,
                onClose = { navController.popBackStack() },
                onLearnMore = {
                    val topicId = if (pet == PetType.CAT) "cat_color" else "dog_color"
                    navController.navigate(PetVisionRoute.LearnDetail.createRoute(topicId))
                }
            )
        }



        composable(
            PetVisionRoute
                .LearnDetail
                .route
        ) { entry ->

            val topicId =
                entry.arguments
                    ?.getString(
                        "topicId"
                    )

            val topic =
                topicId?.let {

                    LearnContentRepository
                        .getTopic(
                            it
                        )
                }

            if (
                topic != null
            ) {

                LearnDetailScreen(
                    topic =
                        topic,
                    onBack = {

                        navController
                            .popBackStack()
                    },
                    onOpenQuiz = {

                        navController.navigate(
                            PetVisionRoute
                                .Quiz
                                .route
                        )
                    }
                )

            } else {

                navController
                    .popBackStack()
            }
        }

        composable(PetVisionRoute.EyeCareMenu.route, arguments = listOf(petArgument())) { entry ->
            EyeCareMenuScreen(
                initialPet = entry.petArg(),
                onBack = { navController.popBackStack() },
                onOpenProblems = { pet -> navController.navigate(PetVisionRoute.EyeProblems.createRoute(pet.name)) },
                onOpenVet = { navController.navigate(PetVisionRoute.EyeVet.route) }
            )
        }
        composable(PetVisionRoute.EyeProblems.route, arguments = listOf(petArgument())) { entry ->
            CommonEyeProblemsScreen(
                initialPet = entry.petArg(),
                onBack = { navController.popBackStack() },
                onOpenCondition = { id, pet -> navController.navigate(PetVisionRoute.EyeCondition.createRoute(id, pet.name)) }
            )
        }
        composable(PetVisionRoute.EyeVet.route) {
            WhenToVisitVetScreen(onBack = { navController.popBackStack() })
        }
        composable(PetVisionRoute.EyeCondition.route, arguments = listOf(petArgument())) { entry ->
            val id = entry.arguments?.getString("id") ?: "redness"
            EyeConditionDetailScreen(id, entry.petArg(), onBack = { navController.popBackStack() },
                onViewTips = { navController.navigate(PetVisionRoute.EyeTips.createRoute(id)) })
        }
        composable(PetVisionRoute.EyeTips.route) { entry ->
            val id = entry.arguments?.getString("id") ?: "redness"
            EyeConditionTipsScreen(id, onBack = { navController.popBackStack() })
        }
}

/** Optional "pet" route argument used by Eye Care and Health (DOG when absent). */
internal fun petArgument() =
    navArgument("pet") {
        type = NavType.StringType
        defaultValue = PetType.DOG.name
    }

internal fun NavBackStackEntry.petArg(): PetType =
    runCatching { PetType.valueOf(arguments?.getString("pet") ?: PetType.DOG.name) }.getOrDefault(PetType.DOG)
