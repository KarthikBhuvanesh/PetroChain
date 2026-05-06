package com.petrochain.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [ShipmentEntity::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract val shipmentDao: ShipmentDao
}
