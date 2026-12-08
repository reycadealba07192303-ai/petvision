package com.petvision.app.ui.screens.more

import androidx.activity.compose.BackHandler
import com.petvision.app.ui.components.ClayChevron
import com.petvision.app.ui.components.ClaySwitch
import com.petvision.app.ui.components.LocalFloatingNavClearance
import androidx.compose.foundation.layout.PaddingValues
import com.petvision.app.ui.components.ClayCard
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.petvision.app.R
import com.petvision.app.domain.vision.CatVisionSimulator
import com.petvision.app.domain.vision.DogVisionSimulator
import com.petvision.app.domain.vision.VisionReference
import com.petvision.app.ui.components.ClayBackButton
import com.petvision.app.ui.theme.PaletteSkyLight
import com.petvision.app.ui.theme.PetVisionFeatureColors

private enum class MorePage {
    HOME,
    ACCESSIBILITY,
    ABOUT,
    PRIVACY,
    TERMS,
    CREDITS
}

@Composable
fun MoreScreen(
    largeTextEnabled: Boolean,
    onLargeTextChanged: (Boolean) -> Unit,
    darkModeEnabled: Boolean,
    onDarkModeChanged: (Boolean) -> Unit
) {
    var currentPage by remember {
        mutableStateOf(MorePage.HOME)
    }

    // System back returns to the previous settings page instead of leaving Settings.
    BackHandler(enabled = currentPage != MorePage.HOME) {
        currentPage =
            if (currentPage == MorePage.PRIVACY || currentPage == MorePage.TERMS) MorePage.ABOUT else MorePage.HOME
    }

    when (currentPage) {
        MorePage.HOME ->
            MoreHomeContent(
                onOpenAccessibility = {
                    currentPage = MorePage.ACCESSIBILITY
                },
                onOpenAbout = {
                    currentPage = MorePage.ABOUT
                },
                onOpenCredits = {
                    currentPage = MorePage.CREDITS
                }
            )

        MorePage.ACCESSIBILITY ->
            AccessibilityContent(
                largeTextEnabled = largeTextEnabled,
                onLargeTextChanged = onLargeTextChanged,
                darkModeEnabled = darkModeEnabled,
                onDarkModeChanged = onDarkModeChanged,
                onBack = {
                    currentPage = MorePage.HOME
                }
            )

        MorePage.ABOUT ->
            AboutInfoScreen(
                onBack = { currentPage = MorePage.HOME },
                onOpenPrivacy = { currentPage = MorePage.PRIVACY },
                onOpenTerms = { currentPage = MorePage.TERMS }
            )

        MorePage.PRIVACY ->
            PrivacyPolicyScreen(onBack = { currentPage = MorePage.ABOUT })

        MorePage.TERMS ->
            TermsOfServiceScreen(onBack = { currentPage = MorePage.ABOUT })

        MorePage.CREDITS ->
            CreditsScreen(onBack = { currentPage = MorePage.HOME })
    }
}

@Composable
private fun MoreHomeContent(
    onOpenAccessibility: () -> Unit,
    onOpenAbout: () -> Unit,
    onOpenCredits: () -> Unit
) {
    LazyColumn(
        modifier =
            Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background),
        contentPadding =
            PaddingValues(
                start = 20.dp,
                end = 20.dp,
                bottom = LocalFloatingNavClearance.current
            )
    ) {
        item {
            Spacer(Modifier.height(24.dp))

            Text(
                text = "Settings",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground
            )

            Text(
                text =
                    "Customize your app experience and find help whenever you need it.",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier =
                    Modifier.padding(
                        top = 6.dp,
                        bottom = 24.dp
                    )
            )
        }

        item {
            MoreMenuCard(
                title = "Appearance",
                containerColor = MaterialTheme.colorScheme.surface,
                onClick = onOpenAccessibility
            )
        }

        item {
            MoreMenuCard(
                title = "About",
                containerColor = MaterialTheme.colorScheme.surface,
                onClick = onOpenAbout
            )
        }

        item {
            MoreMenuCard(
                title = "Credits",
                containerColor = MaterialTheme.colorScheme.surface,
                onClick = onOpenCredits
            )
        }

        item {
            Spacer(Modifier.height(20.dp))

            Text(
                text = "Pet Vision • Educational Capstone Project",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center,
                modifier =
                    Modifier
                        .fillMaxWidth()
                        .padding(bottom = 30.dp)
            )
        }
    }
}

@Composable
private fun MoreMenuCard(
    title: String,
    containerColor: Color,
    onClick: () -> Unit
) {
    // Title-only row with a chevron, matching the Figma Settings list.
    ClayCard(
        modifier =
            Modifier
                .fillMaxWidth()
                .padding(vertical = 6.dp),
        onClick = onClick,
        shape = RoundedCornerShape(16.dp),
        color = containerColor
    ) {
        Row(
            modifier =
                Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 18.dp, vertical = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.weight(1f)
            )

            ClayChevron()
        }
    }
}

@Composable
private fun AccessibilityContent(
    largeTextEnabled: Boolean,
    onLargeTextChanged: (Boolean) -> Unit,
    darkModeEnabled: Boolean,
    onDarkModeChanged: (Boolean) -> Unit,
    onBack: () -> Unit
) {
    MoreSubPage(
        title = "Appearance",
        onBack = onBack
    ) {
        SettingToggleCard(
            title = "Larger Text",
            description =
                "Increase the minimum text scale used throughout Pet Vision.",
            checked = largeTextEnabled,
            onCheckedChange = onLargeTextChanged
        )

        Spacer(Modifier.height(12.dp))

        SettingToggleCard(
            title = "Dark Mode",
            description =
                "Use Pet Vision's dark appearance instead of the light appearance.",
            checked = darkModeEnabled,
            onCheckedChange = onDarkModeChanged
        )

    }
}

