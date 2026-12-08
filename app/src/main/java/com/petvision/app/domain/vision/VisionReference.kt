package com.petvision.app.domain.vision

data class VisionReference(
    val authors: String,
    val year: Int,
    val title: String,
    val source: String,
    val identifier: String
)