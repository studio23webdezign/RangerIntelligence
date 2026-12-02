package com.rangerintelligence.data

import com.rangerintelligence.domain.*
import kotlinx.coroutines.delay

/** Deterministic demo source. Not connected to a vehicle or ECU. */
class DemoDiagnosticRepository {
    suspend fun connect(): Boolean { delay(800); return true }
    suspend fun scan(): List<DiagnosticTroubleCode> {
        delay(1200)
        return listOf(
            DiagnosticTroubleCode("P0299", "Powertrain", "Turbocharger underboost condition (example)", DtcSeverity.WARNING),
            DiagnosticTroubleCode("P0401", "Powertrain", "EGR flow insufficient (example)", DtcSeverity.INFO),
            DiagnosticTroubleCode("U0100", "Network", "Lost communication with ECM/PCM (example)", DtcSeverity.CRITICAL)
        )
    }
    fun liveReadings() = listOf(
        LiveReading("Engine speed", "812", "rpm"),
        LiveReading("Coolant temperature", "86", "°C"),
        LiveReading("Intake air temperature", "32", "°C"),
        LiveReading("Battery voltage", "14.2", "V"),
        LiveReading("Engine load", "18", "%"),
        LiveReading("Vehicle speed", "0", "km/h")
    )
}
