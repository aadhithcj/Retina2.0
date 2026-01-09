package com.aadhithcj.retina.presentation.scene

import android.graphics.Bitmap
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aadhithcj.retina.core.tts.TextToSpeechManager
import com.google.ai.client.generativeai.GenerativeModel
import com.google.ai.client.generativeai.type.content
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SceneDescriptionViewModel @Inject constructor(
    private val generativeModel: GenerativeModel,
    private val ttsManager: TextToSpeechManager
) : ViewModel() {

    private val _uiState = MutableStateFlow<SceneUiState>(SceneUiState.Idle)
    val uiState = _uiState.asStateFlow()

    fun describeImage(bitmap: Bitmap) {
        viewModelScope.launch(Dispatchers.IO) {
            _uiState.value = SceneUiState.Loading
            ttsManager.speak("Analyzing scene...")
            
            try {
                // Resize if too large to save bandwidth
                val scaledBitmap = Bitmap.createScaledBitmap(bitmap, 512, 512, false)
                
                val inputContent = content {
                    image(scaledBitmap)
                    text("Describe this scene for a visually impaired person. Be concise but descriptive.")
                }

                val response = generativeModel.generateContent(inputContent)
                val text = response.text ?: "Could not describe scene"
                
                _uiState.value = SceneUiState.Success(text)
                ttsManager.speak(text)
                
            } catch (e: Exception) {
                e.printStackTrace()
                _uiState.value = SceneUiState.Error(e.message ?: "Unknown Error")
                ttsManager.speak("Error analyzing scene")
            }
        }
    }
}

sealed class SceneUiState {
    data object Idle : SceneUiState()
    data object Loading : SceneUiState()
    data class Success(val description: String) : SceneUiState()
    data class Error(val message: String) : SceneUiState()
}
