package com.petrochain.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.petrochain.domain.model.ShipmentStatus

@Entity(tableName = "shipments")
data class ShipmentEntity(
    @PrimaryKey val id: String,
    val origin: String,
    val destination: String,
    val status: String,
    val volume: Double,
    val timestamp: Long
)
