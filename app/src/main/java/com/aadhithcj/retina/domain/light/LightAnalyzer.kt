package com.aadhithcj.retina.domain.light

import androidx.camera.core.ImageAnalysis
import androidx.camera.core.ImageProxy
import java.nio.ByteBuffer

class LightAnalyzer(
    private val onResult: (Float, String) -> Unit
) : ImageAnalysis.Analyzer {

    @androidx.annotation.OptIn(androidx.camera.core.ExperimentalGetImage::class)
    override fun analyze(image: ImageProxy) {
        val plane = image.planes[0]
        val buffer = plane.buffer
        val data = toByteArray(buffer)
        val pixelStride = plane.pixelStride
        val rowStride = plane.rowStride
        val rowPadding = rowStride - pixelStride * image.width

        // 1. Calculate Average Luminosity (for Light Level)
        var totalLuma = 0L
        // Sample every 10th pixel for performance
        // Simplification: Using raw buffer traversal assuming typical YUV layout where Y is first plane
        for (i in 0 until data.size step 10) {
             totalLuma += (data[i].toInt() and 0xFF)
        }
        val avgLuma = totalLuma / (data.size / 10).toFloat()

        // 2. Center Color (Approximation)
        // Getting center pixel from Y plane is easy, but getting UV is harder without conversion.
        // For simplicity in this demo, we will skip complex YUV->RGB for center pixel
        // and just return "N/A" for color until YuvToRgbConverter is fully integrated.
        // However, luma is accurate.
        
        onResult(avgLuma, "Color logic pending YUV conv")

        image.close()
    }

    private fun toByteArray(buffer: ByteBuffer): ByteArray {
        buffer.rewind()
        val data = ByteArray(buffer.remaining())
        buffer.get(data)
        return data
    }
}
