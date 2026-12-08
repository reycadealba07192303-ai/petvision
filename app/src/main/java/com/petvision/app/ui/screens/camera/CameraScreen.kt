package com.petvision.app.ui.screens.camera

import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.material3.Surface
import com.petvision.app.ui.components.ClayDefaults
import com.petvision.app.ui.components.ClayDepth
import com.petvision.app.ui.components.clay
import androidx.compose.foundation.selection.selectable
import androidx.compose.ui.semantics.Role
import com.petvision.app.ui.components.ClayButton
import android.Manifest
import android.content.pm.PackageManager
import android.graphics.Bitmap
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.TextButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.petvision.app.R
import com.petvision.app.camera.CameraPreview
import com.petvision.app.data.model.PetType
import com.petvision.app.domain.vision.CatVisionSimulator
import com.petvision.app.domain.vision.DogVisionSimulator
import com.petvision.app.domain.vision.VisionSimulator
import java.util.concurrent.atomic.AtomicLong

private enum class CameraViewMode {
    HUMAN,
    PET
}

@Composable
fun CameraScreen(
    petType: PetType,
    onBack: () -> Unit,
    onOpenVisionInfo: () -> Unit
) {

    val context =
        LocalContext.current

    val lifecycleOwner =
        LocalLifecycleOwner.current

    var cameraPermissionGranted by remember {

        mutableStateOf(
            ContextCompat.checkSelfPermission(
                context,
                Manifest.permission.CAMERA
            ) ==
                    PackageManager.PERMISSION_GRANTED
        )
    }

    val permissionLauncher =
        rememberLauncherForActivityResult(
            contract =
                ActivityResultContracts.RequestPermission()
        ) { granted ->

            cameraPermissionGranted =
                granted
        }

    val visionSimulator: VisionSimulator? =
        remember(
            petType
        ) {

            when (petType) {

                PetType.DOG ->
                    DogVisionSimulator()

                PetType.CAT ->
                    CatVisionSimulator()

                PetType.RABBIT,
                PetType.HAMSTER ->
                    null
            }
        }

    var viewMode by remember {
        mutableStateOf(
            CameraViewMode.PET
        )
    }

    var cameraFailed by remember(petType) { mutableStateOf(false) }
    val frameGeneration = remember(petType) { AtomicLong(0L) }

    var processedBitmap by remember(petType) {
        mutableStateOf<Bitmap?>(
            null
        )
    }

    var processingTimeMs by remember {
        mutableLongStateOf(
            0L
        )
    }

    var averageProcessingTimeMs by remember {
        mutableLongStateOf(
            0L
        )
    }

    // The intro screen (photo + sliding card) comes first; the camera and its
    // permission request only start after Get Started.
    var introDone by rememberSaveable(petType) { mutableStateOf(false) }

    // Controls fade in once the camera screen is shown.
    var showCameraControls by remember(petType) { mutableStateOf(false) }
    LaunchedEffect(petType, introDone) { if (introDone) showCameraControls = true }

    if (!introDone) {

        CameraIntroScreen(
            petType = petType,
            onBack = onBack,
            onGetStarted = { introDone = true }
        )

        return
    }

    if (!cameraPermissionGranted) {

        CameraPermissionContent(
            petType =
                petType,
            onBack =
                onBack,
            onRequestPermission = {

                permissionLauncher.launch(
                    Manifest.permission.CAMERA
                )
            }
        )

        return
    }

    if (visionSimulator == null) {

        UnsupportedPetCameraContent(
            petType =
                petType,
            onBack =
                onBack
        )

        return
    }

    Box(
        modifier =
            Modifier
                .fillMaxSize()
                .background(
                    Color.Black
                )
    ) {

        if (!cameraFailed) {
            CameraPreview(
                lifecycleOwner =
                    lifecycleOwner,
                visionSimulator =
                    visionSimulator,
                analysisEnabled =
                    viewMode ==
                            CameraViewMode.PET,
                frameGeneration = { frameGeneration.get() },
                onFrameProcessed = { bitmap,
                                     currentTime,
                                     averageTime ->

                    // The click updates mode immediately, before Preview recomposes.
                    if (viewMode != CameraViewMode.PET) return@CameraPreview

                    processedBitmap =
                        bitmap

                    processingTimeMs =
                        currentTime

                    averageProcessingTimeMs =
                        averageTime
                },
                onCameraError = {
                    processedBitmap = null
                    cameraFailed = true
                },
                modifier =
                    Modifier.fillMaxSize()
            )
        }

        if (
            viewMode ==
            CameraViewMode.PET &&
            processedBitmap != null
        ) {

            Image(
                bitmap =
                    processedBitmap!!
                        .asImageBitmap(),
                contentDescription =
                    "${petType.displayName} vision approximation",
                modifier =
                    Modifier.fillMaxSize(),
                contentScale =
                    ContentScale.Crop
            )
        }

        /*
         * A subtle gradient-like dark overlay isn't required here.
         * Instead, floating translucent surfaces keep the preview
         * visible while preserving readability.
         */

        AnimatedVisibility(
            visible = showCameraControls,
            enter = fadeIn(tween(300)),
            exit = fadeOut(tween(150)),
            modifier =
                Modifier
                    .align(
                        Alignment.TopCenter
                    )
                    .padding(
                        horizontal = 16.dp,
                        vertical = 14.dp
                    )
        ) {

            CameraTopBar(
                petType =
                    petType,
                onInfo = onOpenVisionInfo
            )
        }

        AnimatedVisibility(
            visible = showCameraControls,
            enter = fadeIn(tween(300, delayMillis = 150)),
            exit = fadeOut(tween(150)),
            modifier =
                Modifier
                    .align(
                        Alignment.BottomCenter
                    )
                    .padding(
                        horizontal = 16.dp,
                        vertical = 18.dp
                    )
        ) {

            CameraBottomPanel(
                petType =
                    petType,
                selectedMode =
                    viewMode,
                onModeSelected = { mode ->
                    if (mode != viewMode) {
                        frameGeneration.incrementAndGet()
                        processedBitmap = null
                        viewMode = mode
                    }
                }
            )
        }

        if (cameraFailed) {
            AlertDialog(
                onDismissRequest = onBack,
                title = { Text("Camera unavailable") },
                text = { Text("Unable to start the camera. Please try again or go back.") },
                confirmButton = {
                    TextButton(onClick = { cameraFailed = false }) { Text("Try Again") }
                },
                dismissButton = {
                    TextButton(onClick = onBack) { Text("Back") }
                }
            )
        }
    }
}

