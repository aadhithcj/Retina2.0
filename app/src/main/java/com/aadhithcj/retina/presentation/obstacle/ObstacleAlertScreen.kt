package com.aadhithcj.retina.presentation.obstacle

import androidx.compose.foundation.background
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
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.aadhithcj.retina.core.camera.CameraPreview
import com.aadhithcj.retina.core.utils.AppPermissions
import com.aadhithcj.retina.core.utils.RequestPermission
import com.aadhithcj.retina.domain.obstacle.ObstacleAnalyzer

@Composable
fun ObstacleAlertScreen(
    viewModel: ObstacleViewModel = hiltViewModel()
) {
    Box(modifier = Modifier.fillMaxSize()) {
        RequestPermission(
            permission = AppPermissions.CAMERA,
            onPermissionGranted = {
                val analyzer = remember {
                    ObstacleAnalyzer { msg ->
                        viewModel.onObstacleDetected(msg)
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
            text = "Obstacle Detection Active\nWalk Slowly",
            color = Color.Red,
            fontSize = 24.sp,
            modifier = Modifier
                .align(Alignment.Center)
                .background(Color.Black.copy(alpha = 0.5f))
                .padding(16.dp)
        )
    }
}
