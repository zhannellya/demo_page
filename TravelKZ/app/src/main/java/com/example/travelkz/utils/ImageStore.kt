package com.example.travelkz.utils

import android.content.Context
import android.net.Uri
import java.io.File
import java.util.UUID

object ImageStore {
    fun persist(context: Context, uri: Uri): String {
        val dir = File(context.filesDir, "images").apply { mkdirs() }
        val dest = File(dir, "${UUID.randomUUID()}.jpg")
        return try {
            context.contentResolver.openInputStream(uri)?.use { input ->
                dest.outputStream().use { output -> input.copyTo(output) }
            } ?: return uri.toString()
            dest.absolutePath
        } catch (_: Exception) {
            uri.toString()
        }
    }
}
