package com.airpods.controlcenter

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import com.airpods.controlcenter.airpods.BatteryManager
import com.airpods.controlcenter.airpods.NoiseControlManager
import com.airpods.controlcenter.bluetooth.AirPodsDetector
import com.airpods.controlcenter.bluetooth.BluetoothManager
import com.airpods.controlcenter.ui.MainScreen

/** Main activity hosting the premium Control Center-like AirPods screen. */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val bluetoothManager = BluetoothManager(this)
        val detector = AirPodsDetector()
        val batteryManager = BatteryManager(bluetoothManager)
        val noiseControlManager = NoiseControlManager()

        setContent {
            Surface(color = MaterialTheme.colorScheme.background) {
                MainScreen(
                    bluetoothManager = bluetoothManager,
                    detector = detector,
                    batteryManager = batteryManager,
                    noiseControlManager = noiseControlManager
                )
            }
        }
    }
}
