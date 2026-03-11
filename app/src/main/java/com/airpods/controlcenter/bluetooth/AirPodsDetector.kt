package com.airpods.controlcenter.bluetooth

import android.bluetooth.BluetoothClass
import android.bluetooth.BluetoothDevice

/**
 * AirPods detector using name + device class heuristics.
 *
 * Manufacturer metadata parsing can be added later when available from scan records.
 */
class AirPodsDetector {
    private val supportedNames = listOf(
        "AirPods Pro",
        "AirPods Pro 2",
        "AirPods Max",
        "AirPods 3",
        "AirPods 4"
    )

    fun isSupportedAirPods(device: BluetoothDevice): Boolean {
        val name = device.name.orEmpty()
        val nameMatch = supportedNames.any { name.contains(it, ignoreCase = true) }
        val classMatch = device.bluetoothClass?.majorDeviceClass == BluetoothClass.Device.Major.AUDIO_VIDEO
        return nameMatch || classMatch
    }

    fun firstSupported(devices: List<BluetoothDevice>): BluetoothDevice? =
        devices.firstOrNull(::isSupportedAirPods)
}
