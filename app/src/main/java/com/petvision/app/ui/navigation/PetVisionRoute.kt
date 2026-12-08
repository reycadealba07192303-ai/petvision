package com.petvision.app.ui.navigation

sealed class PetVisionRoute(
    val route: String
) {

    data object GetStarted :
        PetVisionRoute(
            "get_started"
        )

    data object Home :
        PetVisionRoute(
            "home"
        )

    data object PetSelection :
        PetVisionRoute(
            "pet_selection"
        )

    data object Camera :
        PetVisionRoute(
            "camera/{petType}"
        ) {

        fun createRoute(
            petType: String
        ): String {

            return "camera/$petType"
        }
    }

    data object LearnAndPetCare :
        PetVisionRoute(
            "learn_and_pet_care"
        )

    data object LearnOverview : PetVisionRoute("learn_overview/{petType}") {
        fun createRoute(petType: String) = "learn_overview/$petType"
    }

    data object ColorsContrastMenu : PetVisionRoute("colors_contrast/{petType}") {
        fun createRoute(petType: String) = "colors_contrast/$petType"
    }

    data object ColorsContrastLesson : PetVisionRoute("colors_lesson/{petType}/{lessonId}") {
        fun createRoute(petType: String, lessonId: String) = "colors_lesson/$petType/$lessonId"
    }

    data object ColorsContrastComparison : PetVisionRoute("colors_comparison/{petType}") {
        fun createRoute(petType: String) = "colors_comparison/$petType"
    }



    data object LearnDetail :
        PetVisionRoute(
            "learn_detail/{topicId}"
        ) {

        fun createRoute(
            topicId: String
        ): String {

            return "learn_detail/$topicId"
        }
    }

    // Eye Care and Health carry the selected pet (optional "pet" argument, DOG by default)
    // so dog and cat content stay separate.
    data object EyeCareMenu : PetVisionRoute("eye_care?pet={pet}") {
        fun createRoute(pet: String = "DOG") = "eye_care?pet=$pet"
    }
    data object EyeProblems : PetVisionRoute("eye_problems?pet={pet}") {
        fun createRoute(pet: String) = "eye_problems?pet=$pet"
    }
    data object EyeVet : PetVisionRoute("eye_vet")
    data object EyeCondition : PetVisionRoute("eye_condition/{id}?pet={pet}") {
        fun createRoute(id: String, pet: String) = "eye_condition/$id?pet=$pet"
    }
    data object EyeTips : PetVisionRoute("eye_tips/{id}") {
        fun createRoute(id: String) = "eye_tips/$id"
    }


    data object Health : PetVisionRoute("health?pet={pet}") {
        fun createRoute(pet: String = "DOG") = "health?pet=$pet"
    }
    data object DailyHydration : PetVisionRoute("health_hydration?pet={pet}") {
        fun createRoute(pet: String) = "health_hydration?pet=$pet"
    }
    data object ProperNutrition : PetVisionRoute("health_nutrition?pet={pet}") {
        fun createRoute(pet: String) = "health_nutrition?pet=$pet"
    }
    data object DailyExercise : PetVisionRoute("health_exercise?pet={pet}") {
        fun createRoute(pet: String) = "health_exercise?pet=$pet"
    }

    data object FunActivities : PetVisionRoute("fun_activities")

    data object QuizAndActivities :
        PetVisionRoute(
            "quiz_and_activities"
        )

    data object Quiz :
        PetVisionRoute(
            "quiz"
        )

    data object More :
        PetVisionRoute(
            "more"
        )

}

