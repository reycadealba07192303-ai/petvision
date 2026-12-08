package com.petvision.app.camera

import android.graphics.Bitmap
import android.graphics.Matrix
import android.util.Log
import androidx.camera.core.ImageAnalysis
import androidx.camera.core.ImageProxy
import com.petvision.app.domain.vision.VisionSimulator

class PetVisionAnalyzer(

    private val visionSimulator:
    VisionSimulator,

    private val shouldProcess:
        () -> Boolean,

    private val frameGeneration: () -> Long,

    private val onFrameProcessed:
        (
        bitmap: Bitmap,
        processingTimeMs: Long,
        averageProcessingTimeMs: Long,
        generation: Long
    ) -> Unit

) : ImageAnalysis.Analyzer {

    private var lastProcessedTimestamp =
        0L

    /*
     * Approximately 10 analyzed frames/sec.
     *
     * Camera preview remains independent and can
     * continue rendering at its normal rate.
     */
    private val minimumFrameIntervalMs =
        100L

    private var totalProcessingTimeMs =
        0L

    private var processedFrameCount =
        0L

    override fun analyze(
        image: ImageProxy
    ) {
        try {
            // Capture before checking the mode, so a switch invalidates in-flight work.
            val generation = frameGeneration()

            /*
             * Human mode requires no analysis.
             *
             * Close immediately so CameraX can
             * deliver the next frame.
             */
            if (!shouldProcess()) {

                return
            }

            val currentTimestamp =
                System.currentTimeMillis()

            if (
                currentTimestamp -
                lastProcessedTimestamp <
                minimumFrameIntervalMs
            ) {

                return
            }

            lastProcessedTimestamp =
                currentTimestamp

            val startTimeNs =
                System.nanoTime()

            val sourceBitmap =
                image.toBitmap()

            val rotatedBitmap =
                rotateBitmap(
                    bitmap =
                        sourceBitmap,
                    rotationDegrees =
                        image.imageInfo.rotationDegrees
                )

            val processedBitmap =
                visionSimulator.transform(
                    rotatedBitmap
                )

            val processingTimeMs =
                (
                        System.nanoTime() -
                                startTimeNs
                        ) / 1_000_000L

            totalProcessingTimeMs +=
                processingTimeMs

            processedFrameCount++

            val averageProcessingTimeMs =
                if (
                    processedFrameCount > 0
                ) {

                    totalProcessingTimeMs /
                            processedFrameCount

                } else {

                    0L
                }

            onFrameProcessed(
                processedBitmap,
                processingTimeMs,
                averageProcessingTimeMs,
                generation
            )

        } catch (exception: Exception) {

            Log.e(
                TAG,
                "Unable to process Pet Vision frame.",
                exception
            )

        } finally {

            /*
             * Every ImageProxy MUST be closed.
             */
            image.close()
        }
    }

    private fun rotateBitmap(
        bitmap: Bitmap,
        rotationDegrees: Int
    ): Bitmap {

        if (
            rotationDegrees == 0
        ) {

            return bitmap
        }

        val matrix =
            Matrix().apply {

                postRotate(
                    rotationDegrees.toFloat()
                )
            }

        return Bitmap.createBitmap(
            bitmap,
            0,
            0,
            bitmap.width,
            bitmap.height,
            matrix,
            true
        )
    }

    companion object {

        private const val TAG =
            "PetVisionAnalyzer"
    }
}
