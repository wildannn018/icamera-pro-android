package com.example.iphonecamera.viewmodel

import androidx.lifecycle.ViewModel
import com.example.iphonecamera.model.CameraDestination
import com.example.iphonecamera.model.CameraSettings
import com.example.iphonecamera.model.CameraUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class CameraViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(CameraUiState())
    val uiState = _uiState.asStateFlow()

    fun navigateTo(destination: CameraDestination) {
        _uiState.value = _uiState.value.copy(destination = destination)
    }

    fun updateSettings(settings: CameraSettings) {
        _uiState.value = _uiState.value.copy(settings = settings)
    }
}
