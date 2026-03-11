package com.airpods.controlcenter.airpods

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/** Listening modes supported by modern AirPods models. */
enum class ListeningMode {
    NOISE_CANCELLATION,
    TRANSPARENCY,
    OFF,
    ADAPTIVE
}

/**
 * Controls listening mode state.
 *
 * TODO: wire mode updates to vendor-specific Bluetooth commands.
 */
class NoiseControlManager {
    private val _mode = MutableStateFlow(ListeningMode.NOISE_CANCELLATION)
    val mode: StateFlow<ListeningMode> = _mode.asStateFlow()

    fun setMode(listeningMode: ListeningMode) {
        _mode.value = listeningMode
    }

    fun quickToggle() {
        _mode.value = if (_mode.value == ListeningMode.NOISE_CANCELLATION) {
            ListeningMode.TRANSPARENCY
        } else {
            ListeningMode.NOISE_CANCELLATION
        }
    }
}
