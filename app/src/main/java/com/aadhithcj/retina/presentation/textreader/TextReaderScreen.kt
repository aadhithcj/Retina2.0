package com.aadhithcj.retina.presentation.textreader

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.aadhithcj.retina.core.camera.CameraPreview
import com.aadhithcj.retina.core.utils.AppPermissions
import com.aadhithcj.retina.core.utils.RequestPermission
import com.aadhithcj.retina.domain.textrecognition\TextRecognitionAnalyzer

@Composable
fun TextReaderScreen(
    viewModel: TextReaderViewModel = hiltViewModel()
) {
    val detectedText by viewModel.scanText.collectAsState()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .clickable { viewModel.onScreenTapped() } // Tap anywhere to read
    ) {
        RequestPermission(
            permission = AppPermissions.CAMERA,
            onPermissionGranted = {
                val analyzer = remember {
                    TextRecognitionAnalyzer { text ->
                        viewModel.onTextDetected(text)
                    }
                }
                CameraPreview(
                    analyzer = analyzer,
                    modifier = Modifier.fillMaxSize()
                )
            },
            onPermissionDenied = {
                Text(
                    text = "Camera Permission Required",
                    color = Color.Red,
                    modifier = Modifier.align(Alignment.Center)
                )
            }
        )

        // Text Overlay
        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .background(Color.Black.copy(alpha = 0.8f))
                .padding(16.dp)
        ) {
            Text(
                text = "Detected Text (Tap to Read):",
                color = Color.Yellow,
                fontSize = 14.sp
            )
            Text(
                text = detectedText,
                color = Color.White,
                fontSize = 18.sp,
                maxLines = 4,
                modifier = Modifier.padding(top = 8.dp)
            )
        }
    }
}
