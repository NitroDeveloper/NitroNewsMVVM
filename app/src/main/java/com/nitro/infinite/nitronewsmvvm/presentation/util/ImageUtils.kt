package com.nitro.infinite.nitronewsmvvm.presentation.util

import android.content.Context
import android.net.Uri
import androidx.core.content.FileProvider
import java.io.File
import java.io.FileOutputStream

private fun createTempImageFile(context: Context): File {
    return File(context.cacheDir, "temp_${System.currentTimeMillis()}.jpg")
}

fun copyUriToCache(context: Context, uri: Uri): Uri? {
    return try {
        val inputStream = context.contentResolver.openInputStream(uri) ?: return null
        val file = createTempImageFile(context)
        val outputStream = FileOutputStream(file)

        inputStream.use { input ->
            outputStream.use { output ->
                input.copyTo(output)
            }
        }
        Uri.fromFile(file)
    } catch (e: Exception) {
        e.printStackTrace()
        null
    }
}

fun createTempUri(context: Context): Uri {
    val photoFile = createTempImageFile(context)
    return FileProvider.getUriForFile(
        context,
        "${context.packageName}.provider",
        photoFile
    )
}