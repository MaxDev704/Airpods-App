package com.airpods.controlcenter.bluetooth

import android.annotation.SuppressLint
import android.bluetooth.BluetoothAdapter
import android.bluetooth.BluetoothDevice
import android.bluetooth.BluetoothManager as SystemBluetoothManager
import android.content.Context
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * Bluetooth facade that exposes currently connected LE/audio devices through a Flow.
 *
 * This manager intentionally keeps logic simple for reliability in an MVP and can be extended
 * with broadcast receivers and metadata parsing for production.
 */
class BluetoothManager(context: Context) {
    private val bluetoothAdapter: BluetoothAdapter? =
        (context.getSystemService(Context.BLUETOOTH_SERVICE) as? SystemBluetoothManager)?.adapter

    private val _connectedDevices = MutableStateFlow<List<BluetoothDevice>>(emptyList())
    val connectedDevices: StateFlow<List<BluetoothDevice>> = _connectedDevices.asStateFlow()

    @SuppressLint("MissingPermission")
    fun refreshConnectedDevices() {
        val bonded = bluetoothAdapter?.bondedDevices.orEmpty()
        _connectedDevices.value = bonded
    }
}
