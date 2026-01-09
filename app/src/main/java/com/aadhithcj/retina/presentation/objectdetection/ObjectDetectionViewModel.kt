package com.aadhithcj.retina.presentation.objectdetection

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aadhithcj.retina.core.tts.TextToSpeechManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ObjectDetectionViewModel @Inject constructor(
    private val ttsManager: TextToSpeechManager
) : ViewModel() {

    private var lastAnnouncementTime = 0L
    private val announcementThrottle = 3000L // 3 seconds to avoid spam

    fun onObjectsDetected(labels: List<String>) {
        val currentTime = System.currentTimeMillis()
        if (currentTime - lastAnnouncementTime > announcementThrottle) {
            val text = labels.joinToString(", ")
            if (text.isNotEmpty()) {
                ttsManager.speak("Detected: $text")
                lastAnnouncementTime = currentTime
            }
        }
    }
}
