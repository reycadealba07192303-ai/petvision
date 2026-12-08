package com.petvision.app.ui.screens.learn

import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.BiasAlignment
import com.petvision.app.R
import com.petvision.app.data.model.PetType
import com.petvision.app.ui.components.PhotoInfoScreen

/** "About Dog/Cat Vision": 3:4 pet photo with the blue card sliding up. */
@Composable
fun LearnOverviewScreen(
    petType: PetType,
    onClose: () -> Unit,
    onLearnMore: () -> Unit
) {
    val isCat = petType == PetType.CAT

    PhotoInfoScreen(
        photoRes = if (isCat) R.drawable.about_cat_vision else R.drawable.about_dog_vision,
        photoDescription = "${petType.displayName} portrait",
        title = "About ${petType.displayName} Vision",
        body =
            if (isCat) {
                "Cats see a limited range of colors."
            } else {
                "Dogs have fewer types of color receptors than humans."
            },
        onBack = onClose,
        onButtonClick = onLearnMore,
        // The dog's face sits left of centre in the source photo.
        photoAlignment = if (isCat) Alignment.Center else BiasAlignment(-0.17f, 0f)
    )
}
