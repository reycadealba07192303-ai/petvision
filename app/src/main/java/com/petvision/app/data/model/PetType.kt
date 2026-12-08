package com.petvision.app.data.model

enum class PetType(
    val displayName: String,
    val emoji: String
) {

    DOG(
        displayName = "Dog",
        emoji = "🐶"
    ),

    CAT(
        displayName = "Cat",
        emoji = "🐱"
    ),

    RABBIT(
        displayName = "Rabbit",
        emoji = "🐰"
    ),

    HAMSTER(
        displayName = "Hamster",
        emoji = "🐹"
    )
}