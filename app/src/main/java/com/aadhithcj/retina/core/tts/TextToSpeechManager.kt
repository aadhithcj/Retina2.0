package com.aadhithcj.retina.core.tts

import android.content.Context
import android.speech.tts.TextToSpeech
import android.util.Log
import dagger.hilt.android.qualifiers.ApplicationContext
import java.util.Locale
import javax.inject.Inject
import javax.inject.Singleton

interface TextToSpeechManager {
    fun speak(text: String, queueMode: Int = TextToSpeech.QUEUE_FLUSH)
    fun stop()
    fun shutdown()
}

@Singleton
class TextToSpeechManagerImpl @Inject constructor(
    @ApplicationContext context: Context
) : TextToSpeechManager, TextToSpeech.OnInitListener {

    private var tts: TextToSpeech? = null
    private var isInitialized = false

    init {
        tts = TextToSpeech(context, this)
    }

    override fun onInit(status: Int) {
        if (status == TextToSpeech.SUCCESS) {
            val result = tts?.setLanguage(Locale.US)
            if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
                Log.e("TTS", "Language not supported")
            } else {
                isInitialized = true
            }
        } else {
            Log.e("TTS", "Initialization failed")
        }
    }

    override fun speak(text: String, queueMode: Int) {
        if (isInitialized) {
            tts?.speak(text, queueMode, null, null)
        } else {
            Log.w("TTS", "TTS not initialized yet")
        }
    }

    override fun stop() {
        tts?.stop()
    }

    override fun shutdown() {
        tts?.shutdown()
    }
}
