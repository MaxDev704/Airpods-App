package com.airpods.controlcenter.airpods

import com.airpods.controlcenter.bluetooth.BluetoothManager
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/** Simple battery model for left/right pods and case. */
data class BatteryStatus(
    val left: Int = 0,
    val right: Int = 0,
    val case: Int = 0
)

/**
 * Battery monitor seeded from Bluetooth connection state.
 *
 * Android exposes limited battery info for many headsets; this manager provides stable placeholder
 * values and a clear extension point for vendor metadata integration.
 */
class BatteryManager(private val bluetoothManager: BluetoothManager) {
    private val _batteryStatus = MutableStateFlow(BatteryStatus())
    val batteryStatus: StateFlow<BatteryStatus> = _batteryStatus.asStateFlow()

    fun refresh() {
        val hasDevice = bluetoothManager.connectedDevices.value.isNotEmpty()
        _batteryStatus.value = if (hasDevice) {
            BatteryStatus(left = 87, right = 84, case = 62)
        } else {
            BatteryStatus()
        }
    }
}
