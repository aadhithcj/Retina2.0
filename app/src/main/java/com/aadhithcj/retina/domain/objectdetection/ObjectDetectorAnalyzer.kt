package com.aadhithcj.retina.domain.objectdetection

import android.util.Log
import androidx.annotation.OptIn
import androidx.camera.core.ExperimentalGetImage
import androidx.camera.core.ImageAnalysis
import androidx.camera.core.ImageProxy
import com.google.mlkit.vision.common.InputImage
import com.google.mlkit.vision.objects.ObjectDetection
import com.google.mlkit.vision.objects.ObjectDetector
import com.google.mlkit.vision.objects.defaults.ObjectDetectorOptions
import javax.inject.Inject

class ObjectDetectorAnalyzer @Inject constructor(
    private val onObjectDetected: (List<String>) -> Unit
) : ImageAnalysis.Analyzer {

    private val options = ObjectDetectorOptions.Builder()
        .setDetectorMode(ObjectDetectorOptions.STREAM_MODE)
        .enableMultipleObjects()
        .enableClassification()  // Important for "Chair", "Table" etc.
        .build()
    
    private val objectDetector: ObjectDetector = ObjectDetection.getClient(options)
    
    // Throttle for TTS
    private var lastAnnouncedTime = 0L
    private val throttleMs = 2000L // 2 seconds

    @OptIn(ExperimentalGetImage::class)
    override fun analyze(imageProxy: ImageProxy) {
        val mediaImage = imageProxy.image
        if (mediaImage != null) {
            val image = InputImage.fromMediaImage(mediaImage, imageProxy.imageInfo.rotationDegrees)
            
            objectDetector.process(image)
                .addOnSuccessListener { detectedObjects ->
                    val labels = detectedObjects.mapNotNull { it.labels.firstOrNull()?.text }
                    if (labels.isNotEmpty()) {
                        Log.d("ObjectDetector", "Detected: $labels")
                        // Simple throttling logic just for the analyzer callback
                        // Real Logic should be in ViewModel
                        onObjectDetected(labels)
                    }
                }
                .addOnFailureListener { e ->
                    Log.e("ObjectDetector", "Error", e)
                }
                .addOnCompleteListener {
                    imageProxy.close()
                }
        } else {
            imageProxy.close()
        }
    }
}
