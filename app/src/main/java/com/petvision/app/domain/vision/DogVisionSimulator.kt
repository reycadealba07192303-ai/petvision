package com.petvision.app.domain.vision

import android.graphics.Bitmap
import android.graphics.Color

class DogVisionSimulator : VisionSimulator {

    override val modelInfo =
        VisionModelInfo(

            name =
                "Dog Dichromatic Vision",

            description =
                "An educational approximation of canine dichromatic color perception.",

            validationStatus =
                ValidationStatus.EXPERIMENTAL_APPROXIMATION,

            scientificBasis =
                listOf(

                    "Domestic dogs have dichromatic color vision rather than normal human trichromatic color vision.",

                    "Research has reported two canine cone sensitivity classes with spectral peaks approximately around 429–435 nm and 555 nm.",

                    "Behavioral evidence demonstrates substantially reduced red-green discrimination compared with normal human color vision.",

                    "Color information can nevertheless remain behaviorally meaningful to dogs."
                ),

            limitations =
                listOf(

                    "The RGB transformation used by Pet Vision is an engineering approximation and has not yet been physiologically validated.",

                    "An RGB phone display cannot directly reproduce the spectral response of canine photoreceptors.",

                    "Display characteristics, brightness, white balance, ambient lighting and camera processing can influence the displayed result.",

                    "The current model primarily approximates color discrimination and does not yet model canine visual acuity.",

                    "The current model does not yet simulate field of view, motion sensitivity or low-light visual performance.",

                    "The displayed simulation should therefore be presented as an educational approximation rather than an exact representation of subjective canine vision."
                ),

            references =
                listOf(

                    VisionReference(
                        authors =
                            "Neitz, Geist & Jacobs",
                        year =
                            1989,
                        title =
                            "Color vision in the dog",
                        source =
                            "Visual Neuroscience",
                        identifier =
                            "PMID: 2487095 • DOI: 10.1017/S0952523800004430"
                    ),

                    VisionReference(
                        authors =
                            "Ekesten et al.",
                        year =
                            2019,
                        title =
                            "In vivo electroretinographic differentiation of rod, short-wavelength and long/medium-wavelength cone responses in dogs using silent substitution stimuli",
                        source =
                            "Veterinary Ophthalmology",
                        identifier =
                            "PMID: 31128103"
                    ),

                    VisionReference(
                        authors =
                            "Siniscalchi et al.",
                        year =
                            2017,
                        title =
                            "Are dogs red-green colour blind?",
                        source =
                            "Royal Society Open Science",
                        identifier =
                            "PMID: 29291080 • DOI: 10.1098/rsos.170869"
                    ),

                    VisionReference(
                        authors =
                            "Kasparson et al.",
                        year =
                            2013,
                        title =
                            "Colour cues proved to be more informative for dogs than brightness",
                        source =
                            "Proceedings of the Royal Society B",
                        identifier =
                            "PMID: 23864600 • DOI: 10.1098/rspb.2013.1356"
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
            Color.alpha(argb)

        val red =
            Color.red(argb)

        val green =
            Color.green(argb)

        val blue =
            Color.blue(argb)

        /*
         * EXPERIMENTAL DISPLAY APPROXIMATION
         *
         * Research supports canine dichromacy.
         *
         * These coefficients themselves are not
         * claimed to represent measured canine
         * photoreceptor responses.
         */

        val redGreenCombined =
            (
                    red * 0.50f +
                            green * 0.50f
                    )

        val luminance =
            (
                    0.2126f * red +
                            0.7152f * green +
                            0.0722f * blue
                    )

        val transformedRed =
            (
                    0.70f * redGreenCombined +
                            0.30f * luminance
                    )
                .toInt()
                .coerceIn(
                    0,
                    255
                )

        val transformedGreen =
            (
                    0.75f * redGreenCombined +
                            0.25f * luminance
                    )
                .toInt()
                .coerceIn(
                    0,
                    255
                )

        val transformedBlue =
            (
                    0.85f * blue +
                            0.15f * luminance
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