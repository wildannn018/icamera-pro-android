package com.example.iphonecamera.data

import com.example.iphonecamera.model.MediaItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class MediaRepository {
    private val _mediaItems = MutableStateFlow<List<MediaItem>>(emptyList())

    val mediaItems: StateFlow<List<MediaItem>> = _mediaItems.asStateFlow()

    fun addMediaItem(item: MediaItem) {
        _mediaItems.value = listOf(item) + _mediaItems.value
    }
}
