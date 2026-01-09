package com.aadhithcj.retina.di

import com.aadhithcj.retina.core.tts.TextToSpeechManager
import com.aadhithcj.retina.core.tts.TextToSpeechManagerImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class AppModule {

    @Binds
    @Singleton
    abstract fun bindTextToSpeechManager(
        textToSpeechManagerImpl: TextToSpeechManagerImpl
    ): TextToSpeechManager
}
