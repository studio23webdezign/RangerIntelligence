package com.rangerintelligence.domain
enum class DtcSeverity { INFO, WARNING, CRITICAL }
data class DiagnosticTroubleCode(
    val code: String, val system: String, val description: String,
    val severity: DtcSeverity, val status: String = "Stored (demo)"
)
data class LiveReading(val name: String, val value: String, val unit: String, val note: String = "Simulated")
