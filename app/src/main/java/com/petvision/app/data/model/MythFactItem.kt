package com.petvision.app.data.model

data class MythFactItem(
    val myth: String,
    val fact: String
)

data class LearnExtension(
    val topicId: String,
    val mythsAndFacts: List<MythFactItem>,
    val practicalTips: List<String>
)