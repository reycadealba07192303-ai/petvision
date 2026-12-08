package com.petvision.app.domain.vision

import android.graphics.Bitmap
import android.graphics.Color

class CatVisionSimulator : VisionSimulator {

    override val modelInfo =
        VisionModelInfo(

            name =
                "Cat Dichromatic Vision",

            description =
                "An educational approximation of feline color perception based primarily on evidence supporting dichromatic vision.",

            validationStatus =
                ValidationStatus.EXPERIMENTAL_APPROXIMATION,

            scientificBasis =
                listOf(

                    "Behavioral neutral-point testing provides strong evidence that domestic cats have dichromatic color vision.",

                    "Feline photopic receptor sensitivities have commonly been reported near approximately 460 nm and 560 nm.",

                    "A neutral point near 505 nm has been observed experimentally in domestic cats.",

                    "Cats therefore have substantially different color discrimination from normal human trichromatic vision.",

                    "The scientific literature contains some historical disagreement regarding the exact number and contribution of feline cone mechanisms."
                ),

            limitations =
                listOf(

                    "The RGB transformation used by Pet Vision is an engineering approximation and is not a direct physiological reconstruction of feline vision.",

                    "The exact appearance of colors on a phone display cannot reproduce feline photoreceptor responses directly.",

                    "The scientific literature on feline spectral sensitivity contains historically conflicting findings, including reports of possible additional cone mechanisms.",

                    "The current simulation primarily approximates reduced color discrimination.",

                    "It does not yet simulate feline visual acuity, field of view, motion sensitivity or depth perception.",

                    "It does not currently reproduce the substantial low-light adaptations associated with feline vision.",

                    "Camera white balance, exposure, phone display characteristics and ambient lighting can influence the displayed result.",

                    "The simulation should therefore be described as an educational approximation rather than an exact representation of what a cat subjectively experiences."
                ),

            references =
                listOf(

                    VisionReference(
                        authors =
                            "Clark & Clark",
                        year =
                            2016,
                        title =
                            "Neutral point testing of color vision in the domestic cat",
                        source =
                            "Experimental Eye Research",
                        identifier =
                            "PMID: 27720709 • DOI: 10.1016/j.exer.2016.10.002"
                    ),

                    VisionReference(
                        authors =
                            "Daw & Pearlman",
                        year =
                            1970,
                        title =
                            "Cat colour vision: evidence for more than one cone process",
                        source =
                            "The Journal of Physiology",
                        identifier =
                            "PMID: 5500987 • DOI: 10.1113/jphysiol.1970.sp009270"
                    ),

                    VisionReference(
                        authors =
                            "Ringo et al.",
                        year =
                            1977,
                        title =
                            "Trichromatic vision in the cat",
                        source =
                            "Science",
                        identifier =
                            "PMID: 910161 • DOI: 10.1126/science.910161"
                    )
                )
        )

    override fun transform(
        source: Bitmap
    ): Bitmap {

        val width =
            source.width

        val height =
            source.height

        val pixels =
            IntArray(
                width * height
            )

        source.getPixels(
            pixels,
            0,
            width,
            0,
            0,
            width,
            height
        )

        for (
            index in pixels.indices
        ) {

            pixels[index] =
                transformColor(
                    pixels[index]
                )
        }

        return Bitmap.createBitmap(
            pixels,
            width,
            height,
            Bitmap.Config.ARGB_8888
        )
    }

    override fun transformColor(
        argb: Int
    ): Int {

        val alpha =
            Color.alpha(
                argb
            )

        val red =
            Color.red(
                argb
            )

        val green =
            Color.green(
                argb
            )

        val blue =
            Color.blue(
                argb
            )

        /*
         * EXPERIMENTAL FELINE DISPLAY APPROXIMATION
         *
         * Research supports substantially different
         * feline color discrimination from normal
         * human trichromatic vision.
         *
         * The coefficients below are NOT measured
         * feline photoreceptor sensitivities.
         *
         * The purpose of this first model is to:
         *
         * 1. reduce red-green separation
         *
         * 2. retain comparatively stronger
         *    short-wavelength / blue information
         *
         * 3. reduce overall color saturation slightly
         *    through greater luminance contribution
         *
         * 4. maintain recognizable scene brightness
         *
         * Expert and experimental validation is still
         * required before these coefficients can be
         * described as a validated feline vision model.
         */

        val redGreenCombined =
            (
                red * 0.45f +
                    green * 0.55f
            )

        val luminance =
            (
                0.2126f * red +
                    0.7152f * green +
                    0.0722f * blue
            )

        val transformedRed =
            (
                0.65f * redGreenCombined +
                    0.35f * luminance
            )
                .toInt()
                .coerceIn(
                    0,
                    255
                )

        val transformedGreen =
            (
                0.70f * redGreenCombined +
                    0.30f * luminance
            )
                .toInt()
                .coerceIn(
                    0,
                    255
                )

        val transformedBlue =
            (
                0.75f * blue +
                    0.25f * luminance
            )
                .toInt()
                .coerceIn(
                    0,
                    255
                )

        return Color.argb(
            alpha,
            transformedRed,
            transformedGreen,
            transformedBlue
        )
    }
}