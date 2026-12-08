package com.petvision.app.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

/**
 * Back control. Per the design, back buttons are always the round clay icon
 * button with just "‹" (no "Back" text label).
 */
@Composable
fun BackLabel(
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    ClayBackButton(
        onBack = onBack,
        modifier = modifier
    )
}
