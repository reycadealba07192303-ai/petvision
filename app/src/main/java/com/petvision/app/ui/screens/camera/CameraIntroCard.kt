package com.petvision.app.ui.screens.camera

import androidx.compose.runtime.Composable
import com.petvision.app.R
import com.petvision.app.data.model.PetType
import com.petvision.app.ui.components.PhotoInfoScreen

/**
 * Full-screen "Dog/Cat Vision Camera" intro from the Figma camera flow:
 * a close-up pet photo with the blue card sliding up from the bottom.
 * Get Started slides the card back down, then [onGetStarted] opens the camera.
 */
@Composable
fun CameraIntroScreen(
    petType: PetType,
    onBack: () -> Unit,
    onGetStarted: () -> Unit
) {

    PhotoInfoScreen(
        photoRes = if (petType == PetType.CAT) R.drawable.camera_intro_cat else R.drawable.camera_intro_dog,
        photoDescription = "${petType.displayName} eye close-up",
        title = "${petType.displayName} Vision Camera",
        body =
            "Point your camera at any object or surrounding area to experience " +
                "${petType.displayName} Vision.",
        onBack = onBack,
        onButtonClick = onGetStarted,
        photoAspect = null,
        slideOutBeforeClick = true
    )
}
