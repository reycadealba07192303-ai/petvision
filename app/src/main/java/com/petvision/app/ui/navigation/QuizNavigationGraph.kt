package com.petvision.app.ui.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.navigation.compose.composable
import com.petvision.app.ui.components.ClayStyle
import com.petvision.app.ui.components.LocalClayStyle
import com.petvision.app.ui.screens.quiz.QuizAndActivitiesScreen
import com.petvision.app.ui.screens.quiz.FunActivitiesScreen
import com.petvision.app.ui.screens.quiz.QuizScreen

/** Destinations extracted without changing their route or callback behavior. */
internal fun NavGraphBuilder.quizDestinations(navController: NavHostController) {
        composable(
            PetVisionRoute
                .QuizAndActivities
                .route
        ) {

            SubtleClay {
            QuizAndActivitiesScreen(
                onOpenDailyQuiz = {
                    navController.navigate(
                        PetVisionRoute.Quiz.route
                    )
                },
                onOpenFunActivities = {
                    navController.navigate(PetVisionRoute.FunActivities.route)
                }
            )
            }
        }

        composable(PetVisionRoute.FunActivities.route) {
            SubtleClay { FunActivitiesScreen(onBack = { navController.popBackStack() }) }
        }

        composable(
            PetVisionRoute
                .Quiz
                .route
        ) {

            SubtleClay { QuizScreen(onBack = { navController.popBackStack() }) }
        }
}

/** Quiz & Activities screens keep the clay look but flatter (client found it too 3D). */
@Composable
private fun SubtleClay(content: @Composable () -> Unit) {
    CompositionLocalProvider(LocalClayStyle provides ClayStyle.Subtle, content = content)
}
