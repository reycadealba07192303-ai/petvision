package com.petvision.app.data.model

data class QuizQuestion(
    val id: String,
    val petType: PetType,
    val question: String,
    val options: List<String>,
    val correctAnswerIndex: Int,
    val explanation: String
)