package com.petvision.app.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.petvision.app.R
import com.petvision.app.ui.theme.PoppinsFontFamily

private data class BottomNavItem(
    val route: String,
    @DrawableRes val iconRes: Int,
    val label: String
)

private val bottomNavItems = listOf(
    BottomNavItem("home", R.drawable.nav_home, "Home"),
    BottomNavItem("pet_selection", R.drawable.nav_camera, "Camera"),
    BottomNavItem("learn_and_pet_care", R.drawable.nav_learn, "Learn"),
    BottomNavItem("quiz_and_activities", R.drawable.nav_activities, "Activities"),
    // Settings currently uses the existing MoreScreen route.
    BottomNavItem("more", R.drawable.nav_settings, "Settings")
)

private val NavBarHeight = 70.dp
private val NavBarMargin = 14.dp
private val NavSelectedBubbleLight = Color(0xFFB1D7FD)
private val NavSelectedTextLight = Color(0xFF135496)
private val NavUnselectedTextLight = Color(0xFF181712)

/** Height the floating bar occupies above the system navigation bar (bar + margins). */
val FloatingNavBarClearance: Dp = NavBarHeight + NavBarMargin * 2

/**
 * Bottom space a screen should leave so its last content is not hidden behind the
 * floating navigation bar. 0.dp on screens where the bar is hidden.
 */
val LocalFloatingNavClearance = staticCompositionLocalOf { 0.dp }

/** Add at the end of scrollable screen content that sits under the floating nav bar. */
@Composable
fun FloatingNavSpacer() {
    Spacer(modifier = Modifier.height(LocalFloatingNavClearance.current))
}

/** Floating clay navigation bar. Position it at the bottom of the screen. */
@Composable
fun BottomNavigationBar(
    currentRoute: String?,
    onNavigate: (String) -> Unit,
    modifier: Modifier = Modifier
) {

    Row(
        modifier =
            modifier
                .padding(horizontal = 16.dp, vertical = NavBarMargin)
                .fillMaxWidth()
                .height(NavBarHeight)
                .clay(shape = ClayDefaults.PillShape, color = MaterialTheme.colorScheme.surface, depth = ClayDepth.Raised)
                .padding(horizontal = 6.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        bottomNavItems.forEach { item ->
            FloatingNavItem(
                item = item,
                selected = isRouteSelected(currentRoute, item.route),
                onClick = { onNavigate(item.route) },
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
private fun FloatingNavItem(
    item: BottomNavItem,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {

    val bubbleAlpha by
        animateFloatAsState(
            targetValue = if (selected) 1f else 0f,
            animationSpec = spring(stiffness = 500f),
            label = "navBubble"
        )

    val iconScale by
        animateFloatAsState(
            targetValue = if (selected) 1.08f else 1f,
            animationSpec = spring(dampingRatio = 0.5f, stiffness = 500f),
            label = "navIcon"
        )

    val labelColor by
        animateColorAsState(
            targetValue =
                if (MaterialTheme.colorScheme.background.luminance() < 0.5f) {
                    if (selected) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurfaceVariant
                } else {
                    if (selected) NavSelectedTextLight else NavUnselectedTextLight
                },
            label = "navLabel"
        )

    Box(
        modifier =
            modifier
                .fillMaxHeight()
                .semantics { this.selected = selected }
                .clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null,
                    role = Role.Tab,
                    onClick = onClick
                ),
        contentAlignment = Alignment.Center
    ) {

        if (bubbleAlpha > 0.01f) {
            Box(
                modifier =
                    Modifier
                        .padding(horizontal = 2.dp)
                        .fillMaxWidth()
                        .fillMaxHeight()
                        .graphicsLayer { alpha = bubbleAlpha }
                        .clay(
                            shape = ClayDefaults.PillShape,
                            color = if (MaterialTheme.colorScheme.background.luminance() < 0.5f) MaterialTheme.colorScheme.primaryContainer else NavSelectedBubbleLight,
                            depth = ClayDepth.Soft
                        )
            )
        }

        Column(horizontalAlignment = Alignment.CenterHorizontally) {

            StrokedIcon(iconRes = item.iconRes,
                strokeWidth = 1.5.dp,
                contentDescription = null,
                modifier =
                    Modifier
                        .size(26.dp)
                        .graphicsLayer {
                            scaleX = iconScale
                            scaleY = iconScale
                        }
            )

            Text(
                text = item.label,
                style =
                    TextStyle(
                        fontFamily = PoppinsFontFamily,
                        fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Medium,
                        fontSize = 10.sp,
                        lineHeight = 12.sp
                    ),
                color = labelColor,
                textAlign = TextAlign.Center,
                maxLines = 1,
                softWrap = false,
                modifier = Modifier.padding(top = 2.dp)
            )
        }
    }
}

private fun isRouteSelected(currentRoute: String?, itemRoute: String): Boolean {
    return when (itemRoute) {
        "pet_selection" -> currentRoute == "pet_selection" ||
            currentRoute?.startsWith("camera/") == true
        "learn_and_pet_care" -> currentRoute == "learn_and_pet_care" ||
            // Health and Eye Care routes may carry a "?pet=" argument.
            currentRoute?.startsWith("health") == true ||
            currentRoute?.startsWith("eye_") == true ||
            currentRoute?.startsWith("learn_detail/") == true ||
            currentRoute?.startsWith("learn_overview/") == true ||
            currentRoute?.startsWith("colors_") == true
        "quiz_and_activities" -> currentRoute == "quiz_and_activities" ||
            currentRoute == "quiz" || currentRoute == "fun_activities"
        "more" -> currentRoute == "more"
        else -> currentRoute == itemRoute
    }
}
