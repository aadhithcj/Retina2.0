package com.aadhithcj.retina.di

import com.google.ai.client.generativeai.GenerativeModel
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object GeminiModule {

    @Provides
    @Singleton
    fun provideGenerativeModel(): GenerativeModel {
        // TODO: Move API KEY to BuildConfig or local.properties
        return GenerativeModel(
            modelName = "gemini-1.5-flash",
            // Placeholder API Key. User MUST replace this.
            apiKey = "AIzaSyDAHBYpmaMYH9TItffwv_KqmYOEVWwdqpU"
        )
    }
}
