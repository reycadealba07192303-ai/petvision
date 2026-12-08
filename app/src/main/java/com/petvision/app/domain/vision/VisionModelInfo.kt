package com.petvision.app.domain.vision

enum class ValidationStatus {

    RESEARCH_SUPPORTED_CONCEPT,

    EXPERIMENTAL_APPROXIMATION,

    EXPERT_VALIDATED
}

data class VisionModelInfo(

    val name: String,

    val description: String,

    val validationStatus: ValidationStatus,

    val scientificBasis: List<String>,

    val limitations: List<String>,

    val references: List<VisionReference>
)