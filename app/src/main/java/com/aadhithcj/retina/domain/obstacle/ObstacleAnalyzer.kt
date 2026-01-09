package com.aadhithcj.retina.domain.obstacle

import android.util.Log
import androidx.annotation.OptIn
import androidx.camera.core.ExperimentalGetImage
import androidx.camera.core.ImageAnalysis
import androidx.camera.core.ImageProxy
import com.google.mlkit.vision.common.InputImage
import com.google.mlkit.vision.objects.ObjectDetection
import com.google.mlkit.vision.objects.defaults.ObjectDetectorOptions

class ObstacleAnalyzer(
    private val onWarning: (String) -> Unit
) : ImageAnalysis.Analyzer {

    private val options = ObjectDetectorOptions.Builder()
        .setDetectorMode(ObjectDetectorOptions.STREAM_MODE)
        .enableMultipleObjects()
        .build() // No classification needed, just boxes

    private val detector = ObjectDetection.getClient(options)
    
    // Threshold: if object covers > 30% of screen width/height roughly
    private val sizeThreshold = 0.35f 

    @OptIn(ExperimentalGetImage::class)
    override fun analyze(imageProxy: ImageProxy) {
        val mediaImage = imageProxy.image
        if (mediaImage != null) {
            val image = InputImage.fromMediaImage(mediaImage, imageProxy.imageInfo.rotationDegrees)
            
            val frameWidth = image.width
            val frameHeight = image.height

            detector.process(image)
                .addOnSuccessListener { objects ->
                    var danger = false
                    for (obj in objects) {
                        val box = obj.boundingBox
                        val widthRatio = box.width().toFloat() / frameWidth
                        val heightRatio = box.height().toFloat() / frameHeight
                        
                        // Heuristic: If object is large, it's close
                        if (widthRatio > sizeThreshold || heightRatio > sizeThreshold) {
                            danger = true
                            break
                        }
                    }
                    
                    if (danger) {
                        onWarning("Stop! Obstacle ahead.")
                    }
                }
                .addOnCompleteListener {
                    imageProxy.close()
                }
        } else {
            imageProxy.close()
        }
    }
}
