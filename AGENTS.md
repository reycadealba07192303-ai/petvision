# AGENTS.md — PetVision

## Project context

PetVision is a single-module Android application (`:app`) written in Kotlin with Jetpack Compose and Material 3. See `PROJECT_CONTEXT.md` for a source-based project overview, package map, screen/navigation flow, camera pipeline, data management, and known limitations.

## Working rules

- Keep changes focused on the requested task and preserve unrelated working-tree changes.
- Do not stage, commit, or push unless explicitly requested.
- Recommend additional dependencies when technically justified, but obtain the user's approval before adding them.
- Do not edit machine-specific `local.properties` or expose its contents.
- Never expose credentials, API keys, or sensitive user information. Avoid logging sensitive information.
- Do not retain or upload camera frames or captured images unless explicitly authorized. Do not introduce analytics, telemetry, or external image uploads without approval.
- Before changing files, inspect the relevant implementation and follow existing project conventions. Do not assume architecture or behavior that is not present in source.
- Use Kotlin, Compose, and the existing package organization for app changes unless the task calls for a different approach.
- Keep navigation routes in `ui/navigation/PetVisionRoute.kt`; when changing destinations, review the main NavHost, feature graph registrations, bottom-navigation selection, and bottom-bar visibility behavior together.
- Prefer the existing screen callback style for navigation events. There are currently no ViewModels or dependency-injection framework in the app; do not describe them as existing infrastructure.
- Keep bundled learning and quiz content in the existing data models/repositories unless a task explicitly introduces another source.
- Use `AppPreferences` for the existing persisted settings: large text, dark mode, and onboarding completion. Most other screen state is currently transient Compose state.

## Camera and vision implementation

- Camera integration is in `camera/`; model transforms and model descriptions are in `domain/vision/`.
- Preserve CameraX lifecycle safety and resource cleanup, and ensure every `ImageProxy` is closed, including error and skip paths.
- The current 100 ms frame throttle and `STRATEGY_KEEP_ONLY_LATEST` are existing design choices, not permanent restrictions. Improvements are allowed when technically justified, provided CameraX lifecycle safety and performance are preserved.
- Runtime camera permission is requested in the camera screen. Camera simulation currently supports DOG and CAT; RABBIT and HAMSTER do not have a `VisionSimulator`.
- Describe dog/cat RGB output as an experimental educational approximation. Do not present it as an exact, validated, or subjective reconstruction of animal vision; model metadata documents scientific limitations.
- Do not retain or upload camera frames or captured images unless explicitly authorized. Do not add analytics, telemetry, or external image uploads without approval.

## Content and claims

- Treat repository content and vision-model references as source-defined data. Do not invent API, database, synchronization, or validation behavior.
- Preserve the app's scientific qualifications and pet-care disclaimers when editing related content.
- Quiz questions are stored together and the daily selection mixes the set; do not assume it guarantees a balanced number of questions per pet.

## Build and verification

- Build configuration uses Kotlin DSL and the version catalog at `gradle/libs.versions.toml`.
- Match verification to the change and report checks that could not be performed:
  - UI changes: compile and inspect the affected screens.
  - Business-logic changes: run relevant unit tests.
  - Camera changes: compile and perform camera-related validation where possible.
  - Major changes: run broader build and test checks.
- Report what was actually checked. Do not claim tests, builds, or screen inspection passed unless they were performed.
- The repository tracks release artifacts under `app/release/`. Preserve these artifacts during normal development. Modify them only when the user explicitly requests release preparation or release builds that update these artifacts.
- Keep changes to generated artifacts out of unrelated source or documentation tasks.

## Git safety

- Preserve existing Git changes. Do not stage, commit, or push unless explicitly requested.
