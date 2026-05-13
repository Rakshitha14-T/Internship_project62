package com.mindmatrix.feature.camera.provider

import android.content.Context
import android.net.Uri
import androidx.core.content.FileProvider
import java.io.File

class ComposeFileProvider : FileProvider() {
    companion object {
        fun getImageUri(context: Context): Uri {
            val dir = File(context.cacheDir, "camera_images").also { it.mkdirs() }
            val file = File(dir, "captured_${System.currentTimeMillis()}.jpg")
            return getUriForFile(
                context,
                "${context.packageName}.fileprovider",
                file
            )
        }
    }
}
