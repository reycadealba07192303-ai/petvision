package com.petvision.app.data.model

data class LearningReference(
    val authors: String,
    val year: Int,
    val title: String,
    val source: String,
    val identifier: String
)

data class LearningSection(
    val title: String,
    val content: String
)

data class LearningTopic(
    val id: String,
    val petType: PetType,
    val emoji: String,
    val title: String,
    val summary: String,
    val introduction: String,
    val sections: List<LearningSection>,
    val keyTakeaways: List<String>,
    val references: List<LearningReference>
)