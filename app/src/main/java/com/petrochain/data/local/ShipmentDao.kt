package com.petrochain.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface ShipmentDao {
    @Query("SELECT * FROM shipments ORDER BY timestamp DESC")
    fun getAllShipments(): Flow<List<ShipmentEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertShipments(shipments: List<ShipmentEntity>)

    @Query("UPDATE shipments SET status = :status WHERE id = :id")
    suspend fun updateShipmentStatus(id: String, status: String)

    @Query("SELECT * FROM shipments WHERE id = :id")
    suspend fun getShipmentById(id: String): ShipmentEntity?
}
