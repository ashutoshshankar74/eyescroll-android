
package com.eyescroll.app

import android.content.Context
import androidx.camera.core.CameraSelector
import androidx.camera.core.Preview
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.view.PreviewView
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.viewinterop.AndroidView
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.lifecycle.LifecycleOwner
import androidx.core.content.ContextCompat

@Composable
fun CameraPreview(
    lifecycleOwner: LifecycleOwner,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current

    var cameraError by remember {
        mutableStateOf<String?>(null)
    }

    // Create the camera preview view.
    val previewView = remember(context) {
        PreviewView(context).apply {
            scaleType = PreviewView.ScaleType.FILL_CENTER
            implementationMode =
                PreviewView.ImplementationMode.COMPATIBLE
        }
    }

    // Start the camera when this composable enters the screen.
    DisposableEffect(lifecycleOwner, previewView) {

        var isDisposed = false
        var cameraProvider: ProcessCameraProvider? = null

        val cameraProviderFuture =
            ProcessCameraProvider.getInstance(context)

        cameraProviderFuture.addListener({

            if (!isDisposed) {
                try {
                    val provider = cameraProviderFuture.get()
                    cameraProvider = provider

                    // Configure the preview.
                    val preview = Preview.Builder()
                        .build()
                        .also {
                            it.setSurfaceProvider(
                                previewView.surfaceProvider
                            )
                        }

                    // Remove previous camera use cases.
                    provider.unbindAll()

                    // Open the front camera.
                    provider.bindToLifecycle(
                        lifecycleOwner,
                        CameraSelector.DEFAULT_FRONT_CAMERA,
                        preview
                    )

                    cameraError = null

                } catch (exception: Exception) {
                    cameraError =
                        exception.localizedMessage
                            ?: "Unable to start front camera."
                }
            }

        }, ContextCompat.getMainExecutor(context))

        // Stop the camera when the preview is removed.
        onDispose {
            isDisposed = true
            cameraProvider?.unbindAll()
        }
    }

    // Display the camera preview or an error.
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(18.dp))
            .background(Color.Black),
        contentAlignment = Alignment.Center
    ) {
        if (cameraError == null) {

            AndroidView(
                factory = { previewView },
                modifier = Modifier.fillMaxSize()
            )

        } else {

            Text(
                text = "Camera error:\n$cameraError",
                color = Color.White
            )
        }
    }
}
