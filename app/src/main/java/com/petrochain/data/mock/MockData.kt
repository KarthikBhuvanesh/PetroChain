package com.petrochain.data.mock

import com.petrochain.domain.model.Shipment
import com.petrochain.domain.model.ShipmentStatus

object MockData {
    val shipments = listOf(
        Shipment("SHP-001", "Texas Refinery", "Chicago Paints", ShipmentStatus.DELIVERED, 5000.0, 1713500000000L),
        Shipment("SHP-002", "Texas Refinery", "New York Colors", ShipmentStatus.IN_TRANSIT, 3000.0, 1713600000000L),
        Shipment("SHP-003", "Gulf Coast Plant", "LA Coatings", ShipmentStatus.REFINED, 10000.0, 1713700000000L),
        Shipment("SHP-004", "Alaska Operations", "Seattle Decor", ShipmentStatus.ORDERED, 1500.0, 1713800000000L)
    )

    val currentOilPrice = 85.42 // Mocked live oil price
    val energyCredits = 12500.0 // Mocked token balance
}
