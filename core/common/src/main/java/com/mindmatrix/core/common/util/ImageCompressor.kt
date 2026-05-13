package com.mindmatrix.core.common.util

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import java.io.ByteArrayOutputStream
import java.io.File
import java.io.FileOutputStream

object ImageCompressor {

    private const val MAX_WIDTH = 1024
    private const val MAX_HEIGHT = 1024
    private const val QUALITY = 80

    /**
     * Compresses a Uri-sourced image and writes it to a temp file.
     * Returns the temp file's Uri or null on failure.
     */
    fun compressImage(context: Context, sourceUri: Uri): Uri? {
        return try {
            val inputStream = context.contentResolver.openInputStream(sourceUri) ?: return null
            val original = BitmapFactory.decodeStream(inputStream)
            inputStream.close()

            val scaled = scaleBitmap(original)

            val outputStream = ByteArrayOutputStream()
            scaled.compress(Bitmap.CompressFormat.JPEG, QUALITY, outputStream)

            val tempFile = File(context.cacheDir, "compressed_${System.currentTimeMillis()}.jpg")
            FileOutputStream(tempFile).use { it.write(outputStream.toByteArray()) }
            Uri.fromFile(tempFile)
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    private fun scaleBitmap(bitmap: Bitmap): Bitmap {
        val width  = bitmap.width
        val height = bitmap.height
        val ratioBitmap = width.toFloat() / height.toFloat()
        val ratioMax    = MAX_WIDTH.toFloat() / MAX_HEIGHT.toFloat()

        var finalWidth = MAX_WIDTH
        var finalHeight = MAX_HEIGHT
        if (ratioMax > ratioBitmap) finalWidth  = (MAX_HEIGHT * ratioBitmap).toInt()
        else                        finalHeight = (MAX_WIDTH / ratioBitmap).toInt()

        return Bitmap.createScaledBitmap(bitmap, finalWidth, finalHeight, true)
    }
}
