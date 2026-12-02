package com.rangerintelligence.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.rangerintelligence.data.DemoDiagnosticRepository
import com.rangerintelligence.domain.*
import com.rangerintelligence.ui.theme.*

@Composable
fun RangerDashboard(viewModel: RangerViewModel) {
    val state by viewModel.state
    val readings = remember { DemoDiagnosticRepository().liveReadings() }
    var engineMenu by remember { mutableStateOf(false) }

    Surface(Modifier.fillMaxSize(), color = Carbon) {
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(horizontal = 18.dp),
            verticalArrangement = Arrangement.spacedBy(15.dp)
        ) {
            item {
                Column(Modifier.padding(top = 24.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.CarRepair, null, tint = SignalGold)
                        Text(" RANGER ", color = TextPrimary, fontWeight = FontWeight.Black, fontSize = 23.sp)
                        Text("INTELLIGENCE", color = SignalGold, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                    }
                    Text("NEXT-GENERATION RANGER  /  P703", color = TextMuted, fontSize = 11.sp, letterSpacing = 1.3.sp)
                }
            }
            item {
                Card(colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(16.dp)) {
                    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text("VEHICLE PROFILE", color = SignalGold, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                        Text("Ford Ranger Next Generation", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                        Text("P703  •  Demo profile  •  Model year 2024", color = TextMuted, fontSize = 12.sp)
                        OutlinedButton(onClick = { engineMenu = true }) {
                            Text(state.selectedConfiguration.engine)
                            DropdownMenu(expanded = engineMenu, onDismissRequest = { engineMenu = false }) {
                                RangerConfigurations.all.forEach { config ->
                                    DropdownMenuItem(text = { Text(config.engine) }, onClick = {
                                        viewModel.selectConfiguration(config); engineMenu = false
                                    })
                                }
                            }
                        }
                        Text(state.selectedConfiguration.description, color = TextMuted, fontSize = 12.sp)
                    }
                }
            }
            item {
                Card(colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(16.dp)) {
                    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Bluetooth, null, tint = if (state.connected) Success else TextMuted)
                            Text("  DIAGNOSTIC ADAPTER", fontWeight = FontWeight.Bold)
                            Spacer(Modifier.weight(1f))
                            Text(if (state.connected) "SIMULATOR ONLINE" else "OFFLINE", color = if (state.connected) Success else TextMuted, fontSize = 10.sp)
                        }
                        Text("Demo adapter • No physical vehicle connected", color = TextMuted, fontSize = 12.sp)
                        Button(
                            onClick = viewModel::connect,
                            enabled = !state.connected && !state.connecting,
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(containerColor = SignalGold, contentColor = Carbon)
                        ) {
                            if (state.connecting) CircularProgressIndicator(modifier = Modifier.size(18.dp), strokeWidth = 2.dp)
                            else Text(if (state.connected) "SIMULATOR CONNECTED" else "CONNECT SIMULATOR", fontWeight = FontWeight.Bold)
                        }
                        state.error?.let { Text(it, color = Danger) }
                    }
                }
            }
            item {
                Button(
                    onClick = viewModel::scan,
                    enabled = state.connected && !state.scanning,
                    modifier = Modifier.fillMaxWidth().height(54.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = TechBlue, contentColor = Carbon)
                ) {
                    if (state.scanning) CircularProgressIndicator(Modifier.size(20.dp), strokeWidth = 2.dp)
                    else Icon(Icons.Default.PlayArrow, null)
                    Text(if (state.scanning) "  SCANNING DEMO DATA..." else "  RUN DEMO VEHICLE SCAN", fontWeight = FontWeight.Bold)
                }
            }
            if (state.scanComplete) {
                item {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.CheckCircle, null, tint = Success)
                        Text("  DEMO SCAN COMPLETE", color = Success, fontWeight = FontWeight.Bold)
                    }
                    Text("3 example fault codes • Not vehicle findings", color = TextMuted, fontSize = 12.sp)
                }
                items(state.codes) { code ->
                    Card(colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(13.dp)) {
                        Row(Modifier.fillMaxWidth().padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                            val tint = when (code.severity) {
                                DtcSeverity.CRITICAL -> Danger
                                DtcSeverity.WARNING -> SignalGold
                                DtcSeverity.INFO -> TechBlue
                            }
                            Icon(Icons.Default.ErrorOutline, null, tint = tint)
                            Column(Modifier.padding(start = 12.dp)) {
                                Text(code.code, fontWeight = FontWeight.Bold)
                                Text(code.description, color = TextMuted, fontSize = 12.sp)
                                Text(code.system.uppercase() + " • " + code.status, color = TechBlue, fontSize = 10.sp)
                            }
                        }
                    }
                }
            }
            item {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Sensors, null, tint = SignalGold)
                    Text("  LIVE DATA PREVIEW", fontWeight = FontWeight.Bold)
                    Spacer(Modifier.weight(1f))
                    Text("DEMO", color = SignalGold, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                }
                Text("Illustrative values only — not read from a vehicle.", color = TextMuted, fontSize = 11.sp)
            }
            items(readings) { reading -> ReadingCard(reading) }
            item {
                Card(colors = CardDefaults.cardColors(containerColor = PanelRaised), shape = RoundedCornerShape(14.dp)) {
                    Column(Modifier.padding(14.dp)) {
                        Icon(Icons.Default.Memory, null, tint = SignalGold)
                        Spacer(Modifier.height(8.dp))
                        Text("READ-ONLY FOUNDATION", color = SignalGold, fontWeight = FontWeight.Bold)
                        Text("ECU programming, configuration changes and code clearing are not enabled.", color = TextMuted, fontSize = 12.sp)
                    }
                }
                Spacer(Modifier.height(24.dp))
            }
        }
    }
}

@Composable
private fun ReadingCard(reading: LiveReading) {
    Card(colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(12.dp)) {
        Row(Modifier.fillMaxWidth().padding(horizontal = 14.dp, vertical = 12.dp), verticalAlignment = Alignment.CenterVertically) {
            Column {
                Text(reading.name, color = TextMuted, fontSize = 12.sp)
                Text(reading.note.uppercase(), color = TechBlue, fontSize = 9.sp, letterSpacing = 1.sp)
            }
            Spacer(Modifier.weight(1f))
            Text(reading.value, color = TextPrimary, fontWeight = FontWeight.Bold, fontSize = 20.sp)
            Text(" " + reading.unit, color = TextMuted, fontSize = 11.sp)
        }
    }
}
