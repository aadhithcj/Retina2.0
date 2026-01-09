package com.aadhithcj.retina.presentation.light

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.aadhithcj.retina.core.camera.CameraPreview
import com.aadhithcj.retina.core.utils.AppPermissions
import com.aadhithcj.retina.core.utils.RequestPermission
import com.aadhithcj.retina.domain.light.LightAnalyzer

@Composable
fun LightDetectorScreen(
    viewModel: LightViewModel = hiltViewModel()
) {
    val state by viewModel.lightState.collectAsState()

    Box(modifier = Modifier.fillMaxSize()) {
        RequestPermission(
            permission = AppPermissions.CAMERA,
            onPermissionGranted = {
                val analyzer = remember {
                    LightAnalyzer { luma, color ->
                        viewModel.onResult(luma, color)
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
            text = state,
            color = Color.Yellow,
            fontSize = 32.sp,
            modifier = Modifier
                .align(Alignment.Center)
                .background(Color.Black.copy(alpha = 0.6f))
        )
    }
}
