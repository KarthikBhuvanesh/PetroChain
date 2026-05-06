package com.petrochain.di

import android.app.Application
import androidx.room.Room
import com.petrochain.data.local.AppDatabase
import com.petrochain.data.remote.Web3jClient
import com.petrochain.data.repository.ShipmentRepositoryImpl
import com.petrochain.domain.repository.ShipmentRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideAppDatabase(app: Application): AppDatabase {
        return Room.databaseBuilder(
            app,
            AppDatabase::class.java,
            "petrochain_db"
        ).build()
    }

    @Provides
    @Singleton
    fun provideShipmentRepository(
        db: AppDatabase,
        web3jClient: Web3jClient
    ): ShipmentRepository {
        return ShipmentRepositoryImpl(db.shipmentDao, web3jClient)
    }

    @Provides
    @Singleton
    fun provideWeb3jClient(): Web3jClient {
        return Web3jClient()
    }
}
