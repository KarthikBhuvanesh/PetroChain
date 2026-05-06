package com.petrochain.presentation.dashboard

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.petrochain.data.mock.MockData
import com.petrochain.domain.model.Shipment
import com.petrochain.domain.repository.ShipmentRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DashboardViewModel @Inject constructor(
    private val repository: ShipmentRepository,
) : ViewModel() {

    private val TAG = "PetroChain_Debug"

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _uiEvent = MutableSharedFlow<UiEvent>()
    val uiEvent: SharedFlow<UiEvent> = _uiEvent

    // Fallback: start with MockData immediately so the UI is never blank
    private val _shipments = MutableStateFlow(MockData.shipments)
    val shipments: StateFlow<List<Shipment>> = _shipments

    private val _oilPrice = MutableStateFlow(MockData.currentOilPrice)
    val oilPrice: StateFlow<Double> = _oilPrice

    init {
        Log.d(TAG, "DashboardViewModel created")

        // Attempt to seed the Room database and observe it
        viewModelScope.launch {
            try {
                // Seed database with mock data
                MockData.shipments.forEach { shipment ->
                    repository.addShipment(shipment)
                }
                Log.d(TAG, "Seeded ${MockData.shipments.size} shipments to Room")

                // Now observe the Room database for live updates
                repository.getShipments().collect { roomShipments ->
                    if (roomShipments.isNotEmpty()) {
                        _shipments.value = roomShipments
                    }
                    Log.d(TAG, "Room emitted ${roomShipments.size} shipments")
                }
            } catch (e: Exception) {
                Log.e(TAG, "Error during init", e)
                // MockData is already the fallback, so UI still works
            }
        }
    }

    fun refreshShipments() {
        // Room Flow auto-updates, but we can force re-seed if needed
    }

    fun onSignButtonClick(shipmentId: String) {
        if (_isLoading.value) return

        viewModelScope.launch {
            _isLoading.value = true
            try {
                val success = repository.signContract(shipmentId, "dummy_key")
                if (success) {
                    _uiEvent.emit(UiEvent.ShowSnackbar("Transaction Successful! Blockchain Updated."))
                } else {
                    _uiEvent.emit(UiEvent.ShowSnackbar("Transaction Failed. Check Ganache/Balance."))
                }
            } catch (e: Exception) {
                Log.e(TAG, "signContract failed", e)
                _uiEvent.emit(UiEvent.ShowSnackbar("Error: ${e.message}"))
            }
            _isLoading.value = false
        }
    }

    sealed class UiEvent {
        data class ShowSnackbar(val message: String) : UiEvent()
    }
}
