package com.petvision.app.data.repository

import com.petvision.app.data.model.PetType
import com.petvision.app.data.model.QuizQuestion

object QuizRepository {

    // Questions and answer keys transcribed from the students' QUIZ-A and QUIZ-B files.
    // PetType is retained for model compatibility; Daily Quiz mixes both sets.
    private val questions = listOf(
        QuizQuestion(
            id = "quiz_a_q1",
            petType = PetType.DOG,
            question = "What is a common misconception about cats' vision?",
            options = listOf(
                "Cats can see clearly in complete darkness.",
                "Cats can only see in black and white.",
                "Cats can see more colors than humans.",
                "Cats have the same color vision as humans."
            ),
            correctAnswerIndex = 1,
            explanation = "Cats can only see in black and white."
        ),

        QuizQuestion(
            id = "quiz_a_q2",
            petType = PetType.DOG,
            question = "Why is contrast important for dogs when identifying toys and objects?",
            options = listOf(
                "It helps dogs recognize every color.",
                "It makes objects stand out from their background.",
                "It allows dogs to see clearly in complete darkness.",
                "It helps dogs see the same way humans do."
            ),
            correctAnswerIndex = 1,
            explanation = "It makes objects stand out from their background."
        ),

        QuizQuestion(
            id = "quiz_a_q3",
            petType = PetType.DOG,
            question = "Why are cats highly responsive to moving objects?",
            options = listOf(
                "They can see all colors clearly.",
                "They are sensitive to movement, helping them detect potential prey.",
                "They can see perfectly in complete darkness.",
                "They rely only on their sense of smell to locate objects."
            ),
            correctAnswerIndex = 1,
            explanation = "They are sensitive to movement, helping them detect potential prey."
        ),

        QuizQuestion(
            id = "quiz_a_q4",
            petType = PetType.DOG,
            question = "Which colors can dogs distinguish more easily?",
            options = listOf(
                "Red and green",
                "Red and orange",
                "Blue and yellow",
                "Green and orange"
            ),
            correctAnswerIndex = 2,
            explanation = "Blue and yellow"
        ),

        QuizQuestion(
            id = "quiz_a_q5",
            petType = PetType.DOG,
            question = "Which abilities help cats understand and respond to their environment?",
            options = listOf(
                "Vision, hearing, and sense of smell",
                "Color vision alone",
                "Hearing and taste only",
                "Vision alone"
            ),
            correctAnswerIndex = 0,
            explanation = "Vision, hearing, and sense of smell"
        ),

        QuizQuestion(
            id = "quiz_b_q1",
            petType = PetType.CAT,
            question = "How should the environment accommodate their visual needs?",
            options = listOf(
                "Use extremely bright colors and lighting",
                "Provide comfortable lighting and clear, safe surroundings",
                "Keep the environment completely dark",
                "Use constantly changing lights and colors"
            ),
            correctAnswerIndex = 1,
            explanation = "Provide comfortable lighting and clear, safe surroundings"
        ),

        QuizQuestion(
            id = "quiz_b_q2",
            petType = PetType.CAT,
            question = "What type of lighting is most appropriate for pets?",
            options = listOf(
                "Extremely bright lighting",
                "Complete darkness",
                "Soft to moderate lighting",
                "Flashing and changing lights"
            ),
            correctAnswerIndex = 2,
            explanation = "Soft to moderate lighting"
        ),

        QuizQuestion(
            id = "quiz_b_q3",
            petType = PetType.CAT,
            question = "Which type of environment do cats and dogs generally prefer?",
            options = listOf(
                "Extremely bright environments",
                "Completely dark environments",
                "Comfortable environments with suitable lighting",
                "Environments with constantly changing colors"
            ),
            correctAnswerIndex = 2,
            explanation = "Comfortable environments with suitable lighting"
        ),

        QuizQuestion(
            id = "quiz_b_q4",
            petType = PetType.CAT,
            question = "Which is more near-sighted:",
            options = listOf(
                "Cats",
                "Dogs",
                "Both have the same vision",
                "Neither"
            ),
            correctAnswerIndex = 0,
            explanation = "Cats"
        ),

        QuizQuestion(
            id = "quiz_b_q5",
            petType = PetType.CAT,
            question = "Why may a highly colorful environment appear less noticeable to cats and dogs?",
            options = listOf(
                "Pets cannot see any colors",
                "Pets perceive colors differently from humans",
                "Pets only see objects in black and white",
                "Pets prefer environments without any colors"
            ),
            correctAnswerIndex = 1,
            explanation = "Pets perceive colors differently from humans"
        )
    )

    fun getRandomDailyQuiz(questionsPerPet: Int = 5): List<QuizQuestion> {
        return questions.shuffled().take(
            (questionsPerPet * 2).coerceAtMost(questions.size)
        )
    }
}
