package com.petrochain.domain.model

data class Shipment(
    val id: String,
    val origin: String,
    val destination: String,
    val status: ShipmentStatus,
    val volume: Double,
    val timestamp: Long
)

enum class ShipmentStatus {
    ORDERED, REFINED, IN_TRANSIT, DELIVERED, COMPLETED
}
