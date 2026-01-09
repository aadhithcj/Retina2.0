package com.aadhithcj.retina.presentation.obstacle

import android.app.Application
import android.content.Context
import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator
import android.os.VibratorManager
import androidx.lifecycle.AndroidViewModel
import com.aadhithcj.retina.core.tts.TextToSpeechManager
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class ObstacleViewModel @Inject constructor(
    application: Application,
    private val ttsManager: TextToSpeechManager
) : AndroidViewModel(application) {

    private val vibrator = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
        val vibratorManager = application.getSystemService(Context.VIBRATOR_MANAGER_SERVICE) as VibratorManager
        vibratorManager.defaultVibrator
    } else {
        @Suppress("DEPRECATION")
        application.getSystemService(Context.VIBRATOR_SERVICE) as Vibrator
    }

    private var lastAlertTime = 0L

    fun onObstacleDetected(msg: String) {
        val currentTime = System.currentTimeMillis()
        if (currentTime - lastAlertTime > 2000) { // 2 sec throttle
            // Audio
            ttsManager.speak(msg)
            // Haptics
            triggerVibration()
            lastAlertTime = currentTime
        }
    }

    private fun triggerVibration() {
        if (vibrator.hasVibrator()) {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                vibrator.vibrate(VibrationEffect.createOneShot(500, VibrationEffect.DEFAULT_AMPLITUDE))
            } else {
                @Suppress("DEPRECATION")
                vibrator.vibrate(500)
            }
        }
    }
}
