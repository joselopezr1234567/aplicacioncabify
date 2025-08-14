package com.cabify.aplicacion.util


import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow

object AppBus {
    private val _uiLines = MutableSharedFlow<List<String>>(extraBufferCapacity = 8)
    val uiLines = _uiLines.asSharedFlow()

    private val _notify = MutableSharedFlow<Pair<String, String>>(extraBufferCapacity = 8)
    val notify = _notify.asSharedFlow()

    suspend fun emitUiLines(lines: List<String>) { _uiLines.emit(lines) }
    suspend fun emitNotification(title: String, text: String) { _notify.emit(title to text) }
}
