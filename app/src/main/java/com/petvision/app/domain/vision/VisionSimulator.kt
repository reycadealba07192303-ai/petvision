package com.petvision.app.domain.vision

import android.graphics.Bitmap

interface VisionSimulator {

    val modelInfo: VisionModelInfo

    fun transform(
        source: Bitmap
    ): Bitmap

    fun transformColor(
        argb: Int
    ): Int
}