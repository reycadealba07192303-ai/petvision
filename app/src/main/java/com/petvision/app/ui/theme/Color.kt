package com.petvision.app.ui.theme

import androidx.compose.ui.graphics.Color

/*
 * ---------------------------------------------------------
 * CLIENT COLOR PALETTE (Figma)
 *
 * Primary:   #B1D7FD  #D2E8FF  #135496
 * Secondary: #FFE14F  #63410D
 * Tertiary:  #F86F03  #181712
 * Accents:   #FFFFFF  #999999
 *
 * Used by the light appearance. The dark appearance keeps its own style.
 * ---------------------------------------------------------
 */

val PaletteSky = Color(0xFFB1D7FD)
val PaletteSkyLight = Color(0xFFD2E8FF)
val PaletteNavy = Color(0xFF135496)
val PaletteYellow = Color(0xFFFFE14F)
val PaletteBrown = Color(0xFF63410D)
val PaletteOrange = Color(0xFFF86F03)
val PaletteInk = Color(0xFF181712)
val PaletteWhite = Color(0xFFFFFFFF)
val PaletteGrey = Color(0xFF999999)

/*
 * ---------------------------------------------------------
 * PET VISION BRAND COLORS
 * ---------------------------------------------------------
 */

// Primary greens
val PetGreen = Color(0xFF4CAF6A)
val PetGreenDark = Color(0xFF2E7D4A)
val PetGreenLight = Color(0xFFE8F5E9)

val PetGreenDarkTheme = Color(0xFF66BB6A)
val PetGreenContainerDark = Color(0xFF1E4D32)

// Warm educational yellow
val PetYellow = Color(0xFFFFEBB3)
val PetYellowStrong = Color(0xFFF6C453)
val PetYellowDarkTheme = Color(0xFFF6D365)

// Pet Care coral
val PetCoral = Color(0xFFFFCDD2)

// Information blue
val PetBlue = Color(0xFFD6E9FF)
val PetBlueStrong = Color(0xFF64A7E8)
val PetBlueDarkTheme = Color(0xFF90CAF9)

// Quiz purple
val PetPurple = Color(0xFFE2D9FF)

/*
 * ---------------------------------------------------------
 * LIGHT THEME NEUTRALS
 * ---------------------------------------------------------
 */

val PetBackgroundLight = PaletteSky
val PetSurfaceLight = Color(0xFFFFFFFF)
val PetSurfaceVariantLight = Color(0xFFEFF6FF)

val PetTextPrimaryLight = PaletteInk
// Secondary text is dark too (client: the grey/charcoal text did not fit).
val PetTextSecondaryLight = PaletteInk

val PetOutlineLight = Color(0xFFE2E8F0)
val PetOutlineVariantLight = Color(0xFFEDF2F0)

/*
 * ---------------------------------------------------------
 * DARK THEME NEUTRALS
 * ---------------------------------------------------------
 */

val PetBackgroundDark = Color(0xFF0F172A)
val PetSurfaceDark = Color(0xFF1E293B)
val PetSurfaceVariantDark = Color(0xFF334155)

val PetTextPrimaryDark = Color(0xFFF1F5F9)
val PetTextSecondaryDark = Color(0xFFCBD5E1)

val PetOutlineDark = Color(0xFF475569)
val PetOutlineVariantDark = Color(0xFF334155)

/*
 * ---------------------------------------------------------
 * STATUS COLORS
 * ---------------------------------------------------------
 */

val PetErrorLight = Color(0xFFFFE4E6)
val PetErrorDark = Color(0xFF641E2B)
