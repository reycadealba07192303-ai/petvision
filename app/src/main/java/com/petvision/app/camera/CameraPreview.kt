package com.petvision.app.camera

import android.graphics.Bitmap
import android.util.Log
import android.util.Size
import androidx.camera.core.CameraSelector
import androidx.camera.core.ImageAnalysis
import androidx.camera.core.Preview
import androidx.camera.core.resolutionselector.ResolutionSelector
import androidx.camera.core.resolutionselector.ResolutionStrategy
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.view.PreviewView
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.content.ContextCompat
import androidx.lifecycle.LifecycleOwner
import com.petvision.app.domain.vision.VisionSimulator
import java.util.concurrent.Executors
import java.util.concurrent.atomic.AtomicBoolean

@Composable
fun CameraPreview(

    lifecycleOwner:
    LifecycleOwner,

    visionSimulator:
    VisionSimulator?,

    analysisEnabled:
    Boolean,

    frameGeneration: () -> Long,

    onFrameProcessed:
        (
        bitmap: Bitmap,
        processingTimeMs: Long,
        averageProcessingTimeMs: Long
    ) -> Unit,

    onCameraError: () -> Unit,

    modifier:
    Modifier = Modifier

) {

    val context =
        LocalContext.current

    val latestAnalysisEnabled =
        rememberUpdatedState(
            analysisEnabled
        )

    val latestFrameCallback =
        rememberUpdatedState(
            onFrameProcessed
        )

    val latestErrorCallback = rememberUpdatedState(onCameraError)
    val latestFrameGeneration = rememberUpdatedState(frameGeneration)

    val previewView =
        remember {

            PreviewView(context).apply {

                scaleType =
                    PreviewView.ScaleType.FILL_CENTER

                implementationMode =
                    PreviewView
                        .ImplementationMode
                        .COMPATIBLE
            }
        }

    val mainExecutor =
        remember {

            ContextCompat
                .getMainExecutor(
                    context
                )
        }

    DisposableEffect(
        lifecycleOwner,
        visionSimulator
    ) {
        // Each effect owns its executor and use cases. Mode changes do not restart it.
        val active = AtomicBoolean(true)
        val analysisExecutor = Executors.newSingleThreadExecutor()
        var ownedProvider: ProcessCameraProvider? = null
        var ownedPreview: Preview? = null
        var ownedAnalysis: ImageAnalysis? = null

        fun releaseResources() {
            fun safelyRelease(action: () -> Unit) {
                try {
                    action()
                } catch (exception: Exception) {
                    Log.e(TAG, "Unable to release CameraX resource.", exception)
                }
            }
            safelyRelease { ownedAnalysis?.clearAnalyzer() }
            safelyRelease {
                val useCases = listOfNotNull(ownedPreview, ownedAnalysis)
                if (useCases.isNotEmpty()) ownedProvider?.unbind(*useCases.toTypedArray())
            }
            safelyRelease { ownedPreview?.setSurfaceProvider(null) }
            // Allow an in-flight analyzer to reach its ImageProxy.close() finally block.
            analysisExecutor.shutdown()
        }

        try {
            val cameraProviderFuture =
                ProcessCameraProvider
                    .getInstance(
                        context
                    )

            cameraProviderFuture
                .addListener({

                    // Listener and disposal run on the main thread; workers read the atomic flag.
                    if (!active.get()) return@addListener

                    try {

                        val cameraProvider =
                            cameraProviderFuture
                                .get()
                        ownedProvider = cameraProvider

                        val preview =
                            Preview.Builder()
                                .build()
                                .also {

                                    it.surfaceProvider = previewView
                                        .surfaceProvider
                                }
                        ownedPreview = preview

                        val cameraSelector =
                            CameraSelector
                                .DEFAULT_BACK_CAMERA

                        /*
                         * If no simulator exists for the
                         * selected animal, bind only Preview.
                         */
                        if (
                            visionSimulator == null
                        ) {

                            cameraProvider
                                .bindToLifecycle(
                                    lifecycleOwner,
                                    cameraSelector,
                                    preview
                                )

                        } else {

                            /*
                             * Analysis intentionally targets
                             * a modest resolution.
                             *
                             * The actual camera Preview remains
                             * a separate CameraX use case.
                             *
                             * Lower analysis resolution means
                             * fewer pixels need CPU processing.
                             */
                            val resolutionSelector =
                                ResolutionSelector
                                    .Builder()
                                    .setResolutionStrategy(
                                        ResolutionStrategy(
                                            Size(
                                                640,
                                                480
                                            ),
                                            ResolutionStrategy
                                                .FALLBACK_RULE_CLOSEST_LOWER_THEN_HIGHER
                                        )
                                    )
                                    .build()

                            val imageAnalysis =
                                ImageAnalysis
                                    .Builder()
                                    .setResolutionSelector(
                                        resolutionSelector
                                    )
                                    .setBackpressureStrategy(
                                        ImageAnalysis
                                            .STRATEGY_KEEP_ONLY_LATEST
                                    )
                                    .setOutputImageFormat(
                                        ImageAnalysis
                                            .OUTPUT_IMAGE_FORMAT_RGBA_8888
                                    )
                                    .build()
                            ownedAnalysis = imageAnalysis

                            val analyzer =
                                PetVisionAnalyzer(

                                    visionSimulator =
                                        visionSimulator,

                                    shouldProcess = {

                                        active.get() && latestAnalysisEnabled
                                            .value
                                    },

                                    frameGeneration = { latestFrameGeneration.value() },

                                    onFrameProcessed = {
                                            bitmap,
                                            processingTime,
                                            averageTime,
                                            generation ->

                                        mainExecutor.execute {
                                            if (!active.get() || !latestAnalysisEnabled.value ||
                                                generation != latestFrameGeneration.value()
                                            ) {
                                                return@execute
                                            }
                                            latestFrameCallback
                                                .value(
                                                    bitmap,
                                                    processingTime,
                                                    averageTime
                                                )
                                        }
                                    }
                                )

                            imageAnalysis
                                .setAnalyzer(
                                    analysisExecutor,
                                    analyzer
                                )

                            cameraProvider
                                .bindToLifecycle(
                                    lifecycleOwner,
                                    cameraSelector,
                                    preview,
                                    imageAnalysis
                                )
                        }

                    } catch (
                        exception: Exception
                    ) {

                        Log.e(
                            TAG,
                            "Unable to start Pet Vision camera.",
                            exception
                        )
                        active.set(false)
                        releaseResources()
                        latestErrorCallback.value()
                    }

                }, mainExecutor)
        } catch (exception: Exception) {
            Log.e(TAG, "Unable to initialize CameraX.", exception)
            active.set(false)
            releaseResources()
            latestErrorCallback.value()
        }

        onDispose {
            active.set(false)
            releaseResources()
        }
    }

    AndroidView(
        factory = {

            previewView
        },
        modifier =
            modifier
    )
}

private const val TAG =
    "PetVisionCamera"
