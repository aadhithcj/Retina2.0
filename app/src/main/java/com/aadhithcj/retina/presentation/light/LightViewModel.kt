package com.aadhithcj.retina.presentation.light

import androidx.lifecycle.ViewModel
import com.aadhithcj.retina.core.tts.TextToSpeechManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class LightViewModel @Inject constructor(
    private val ttsManager: TextToSpeechManager
) : ViewModel() {

    private val _lightState = MutableStateFlow("Analyzing...")
    val lightState = _lightState.asStateFlow()

    private var lastAnnouncement = 0L

    fun onResult(luma: Float, color: String) {
        val brightness = when {
            luma < 50 -> "Very Dark"
            luma < 100 -> "Dark"
            luma < 180 -> "Moderate Light"
            else -> "Bright"
        }
        
        _lightState.value = "Brightness: $brightness\nLuma: ${luma.toInt()}"

        val currentTime = System.currentTimeMillis()
        if (currentTime - lastAnnouncement > 3000) {
            ttsManager.speak(brightness)
            lastAnnouncement = currentTime
        }
    }
}