@Composable
private fun CameraTopBar(
    petType: PetType,
    onInfo: () -> Unit,
    modifier: Modifier = Modifier
) {

    Box(
        modifier =
            modifier
                .fillMaxWidth()
    ) {

        Text(
            text = "${petType.displayName} Vision",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            color = Color.White,
            modifier = Modifier.align(Alignment.Center)
        )

        Box(
            modifier =
                Modifier
                    .align(Alignment.CenterEnd)
                    .size(44.dp)
                    .clay(shape = CircleShape, color = Color.White, depth = ClayDepth.Soft)
                    .clickable(
                        onClickLabel = "Vision information",
                        role = Role.Button,
                        onClick = onInfo
                    ),
            contentAlignment = Alignment.Center
        ) {

            Text(
                text = "i",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF135496)
            )
        }
    }
}

@Composable
private fun CameraBottomPanel(
    petType: PetType,
    selectedMode: CameraViewMode,
    onModeSelected: (CameraViewMode) -> Unit,
    modifier: Modifier = Modifier
) {

    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(30.dp),
        color = Color.Black.copy(alpha = 0.30f)
    ) {

        Row(
            modifier = Modifier.padding(6.dp),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {

            CameraModeSegment(
                title = "Human",
                selected = selectedMode == CameraViewMode.HUMAN,
                onClick = { onModeSelected(CameraViewMode.HUMAN) }
            )

            CameraModeSegment(
                title = petType.displayName,
                selected = selectedMode == CameraViewMode.PET,
                onClick = { onModeSelected(CameraViewMode.PET) }
            )
        }
    }
}

private val CameraToggleSelected = Color(0xFF42603F)
private val CameraToggleUnselectedText = Color(0xFF2E3A2E)

