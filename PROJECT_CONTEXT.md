# PetVision Project Context

## 1. Project overview and purpose

PetVision is an Android educational application about differences between human, canine, and feline vision. Its features include camera-based dog/cat color-vision approximations, educational material about vision and pet care, quizzes and activities, and information describing the scientific basis and limits of its vision models. The source describes the RGB transformations as experimental educational approximations, not exact representations of an animal's subjective vision.

The Gradle project is named `Pet Vision` and currently contains one Android application module, `:app`, with application ID and namespace `com.petvision.app`.

## 2. Technology stack and dependencies

- **Language:** Kotlin.
- **UI:** Jetpack Compose, Compose BOM, and Material 3.
- **Activity integration:** AndroidX Activity Compose.
- **Navigation:** Navigation Compose.
- **Camera:** CameraX core, camera2, lifecycle, and view artifacts.
- **Build:** Android application Gradle plugin and Kotlin Compose compiler plugin, configured for Java 17.
- **Android configuration:** `compileSdk` 37, `targetSdk` 37, `minSdk` 24.

The app module declares the dependencies above in `app/build.gradle.kts`, with versions managed in `gradle/libs.versions.toml`. The inspected project does not declare a networking client, database library, dependency-injection framework, or ViewModel library as a direct dependency. Android platform `SharedPreferences` is used for a small amount of local state. No additional dependencies are introduced by this document.

## 3. Application architecture

The app uses a Compose-first, single-module structure organized mostly by feature and responsibility:

1. `MainActivity` reads persisted appearance and onboarding settings, installs `PetVisionTheme`, applies the larger-text font scale when enabled, and composes `PetVisionNavigation`.
2. `PetVisionNavigation` owns a Navigation Compose controller and registers the top-level destinations. Learning, health, quiz, and settings destinations are delegated to graph-registration functions in separate files.
3. Screens are composable functions. They generally receive event callbacks for navigation and settings updates. UI state is commonly held with Compose `remember` state.
4. Screens access local content repositories directly. There are no ViewModels or use-case/interactor layer in the inspected source.
5. Camera UI delegates camera lifecycle and frame analysis to `CameraPreview` and `PetVisionAnalyzer`; model-specific bitmap conversion is provided by implementations of `VisionSimulator`.

This is a pragmatic UI/feature organization rather than a strict Clean Architecture implementation. The `data` and `domain` packages provide some separation, but there is no DI or formal interface between screen composables and content repositories.

## 4. Package and folder structure

Main source is under `app/src/main/java/com/petvision/app/`:

- `MainActivity.kt` — Android activity and Compose application setup.
- `camera/` — CameraX preview binding, image analysis, and analyzer implementation.
- `data/model/` — Models including `PetType`, learning content, quiz questions, and myth/fact items.
- `data/repository/` — In-memory learning and quiz content providers.
- `domain/vision/` — `VisionSimulator`, dog/cat simulator implementations, model metadata, validation status, and references.
- `ui/components/` — Reusable Compose UI such as bottom navigation, back labels, comparison cards, and model information dialog.
- `ui/navigation/` — Route definitions, main NavHost, and destination registration for learning, health, quiz, and settings.
- `ui/screens/` — Screens grouped into `camera`, `health`, `home`, `learn`, `more`, `onboarding`, and `quiz` features.
- `ui/theme/` — Compose theme, colors, typography, shapes, and feature colors.
- `util/` — `AppPreferences`, the SharedPreferences wrapper.

Android resources are under `app/src/main/res/`; they include launcher assets, theme/string resources, and feature illustrations under `drawable-nodpi/`. The manifest is `app/src/main/AndroidManifest.xml`. Unit and instrumented test source directories contain template example tests. The repository also contains a checked-in release APK and baseline profile artifacts under `app/release/`.

## 5. Main screens and navigation flow

`PetVisionRoute` defines routes as a sealed class with route strings and helpers for routes with arguments. `PetVisionNavigation` selects the start destination from onboarding preference state:

- First launch: `GetStartedScreen` → Home. Completing onboarding stores a preference and removes the onboarding destination from the back stack.
- Returning launch: Home.

Home offers entry points to pet selection/camera, Learn & Care, and Quiz & Activities. The persistent bottom bar links to Home, Camera (pet selection), Learn & Care, Quiz & Activity, and Settings (the existing `MoreScreen` route).

Feature routes include:

- **Camera:** Pet selection → camera screen with the selected `PetType` route argument. The camera screen can open vision information in the learning overview.
- **Learn & Care:** learning hub → pet-specific vision overview and color/contrast lessons, eye-care pages, and health pages for hydration, nutrition, and exercise. Learning detail can link to the quiz.
- **Quiz & Activities:** quiz/activity hub → daily quiz or fun activities.
- **Settings / More:** appearance options (larger text, dark mode), About (version, privacy policy, terms) and Credits. The former Vision Validation screen was removed at the client's request.

The bottom navigation uses `popUpTo(Home)` with saved/restored state and single-top navigation for its main tabs. Some detail routes hide the bar through explicit route comparisons in `PetVisionNavigation`.

## 6. Camera pipeline and image processing

