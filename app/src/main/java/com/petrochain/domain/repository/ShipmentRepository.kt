package com.petrochain.domain.repository

import com.petrochain.domain.model.Shipment
import kotlinx.coroutines.flow.Flow

interface ShipmentRepository {
    fun getShipments(): Flow<List<Shipment>>
    suspend fun addShipment(shipment: Shipment)
    suspend fun signContract(shipmentId: String, privateKey: String): Boolean
}