@Composable
private fun CameraModeSegment(
    title: String,
    selected: Boolean,
    onClick: () -> Unit
) {

    Box(
        modifier =
            Modifier
                .clay(
                    shape = ClayDefaults.PillShape,
                    color = if (selected) CameraToggleSelected else Color.White,
                    depth = if (selected) ClayDepth.Soft else ClayDepth.Pressed
                )
                .selectable(
                    selected = selected,
                    role = Role.Tab,
                    onClick = onClick
                )
    ) {

        Text(
            text = title,
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.Bold,
            color = if (selected) Color.White else CameraToggleUnselectedText,
            modifier = Modifier.padding(horizontal = 28.dp, vertical = 11.dp)
        )
    }
}

@Composable
private fun CameraPermissionContent(
    petType: PetType,
    onBack: () -> Unit,
    onRequestPermission: () -> Unit
) {

    Column(
        modifier =
            Modifier
                .fillMaxSize()
                .padding(
                    horizontal = 24.dp
                ),
        horizontalAlignment =
            Alignment.CenterHorizontally,
        verticalArrangement =
            Arrangement.Center
    ) {

        Text(
            text =
                "📷",
            style =
                MaterialTheme
                    .typography
                    .displayLarge
        )

        Spacer(
            modifier =
                Modifier.height(
                    18.dp
                )
        )

        Text(
            text =
                "Camera Access Needed",
            style =
                MaterialTheme
                    .typography
                    .headlineSmall,
            fontWeight =
                FontWeight.Bold,
            textAlign =
                TextAlign.Center
        )

        Text(
            text =
                "Pet Vision needs camera access to display the ${petType.displayName.lowercase()} vision simulation in real time.",
            style =
                MaterialTheme
                    .typography
                    .bodyLarge,
            color =
                MaterialTheme
                    .colorScheme
                    .onSurfaceVariant,
            textAlign =
                TextAlign.Center,
            modifier =
                Modifier.padding(
                    top = 8.dp,
                    bottom = 24.dp
                )
        )

        ClayButton(
            onClick =
                onRequestPermission,
            modifier =
                Modifier.fillMaxWidth(),
            shape =
                RoundedCornerShape(
                    16.dp
                )
        ) {

            Text(
                text =
                    "Allow Camera Access",
                fontWeight =
                    FontWeight.Bold,
                modifier =
                    Modifier.padding(
                        vertical = 4.dp
                    )
            )
        }

        Spacer(
            modifier =
                Modifier.height(
                    10.dp
                )
        )

        ClayButton(
            onClick =
                onBack,
            modifier =
                Modifier.fillMaxWidth(),
            shape =
                RoundedCornerShape(
                    16.dp
                ),
            containerColor =
                Color.White,
            contentColor =
                Color(0xFF135496)
        ) {

            Text(
                text =
                    "Back",
                style =
                    MaterialTheme
                        .typography
                        .labelLarge,
                textAlign =
                    TextAlign.Center
            )
        }
    }
}

@Composable
private fun UnsupportedPetCameraContent(
    petType: PetType,
    onBack: () -> Unit
) {

    Column(
        modifier =
            Modifier
                .fillMaxSize()
                .padding(
                    24.dp
                ),
        horizontalAlignment =
            Alignment.CenterHorizontally,
        verticalArrangement =
            Arrangement.Center
    ) {

        Text(
            text =
                petType.emoji,
            style =
                MaterialTheme
                    .typography
                    .displayLarge
        )

        Spacer(
            modifier =
                Modifier.height(
                    14.dp
                )
        )

        Text(
            text =
                "${petType.displayName} Vision Coming Soon",
            style =
                MaterialTheme
                    .typography
                    .headlineSmall,
            fontWeight =
                FontWeight.Bold,
            textAlign =
                TextAlign.Center
        )

        Text(
            text =
                "A research-supported vision model has not yet been implemented for this pet.",
            style =
                MaterialTheme
                    .typography
                    .bodyLarge,
            color =
                MaterialTheme
                    .colorScheme
                    .onSurfaceVariant,
            textAlign =
                TextAlign.Center,
            modifier =
                Modifier.padding(
                    top = 8.dp,
                    bottom = 22.dp
                )
        )

        ClayButton(
            onClick =
                onBack
        ) {

            Text(
                text =
                    "Choose Another Pet"
            )
        }
    }
}