@Composable
private fun ScientificReferencesContent(
    onBack: () -> Unit
) {
    val dogModel =
        remember {
            DogVisionSimulator().modelInfo
        }

    val catModel =
        remember {
            CatVisionSimulator().modelInfo
        }

    MoreSubPage(
        title = "📚 Scientific References",
        subtitle =
            "Research used to support the scientific concepts represented in Pet Vision.",
        onBack = onBack
    ) {
        ReferenceModelHeader(
            imageRes = R.drawable.camera_pet_dog,
            title = dogModel.name,
            description = dogModel.description,
            containerColor =
                PetVisionFeatureColors.LearnContainer
        )

        Spacer(Modifier.height(10.dp))

        dogModel.references.forEach { reference ->
            ScientificReferenceCard(reference)
        }

        Spacer(Modifier.height(26.dp))

        ReferenceModelHeader(
            imageRes = R.drawable.camera_pet_cat,
            title = catModel.name,
            description = catModel.description,
            containerColor =
                PetVisionFeatureColors.InfoContainer
        )

        Spacer(Modifier.height(10.dp))

        catModel.references.forEach { reference ->
            ScientificReferenceCard(reference)
        }

        Spacer(Modifier.height(20.dp))

        InfoCard(
            title = "🔬 Scientific Position",
            text =
                "These references support the underlying animal-vision concepts. " +
                        "The RGB transformations displayed by the mobile application remain " +
                        "engineering approximations and are not direct reconstructions of subjective animal vision."
        )
    }
}

@Composable
private fun ReferenceModelHeader(
    imageRes: Int,
    title: String,
    description: String,
    containerColor: Color
) {
    ClayCard(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(26.dp),
        color = containerColor
    ) {
        Row(
            modifier =
                Modifier
                    .fillMaxWidth()
                    .padding(18.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(imageRes),
                contentDescription = null,
                modifier = Modifier.size(40.dp)
            )

            Column(
                modifier = Modifier.padding(start = 14.dp)
            ) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(top = 4.dp)
                )
            }
        }
    }
}

@Composable
private fun ScientificReferenceCard(
    reference: VisionReference
) {
    ClayCard(
        modifier =
            Modifier
                .fillMaxWidth()
                .padding(vertical = 6.dp),
        shape = RoundedCornerShape(26.dp),
        color = MaterialTheme.colorScheme.surface
    ) {
        Column(
            modifier = Modifier.padding(15.dp)
        ) {
            Text(
                text = "${reference.authors} (${reference.year})",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = reference.title,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.padding(top = 4.dp)
            )

            Text(
                text = reference.source,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(top = 3.dp)
            )

            Text(
                text = reference.identifier,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(top = 5.dp)
            )
        }
    }
}

/**
 * Inside the settings sub-pages (Appearance, About, Privacy, Terms, Credits),
 * white surfaces become the palette's light blue (#D2E8FF), which still stands
 * out from the #B1D7FD page background. Dark mode is left unchanged.
 */
@Composable
internal fun LightBlueSurfaces(content: @Composable () -> Unit) {
    val scheme = MaterialTheme.colorScheme
    if (scheme.surface != Color.White) {
        content()
        return
    }
    MaterialTheme(
        colorScheme = scheme.copy(surface = PaletteSkyLight),
        typography = MaterialTheme.typography,
        shapes = MaterialTheme.shapes,
        content = content
    )
}

@Composable
private fun MoreSubPage(
    title: String,
    onBack: () -> Unit,
    subtitle: String? = null,
    content: @Composable () -> Unit
) = LightBlueSurfaces {
    LazyColumn(
        modifier =
            Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background),
        contentPadding =
            PaddingValues(
                start = 20.dp,
                end = 20.dp,
                top = 16.dp,
                bottom = LocalFloatingNavClearance.current
            )
    ) {
        item {
            // Round "‹" icon button on the left, title centred on the page.
            Box(
                modifier =
                    Modifier
                        .fillMaxWidth()
                        .height(52.dp)
            ) {
                ClayBackButton(
                    onBack = onBack,
                    background = MaterialTheme.colorScheme.surface,
                    modifier = Modifier.align(Alignment.CenterStart)
                )

                Text(
                    text = title,
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground,
                    textAlign = TextAlign.Center,
                    modifier =
                        Modifier
                            .align(Alignment.Center)
                            .padding(horizontal = 56.dp)
                )
            }

            if (subtitle != null) {
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center,
                    modifier =
                        Modifier
                            .fillMaxWidth()
                            .padding(top = 8.dp)
                )
            }

            Spacer(Modifier.height(20.dp))

            content()

            Spacer(Modifier.height(36.dp))
        }
    }
}

@Composable
private fun SettingToggleCard(
    title: String,
    description: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    ClayCard(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(26.dp),
        color = MaterialTheme.colorScheme.surface
    ) {
        Row(
            modifier =
                Modifier
                    .fillMaxWidth()
                    .padding(18.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier =
                    Modifier
                        .weight(1f)
                        .padding(end = 14.dp)
            ) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Text(
                    text = description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(top = 4.dp)
                )
            }

            ClaySwitch(
                checked = checked,
                onCheckedChange = onCheckedChange
            )
        }
    }
}

@Composable
private fun InfoCard(
    title: String,
    text: String
) {
    ClayCard(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(26.dp),
        color = MaterialTheme.colorScheme.surfaceVariant
    ) {
        Column(
            modifier = Modifier.padding(17.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = text,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(top = 5.dp)
            )
        }
    }
}

