package com.example.iphonecamera.model

import android.net.Uri

enum class CameraDestination {
    CAMERA,
    GALLERY,
    EDITOR,
    SETTINGS,
}

data class CameraSettings(
    val gridEnabled: Boolean = false,
    val saveLocationEnabled: Boolean = true,
)

data class MediaItem(
    val id: Long,
    val uri: Uri,
    val dateTakenMillis: Long,
)

data class CameraUiState(
    val destination: CameraDestination = CameraDestination.CAMERA,
    val settings: CameraSettings = CameraSettings(),
)
