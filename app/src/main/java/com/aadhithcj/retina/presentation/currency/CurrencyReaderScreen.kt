package com.aadhithcj.retina.presentation.currency

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.aadhithcj.retina.core.camera.CameraPreview
import com.aadhithcj.retina.core.utils.AppPermissions
import com.aadhithcj.retina.core.utils.RequestPermission
import com.aadhithcj.retina.domain.currency.CurrencyClassifierAnalyzer

@Composable
fun CurrencyReaderScreen(
    viewModel: CurrencyViewModel = hiltViewModel()
) {
    val state by viewModel.currencyState.collectAsState()
    val context = LocalContext.current

    Box(modifier = Modifier.fillMaxSize()) {
        RequestPermission(
            permission = AppPermissions.CAMERA,
            onPermissionGranted = {
                val analyzer = remember {
                    CurrencyClassifierAnalyzer(context) { result ->
                        viewModel.onResult(result)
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
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(32.dp)
                .background(Color.Black.copy(alpha = 0.7f))
        )
        
        Text(
            text = "Model: currency_classifier.tflite required",
            color = Color.White,
            modifier = Modifier.align(Alignment.TopCenter).padding(8.dp)
        )
    }
}
