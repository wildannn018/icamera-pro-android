package com.example.iphonecamera

import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.example.iphonecamera.model.CameraDestination

@Composable
fun CameraNavigationBar(
    selectedDestination: CameraDestination,
    onDestinationSelected: (CameraDestination) -> Unit,
) {
    val destinations = listOf(
        CameraDestination.CAMERA to "Camera",
        CameraDestination.GALLERY to "Gallery",
        CameraDestination.SETTINGS to "Settings",
    )

    NavigationBar {
        destinations.forEach { (destination, label) ->
            NavigationBarItem(
                selected = selectedDestination == destination,
                onClick = { onDestinationSelected(destination) },
                icon = { Text(label.take(1)) },
                label = { Text(label) },
            )
        }
    }
}
