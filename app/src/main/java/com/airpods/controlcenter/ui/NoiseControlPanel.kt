package com.airpods.controlcenter.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.airpods.controlcenter.airpods.ListeningMode

/** Interactive panel for selecting supported listening modes and quick toggle. */
@Composable
fun NoiseControlPanel(
    currentMode: ListeningMode,
    onModeSelected: (ListeningMode) -> Unit,
    onQuickToggle: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.08f)),
        shape = RoundedCornerShape(28.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text("Noise Control", color = Color.White)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                ListeningMode.entries.forEach { mode ->
                    val active = mode == currentMode
                    AssistChip(
                        onClick = { onModeSelected(mode) },
                        label = { Text(mode.name.replace('_', ' ')) },
                        colors = AssistChipDefaults.assistChipColors(
                            containerColor = if (active) Color(0xFF1D4ED8) else Color(0xFF1F2937),
                            labelColor = Color.White
                        )
                    )
                }
            }
            Button(onClick = onQuickToggle) {
                Text("Toggle NC / Transparency")
            }
        }
    }
}
