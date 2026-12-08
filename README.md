# petvision

PetVision ("If You See, What I See") is an Android app that teaches how dogs and cats see compared with humans. It has a live camera view that approximates dog and cat color vision, lessons on vision and pet care, a daily quiz, and fun activities.

The dog and cat views are experimental educational approximations of color vision, not exact reconstructions of what an animal sees.

## Tech stack

- Kotlin, Jetpack Compose, Material 3
- Navigation Compose
- CameraX (Preview + ImageAnalysis)
- Android 7.0 (API 24) and above; built against API 37

## Build

Open the project in Android Studio, or run:

```
./gradlew :app:assembleDebug
```

The app works fully offline. Camera frames are processed in memory only and are never saved or uploaded.
