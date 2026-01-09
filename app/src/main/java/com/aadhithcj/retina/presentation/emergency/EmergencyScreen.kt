package com.aadhithcj.retina.presentation.emergency

import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Sos
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.aadhithcj.retina.core.utils.AppPermissions
import com.aadhithcj.retina.core.utils.LocationHelper
import com.aadhithcj.retina.core.utils.RequestPermission
import kotlinx.coroutines.launch

@Composable
fun EmergencyScreen() {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val locationHelper = LocationHelper(context)

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Red)
    ) {
        RequestPermission(
            permission = AppPermissions.ACCESS_FINE_LOCATION,
            onPermissionGranted = {
                // Permission Ready
            },
            onPermissionDenied = {
                Toast.makeText(context, "Location Needed for SOS", Toast.LENGTH_SHORT).show()
            }
        )

        Button(
            onClick = {
                scope.launch {
                    val location = locationHelper.getCurrentLocation()
                    val locString = if (location != null) {
                        "http://maps.google.com/?q=${location.latitude},${location.longitude}"
                    } else {
                        "Unknown Location"
                    }
                    
                    val smsBody = "SOS! I need help. My current location: $locString"
                    val intent = Intent(Intent.ACTION_VIEW).apply {
                        data = Uri.parse("sms:")
                        putExtra("sms_body", smsBody)
                    }
                    context.startActivity(intent)
                }
            },
            shape = CircleShape,
            colors = ButtonDefaults.buttonColors(containerColor = Color.White),
            modifier = Modifier
                .align(Alignment.Center)
                .size(250.dp)
        ) {
            Icon(
                imageVector = Icons.Default.Sos,
                contentDescription = "Send SOS",
                tint = Color.Red,
                modifier = Modifier.size(100.dp)
            )
        }
        
        Text(
            text = "Double Tap to Send Distress Signal",
            color = Color.White,
            fontSize = 20.sp,
            modifier = Modifier.align(Alignment.BottomCenter).padding(32.dp)
        )
    }
}
