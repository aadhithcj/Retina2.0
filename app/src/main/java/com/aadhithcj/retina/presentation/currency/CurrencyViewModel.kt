package com.aadhithcj.retina.presentation.currency

import androidx.lifecycle.ViewModel
import com.aadhithcj.retina.core.tts.TextToSpeechManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class CurrencyViewModel @Inject constructor(
    private val ttsManager: TextToSpeechManager
) : ViewModel() {

    private val _currencyState = MutableStateFlow("Point at currency note")
    val currencyState = _currencyState.asStateFlow()

    fun onResult(result: String) {
        _currencyState.value = result
        ttsManager.speak(result)
    }
}