1. `CameraScreen` checks `Manifest.permission.CAMERA` and uses the Activity Result API to request permission when needed. It maps DOG and CAT to their simulators. RABBIT and HAMSTER have no simulator and follow an unsupported-camera UI path.
2. `CameraPreview` embeds a CameraX `PreviewView` in Compose through `AndroidView`. A `DisposableEffect`, keyed to lifecycle owner and simulator, obtains `ProcessCameraProvider`, binds the default back camera, and releases use cases and its single-thread analysis executor when disposed.
3. When a simulator is available, CameraX binds both preview and `ImageAnalysis`. Analysis requests approximately 640×480 resolution, uses `STRATEGY_KEEP_ONLY_LATEST`, and requests RGBA_8888 output. The camera preview itself remains a separate use case.
4. `PetVisionAnalyzer` throttles processing to roughly one frame per 100 ms. If analysis is disabled (human-view mode), it skips work. Otherwise it converts the `ImageProxy` to a bitmap, rotates it using the frame rotation metadata, passes it through `VisionSimulator.transform`, and reports current and average processing time.
5. The analyzer closes every `ImageProxy` in `finally`. Processed results are posted to the main executor. An active flag and generation counter are used to discard stale callbacks after disposal or a mode change.
6. `DogVisionSimulator` and `CatVisionSimulator` transform each bitmap pixel using RGB/luminance calculations. Their `VisionModelInfo` includes explanatory basis, limitations, and references. The implementation explicitly does not model all aspects of vision such as acuity, field of view, or low-light performance.

Camera permission, camera startup failures, and unsupported pet types are handled in the camera UI flow. No image upload or remote image-processing service appears in the inspected source.

## 7. Data management, repositories, and preferences

- **Learning content:** `LearnContentRepository` and `LearnExtensionRepository` expose content defined in Kotlin source. Screens/navigation retrieve topics by identifiers.
- **Quiz content:** `QuizRepository` holds a fixed list of `QuizQuestion` values and provides a shuffled selection. The quiz UI tracks the current question, selected answer, score, and result stage in Compose state.
- **Vision model data:** Simulator classes own their `VisionModelInfo`, scientific-basis statements, limitations, and references. This is source-defined data, not remotely fetched metadata.
- **Preferences:** `AppPreferences` wraps private-mode Android `SharedPreferences` for the large-text setting, dark-mode setting, and onboarding completion. `MainActivity` reads these on startup and supplies setting updates to `MoreScreen`.
- **Persistence/networking:** No Room database, DataStore, API client, network repository, or other persistent content store was found in the inspected project source. Quiz progress and most screen state are transient Compose state.

## 8. Important implementation details and development conventions

- The manifest declares camera permission and marks camera hardware as optional, allowing installation on devices without a camera; camera use still depends on runtime permission and hardware availability.
- Navigation arguments for pet type are enum names. Camera and learning destination code falls back to DOG when an argument is missing or invalid.
- UI is built with Material 3 and a shared `PetVisionTheme`; feature-specific colors and reusable components are centralized under `ui/theme` and `ui/components`.
- Camera use cases and the analyzer executor are scoped to a Compose `DisposableEffect`; the preview uses `FILL_CENTER` and CameraX's `COMPATIBLE` implementation mode.
- The project uses a Gradle version catalog (`gradle/libs.versions.toml`) and Kotlin DSL build files.
- The inspected source provides educational/scientific limitation text in the model details and about content. Preserve that qualification when describing the simulated output.
- `local.properties` is machine-local build configuration and was not inspected for this documentation.

## 9. Known limitations and potential technical debt

These are observations from the current source, not claims that the app is failing:

- **Approximate vision models:** RGB channel mixing is not a physiological reconstruction. The model classes document this and state that their coefficients are not validated photoreceptor measurements. Additional visual factors (including acuity, field of view, motion, and low-light behavior) are not simulated.
- **Camera feature coverage:** Camera simulation is implemented only for dogs and cats; rabbit and hamster selections are unsupported by the simulator.
- **Quiz selection semantics:** `getRandomDailyQuiz(questionsPerPet)` shuffles the combined question set and takes up to `questionsPerPet * 2` entries; it does not guarantee a balanced number per pet. The source also notes that `PetType` is retained for compatibility while the daily quiz mixes both sets. Some question tags/topics may merit a content review.
- **State resilience:** Many flows use `remember` rather than ViewModels or saved-state holders. Quiz progress and transient screen selections may reset when their composition is discarded or the process is recreated.
- **Navigation duplication:** Route identifiers are declared in `PetVisionRoute`, while bottom-bar item routes and selected-tab mapping are also hard-coded in `BottomNavigationItem.kt`. Explicit bottom-bar visibility checks add another route list in `PetVisionNavigation`; these lists need coordinated updates as navigation changes.
- **Direct repository access:** Composables/navigation code call singleton repositories directly, which is simple for bundled content but makes future asynchronous loading, alternate data sources, or isolated testing less clearly separated.
- **No observed database or network sync:** Content is bundled in source and preferences are local; the inspected implementation has no backend synchronization or content update mechanism.
- **Testing coverage appears minimal in the tree:** The listed test sources are example template tests. This inspection did not run tests or a build.

---

This document summarizes the source and build configuration present in the repository at the time it was written. It does not describe machine-specific values from `local.properties`.
