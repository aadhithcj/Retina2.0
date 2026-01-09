package com.aadhithcj.retina.presentation.textreader

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aadhithcj.retina.core.tts.TextToSpeechManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class TextReaderViewModel @Inject constructor(
    private val ttsManager: TextToSpeechManager
) : ViewModel() {

    private val _scanText = MutableStateFlow("Point camera at text")
    val scanText = _scanText.asStateFlow()

    private var isReading = false

    fun onTextDetected(text: String) {
        // Update UI preview
        _scanText.value = text
    }

    fun onScreenTapped() {
        val textToRead = _scanText.value
        if (textToRead.isNotBlank() && !isReading) {
            isReading = true
            ttsManager.speak(textToRead)
            // Reset reading state after a delay or let TTS finish (simplified here)
            // In a robust app, we'd listen to UtteranceId
            isReading = false 
        } else {
            ttsManager.stop()
            isReading = false
        }
    }
}
