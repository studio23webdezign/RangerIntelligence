package com.rangerintelligence.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rangerintelligence.data.DemoDiagnosticRepository
import com.rangerintelligence.domain.*
import kotlinx.coroutines.launch

data class RangerUiState(
    val selectedConfiguration: RangerConfiguration = RangerConfigurations.all.first(),
    val connected: Boolean = false,
    val connecting: Boolean = false,
    val scanning: Boolean = false,
    val scanComplete: Boolean = false,
    val codes: List<DiagnosticTroubleCode> = emptyList(),
    val error: String? = null
)

class RangerViewModel(
    private val repository: DemoDiagnosticRepository = DemoDiagnosticRepository()
) : ViewModel() {
    var state = androidx.compose.runtime.mutableStateOf(RangerUiState())
        private set

    fun selectConfiguration(configuration: RangerConfiguration) {
        state.value = state.value.copy(selectedConfiguration = configuration, connected = false, scanComplete = false, codes = emptyList())
    }
    fun connect() {
        if (state.value.connecting) return
        state.value = state.value.copy(connecting = true, error = null)
        viewModelScope.launch {
            runCatching { repository.connect() }
                .onSuccess { state.value = state.value.copy(connected = it, connecting = false) }
                .onFailure { state.value = state.value.copy(connecting = false, error = it.message) }
        }
    }
    fun scan() {
        if (!state.value.connected || state.value.scanning) return
        state.value = state.value.copy(scanning = true, scanComplete = false, error = null)
        viewModelScope.launch {
            runCatching { repository.scan() }
                .onSuccess { state.value = state.value.copy(scanning = false, scanComplete = true, codes = it) }
                .onFailure { state.value = state.value.copy(scanning = false, error = it.message) }
        }
    }
}
