package com.airpods.controlcenter.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.airpods.controlcenter.airpods.BatteryManager
import com.airpods.controlcenter.airpods.NoiseControlManager
import com.airpods.controlcenter.bluetooth.AirPodsDetector
import com.airpods.controlcenter.bluetooth.BluetoothManager

/** Primary screen with Apple-inspired dark glass cards and smooth transitions. */
@Composable
fun MainScreen(
    bluetoothManager: BluetoothManager,
    detector: AirPodsDetector,
    batteryManager: BatteryManager,
    noiseControlManager: NoiseControlManager
) {
    val devices by bluetoothManager.connectedDevices.collectAsState()
    val battery by batteryManager.batteryStatus.collectAsState()
    val activeMode by noiseControlManager.mode.collectAsState()

    LaunchedEffect(Unit) {
        bluetoothManager.refreshConnectedDevices()
        batteryManager.refresh()
    }

    val connectedAirPods = detector.firstSupported(devices)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(Color(0xFF111827), Color(0xFF0F172A), Color(0xFF020617))
                )
            )
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.08f)),
            shape = RoundedCornerShape(28.dp)
        ) {
            Text(
                text = connectedAirPods?.name ?: "No supported AirPods connected",
                modifier = Modifier.padding(20.dp),
                style = MaterialTheme.typography.headlineSmall,
                color = Color.White
            )
        }

        AnimatedVisibility(visible = connectedAirPods != null) {
            NoiseControlPanel(
                currentMode = activeMode,
                onModeSelected = noiseControlManager::setMode,
                onQuickToggle = noiseControlManager::quickToggle
            )
        }

        BatteryView(status = battery)

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = {
                noiseControlManager.quickToggle()
                batteryManager.refresh()
            },
            shape = RoundedCornerShape(30.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2563EB).copy(alpha = 0.9f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Quick Toggle: NC ↔ Transparency")
        }
    }
}
