package com.petrochain.presentation.logistics

import androidx.lifecycle.ViewModel
import com.petrochain.data.mock.MockData
import com.petrochain.domain.model.Shipment
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject

@HiltViewModel
class LogisticsViewModel @Inject constructor() : ViewModel() {
    private val _shipment = MutableStateFlow(MockData.shipments.first())
    val shipment: StateFlow<Shipment> = _shipment
}
