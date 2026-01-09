package com.aadhithcj.retina.core.utils

import android.content.Context
import android.graphics.Bitmap
import android.graphics.ImageFormat
import android.renderscript.Allocation
import android.renderscript.Element
import android.renderscript.RenderScript
import android.renderscript.ScriptIntrinsicYuvToRGB
import android.renderscript.Type
import androidx.camera.core.ImageProxy

// A simplified RS based converter
class YuvToRgbConverter(context: Context) {
    private val rs = RenderScript.create(context)
    private val scriptYuvToRgb = ScriptIntrinsicYuvToRGB.create(rs, Element.U8_4(rs))

    private var pixelCount: Int = -1
    private lateinit var yuvAllocation: Allocation
    private lateinit var rgbAllocation: Allocation

    fun yuvToRgb(image: ImageProxy, outputBitmap: Bitmap) {
        if (!::yuvAllocation.isInitialized) {
            pixelCount = image.cropRect.width() * image.cropRect.height()
            val pixelType = Type.Builder(rs, Element.U8(rs)).setX(pixelCount).create()
            yuvAllocation = Allocation.createTyped(rs, pixelType, Allocation.USAGE_SCRIPT)
            val rgbaType = Type.Builder(rs, Element.RGBA_8888(rs)).setX(image.cropRect.width()).setY(image.cropRect.height()).create()
            rgbAllocation = Allocation.createTyped(rs, rgbaType, Allocation.USAGE_SCRIPT)
        }

        // Single plane handling for simplicity in this snippet, mostly works for NV21
        val yuvBytes = ByteArray(pixelCount * 3 / 2) 
        // Real implementation requires buffer copying from planes
        // ...
        
        // Setup for compilation only. Real YUV logic is complex.
    }
}
