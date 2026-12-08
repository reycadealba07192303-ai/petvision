package com.petvision.app.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.petvision.app.R

/** Poppins (SIL Open Font License), bundled in res/font. Used by the redesigned screens. */
val PoppinsFontFamily =
    FontFamily(
        Font(R.font.poppins_regular, FontWeight.Normal),
        Font(R.font.poppins_medium, FontWeight.Medium),
        Font(R.font.poppins_semibold, FontWeight.SemiBold),
        Font(R.font.poppins_bold, FontWeight.Bold)
    )

val PetVisionTypography =
    Typography(

        displayLarge =
            TextStyle(
                fontFamily =
                    PoppinsFontFamily,
                fontWeight =
                    FontWeight.Bold,
                fontSize =
                    52.sp,
                lineHeight =
                    58.sp
            ),

        headlineLarge =
            TextStyle(
                fontFamily =
                    PoppinsFontFamily,
                fontWeight =
                    FontWeight.Bold,
                fontSize =
                    32.sp,
                lineHeight =
                    38.sp
            ),

        headlineMedium =
            TextStyle(
                fontFamily =
                    PoppinsFontFamily,
                fontWeight =
                    FontWeight.Bold,
                fontSize =
                    28.sp,
                lineHeight =
                    34.sp
            ),

        headlineSmall =
            TextStyle(
                fontFamily =
                    PoppinsFontFamily,
                fontWeight =
                    FontWeight.SemiBold,
                fontSize =
                    24.sp,
                lineHeight =
                    30.sp
            ),

        titleLarge =
            TextStyle(
                fontFamily =
                    PoppinsFontFamily,
                fontWeight =
                    FontWeight.SemiBold,
                fontSize =
                    20.sp,
                lineHeight =
                    26.sp
            ),

        titleMedium =
            TextStyle(
                fontFamily =
                    PoppinsFontFamily,
                fontWeight =
                    FontWeight.SemiBold,
                fontSize =
                    16.sp,
                lineHeight =
                    22.sp
            ),

        titleSmall =
            TextStyle(
                fontFamily =
                    PoppinsFontFamily,
                fontWeight =
                    FontWeight.SemiBold,
                fontSize =
                    14.sp,
                lineHeight =
                    20.sp
            ),

        bodyLarge =
            TextStyle(
                fontFamily =
                    PoppinsFontFamily,
                fontWeight =
                    FontWeight.Normal,
                fontSize =
                    16.sp,
                lineHeight =
                    24.sp
            ),

        bodyMedium =
            TextStyle(
                fontFamily =
                    PoppinsFontFamily,
                fontWeight =
                    FontWeight.Normal,
                fontSize =
                    14.sp,
                lineHeight =
                    21.sp
            ),

        bodySmall =
            TextStyle(
                fontFamily =
                    PoppinsFontFamily,
                fontWeight =
                    FontWeight.Normal,
                fontSize =
                    12.sp,
                lineHeight =
                    18.sp
            ),

        labelLarge =
            TextStyle(
                fontFamily =
                    PoppinsFontFamily,
                fontWeight =
                    FontWeight.SemiBold,
                fontSize =
                    14.sp,
                lineHeight =
                    20.sp
            ),

        labelMedium =
            TextStyle(
                fontFamily =
                    PoppinsFontFamily,
                fontWeight =
                    FontWeight.Medium,
                fontSize =
                    12.sp,
                lineHeight =
                    17.sp
            ),

        labelSmall =
            TextStyle(
                fontFamily =
                    PoppinsFontFamily,
                fontWeight =
                    FontWeight.Medium,
                fontSize =
                    11.sp,
                lineHeight =
                    16.sp
            )
    )