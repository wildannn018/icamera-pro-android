package com.example.iphonecamera

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.iphonecamera.model.CameraDestination
import com.example.iphonecamera.ui.camera.CameraScreen
import com.example.iphonecamera.ui.editor.PhotoEditorScreen
import com.example.iphonecamera.ui.gallery.GalleryScreen
import com.example.iphonecamera.ui.settings.SettingsScreen
import com.example.iphonecamera.viewmodel.CameraViewModel

class MainActivity : ComponentActivity() {
    private val cameraViewModel: CameraViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            val uiState by cameraViewModel.uiState.collectAsStateWithLifecycle()

            MaterialTheme {
                Scaffold(
                    bottomBar = {
                        if (uiState.destination != CameraDestination.EDITOR) {
                            CameraNavigationBar(
                                selectedDestination = uiState.destination,
                                onDestinationSelected = cameraViewModel::navigateTo,
                            )
                        }
                    },
                ) { contentPadding ->
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(contentPadding),
                    ) {
                        when (uiState.destination) {
                            CameraDestination.CAMERA -> CameraScreen(
                                onOpenEditor = {
                                    cameraViewModel.navigateTo(CameraDestination.EDITOR)
                                },
                            )

                            CameraDestination.GALLERY -> GalleryScreen(
                                onOpenEditor = {
                                    cameraViewModel.navigateTo(CameraDestination.EDITOR)
                                },
                            )

                            CameraDestination.EDITOR -> PhotoEditorScreen(
                                onDone = {
                                    cameraViewModel.navigateTo(CameraDestination.CAMERA)
                                },
                            )

                            CameraDestination.SETTINGS -> SettingsScreen(
                                settings = uiState.settings,
                                onSettingsChange = cameraViewModel::updateSettings,
                            )
                        }
                    }
                }
            }
        }
    }
}
