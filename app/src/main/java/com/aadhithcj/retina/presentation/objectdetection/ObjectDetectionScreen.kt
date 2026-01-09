package com.aadhithcj.retina.presentation.objectdetection

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.aadhithcj.retina.core.camera.CameraPreview
import com.aadhithcj.retina.core.utils.AppPermissions
import com.aadhithcj.retina.core.utils.RequestPermission
import com.aadhithcj.retina.domain.objectdetection.ObjectDetectorAnalyzer

@Composable
fun ObjectDetectionScreen(
    viewModel: ObjectDetectionViewModel = hiltViewModel()
) {
    Box(modifier = Modifier.fillMaxSize()) {
        RequestPermission(
            permission = AppPermissions.CAMERA,
            onPermissionGranted = {
                val analyzer = remember {
                    ObjectDetectorAnalyzer { labels ->
                        viewModel.onObjectsDetected(labels)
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
        
        Text(
            text = "Object Detection Active",
            color = Color.Yellow,
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(32.dp)
        )
    }
}
