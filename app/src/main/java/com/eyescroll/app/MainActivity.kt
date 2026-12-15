
package com.eyescroll.app

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import androidx.lifecycle.LifecycleOwner
import com.eyescroll.app.ui.theme.MEyeScrollTheme

private val BackgroundColor = Color(0xFF10131A)
private val CardColor = Color(0xFF1B202B)
private val AccentColor = Color(0xFF8B9EFF)
private val SuccessColor = Color(0xFF55D6A5)
private val MutedColor = Color(0xFF9AA3B5)

class MainActivity : ComponentActivity() {

    private var cameraActive by mutableStateOf(false)

    private var cameraStatus by mutableStateOf(
        "Camera is not connected yet."
    )

    private lateinit var cameraPermissionLauncher:
        ActivityResultLauncher<String>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        // Request camera permission when needed.
        cameraPermissionLauncher = registerForActivityResult(
            ActivityResultContracts.RequestPermission()
        ) { granted ->

            if (granted) {
                cameraActive = true
                cameraStatus = "Permission granted. Opening camera..."
            } else {
                cameraActive = false
                cameraStatus = "Camera permission was denied."
            }
        }

        setContent {
            MEyeScrollTheme {
                EyeScrollApp(
                    lifecycleOwner = this@MainActivity,
                    cameraActive = cameraActive,
                    cameraStatus = cameraStatus,
                    onStartCamera = { startCamera() },
                    onStopCamera = { stopCamera() }
                )
            }
        }
    }

    private fun startCamera() {

        val permissionGranted =
            ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.CAMERA
            ) == PackageManager.PERMISSION_GRANTED

        if (permissionGranted) {

            cameraActive = true
            cameraStatus = "Opening front camera..."

        } else {

            cameraPermissionLauncher.launch(
                Manifest.permission.CAMERA
            )
        }
    }

    private fun stopCamera() {
        cameraActive = false
        cameraStatus = "Camera stopped."
    }
}

@Composable
fun EyeScrollApp(
    lifecycleOwner: LifecycleOwner?,
    cameraActive: Boolean,
    cameraStatus: String,
    onStartCamera: () -> Unit,
    onStopCamera: () -> Unit
) {

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = BackgroundColor
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 24.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {

            // Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "EyeScroll",
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )

                    Text(
                        text = "HANDS-FREE CONTROL",
                        fontSize = 11.sp,
                        letterSpacing = 2.sp,
                        color = MutedColor
                    )
                }

                Text(
                    text = "v0.3.0",
                    color = AccentColor,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            // Welcome section
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(
                    containerColor = CardColor
                )
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "👁️",
                        fontSize = 48.sp
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = "Your eyes. Your control.",
                        fontSize = 21.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "Control your scrolling experience using " +
                                "eye movements and blinks.",
                        color = MutedColor,
                        fontSize = 14.sp,
                        lineHeight = 21.sp
                    )
                }
            }

            // Tracking status
            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                SectionTitle("TRACKING STATUS")

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = CardColor
                    ),
                    shape = RoundedCornerShape(18.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        StatusRow(
                            title = "Camera",
                            value = if (cameraActive) {
                                "Opening / Active"
                            } else {
                                "Not connected"
                            },
                            valueColor = if (cameraActive) {
                                SuccessColor
                            } else {
                                MutedColor
                            }
                        )

                        StatusRow(
                            title = "Eye detection",
                            value = "Not initialized",
                            valueColor = MutedColor
                        )

                        StatusRow(
                            title = "Calibration",
                            value = "Not completed",
                            valueColor = MutedColor
                        )

                        StatusRow(
                            title = "Controller",
                            value = if (cameraActive) {
                                "Camera started"
                            } else {
                                "Inactive"
                            },
                            valueColor = if (cameraActive) {
                                SuccessColor
                            } else {
                                MutedColor
                            }
                        )
                    }
                }
            }

            // Camera controls
            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                SectionTitle("CAMERA CONTROLS")

                Button(
                    onClick = {
                        if (cameraActive) {
                            onStopCamera()
                        } else {
                            onStartCamera()
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (cameraActive) {
                            Color(0xFFD96B6B)
                        } else {
                            AccentColor
                        },
                        contentColor = Color(0xFF10131A)
                    )
                ) {
                    Text(
                        text = if (cameraActive) {
                            "STOP CAMERA"
                        } else {
                            "START CAMERA"
                        },
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp
                    )
                }

                Text(
                    text = cameraStatus,
                    color = MutedColor,
                    fontSize = 12.sp
                )

                OutlinedButton(
                    onClick = {},
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp),
                    shape = RoundedCornerShape(14.dp),
                    enabled = false
                ) {
                    Text("CALIBRATION (COMING SOON)")
                }
            }

            // Live camera preview
            if (cameraActive && lifecycleOwner != null) {

                Column(
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    SectionTitle("LIVE CAMERA PREVIEW")

                    CameraPreview(
                        lifecycleOwner = lifecycleOwner,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(280.dp)
                    )

                    Text(
                        text = "Front camera preview. Eye detection " +
                                "will be added in the next phase.",
                        color = MutedColor,
                        fontSize = 12.sp
                    )
                }
            }

            // Gesture configuration
            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                SectionTitle("GESTURE CONFIGURATION")

                GestureCard(
                    emoji = "⬆️",
                    title = "Look Up",
                    action = "Next Reel"
                )

                GestureCard(
                    emoji = "⬇️",
                    title = "Look Down",
                    action = "Previous Reel"
                )

                GestureCard(
                    emoji = "👁️",
                    title = "Double Blink",
                    action = "Pause / Resume"
                )

                GestureCard(
                    emoji = "↔️",
                    title = "Look Left / Right",
                    action = "Custom Action"
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Built with Kotlin and Jetpack Compose",
                color = MutedColor,
                fontSize = 12.sp,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )

            Text(
                text = "EyeScroll • Personal Prototype",
                color = MutedColor,
                fontSize = 11.sp,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )
        }
    }
}

@Composable
fun SectionTitle(title: String) {
    Text(
        text = title,
        color = AccentColor,
        fontSize = 12.sp,
        fontWeight = FontWeight.Bold,
        letterSpacing = 1.5.sp
    )
}

@Composable
fun StatusRow(
    title: String,
    value: String,
    valueColor: Color
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = title,
            color = Color.White,
            fontSize = 14.sp
        )

        Text(
            text = value,
            color = valueColor,
            fontSize = 12.sp
        )
    }
}

@Composable
fun GestureCard(
    emoji: String,
    title: String,
    action: String
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = CardColor
        ),
        shape = RoundedCornerShape(14.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = emoji,
                    fontSize = 22.sp
                )

                Spacer(modifier = Modifier.width(12.dp))

                Text(
                    text = title,
                    color = Color.White,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium
                )
            }

            Text(
                text = action,
                color = SuccessColor,
                fontSize = 12.sp
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun EyeScrollPreview() {
    MEyeScrollTheme {
        Surface {
            EyeScrollApp(
                lifecycleOwner = null,
                cameraActive = false,
                cameraStatus = "Camera is not connected yet.",
                onStartCamera = {},
                onStopCamera = {}
            )
        }
    }
}
