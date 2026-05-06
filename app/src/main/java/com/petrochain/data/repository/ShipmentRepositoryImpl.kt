package com.petrochain.data.repository

import com.petrochain.data.local.ShipmentEntity
import com.petrochain.data.local.ShipmentDao
import com.petrochain.data.remote.Web3jClient
import com.petrochain.domain.model.Shipment
import com.petrochain.domain.model.ShipmentStatus
import com.petrochain.domain.repository.ShipmentRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class ShipmentRepositoryImpl @Inject constructor(
    private val dao: ShipmentDao,
    private val web3jClient: Web3jClient
) : ShipmentRepository {

    override suspend fun addShipment(shipment: Shipment) {
        dao.insertShipments(listOf(
            ShipmentEntity(
                id = shipment.id,
                origin = shipment.origin,
                destination = shipment.destination,
                status = shipment.status.name,
                volume = shipment.volume,
                timestamp = shipment.timestamp
            )
        ))
    }

    override fun getShipments(): Flow<List<Shipment>> {
        return dao.getAllShipments().map { entities ->
            entities.map { entity ->
                Shipment(
                    id = entity.id,
                    origin = entity.origin,
                    destination = entity.destination,
                    status = ShipmentStatus.valueOf(entity.status),
                    volume = entity.volume,
                    timestamp = entity.timestamp
                )
            }
        }
    }

    override suspend fun signContract(shipmentId: String, privateKey: String): Boolean {
        val tag = "PetroChain_Web3"
        
        try {
            // Fetch the primary account from Ganache dynamically to check balance
            // The funded wallet provided by user is: 0x5EF38E085d0Aa970CBd1d7EB8308324C979c7cB9
            val fundedWallet = "0x5EF38E085d0Aa970CBd1d7EB8308324C979c7cB9"
            val targetWallet = "0xFFcf8FDEE72ac11b5c542428B35EEF5769C409f0" // Account 1
            
            val balance = web3jClient.getEthBalance(fundedWallet)
            android.util.Log.d(tag, "Transaction Start | Sender: $fundedWallet | Balance: $balance Wei")
            
            if (balance == java.math.BigInteger.valueOf(-1)) {
                android.util.Log.e(tag, "Connection Failed: Is Ganache running on 192.168.29.68:7545?")
                return false
            }

            if (balance > java.math.BigInteger.ZERO) {
                // Use a small safe test amount: 0.001 ETH
                val amount = java.math.BigInteger.valueOf(1000000000000000L) 
                
                android.util.Log.d(tag, "Executing Tx | Target: $targetWallet | Amount: $amount Wei")
                
                val txHash = web3jClient.signAndSendTransaction(
                    Web3jClient.GANACHE_PRIVATE_KEY, 
                    targetWallet, 
                    amount
                )
                
                if (txHash != null) {
                    android.util.Log.d(tag, "Tx SUCCESS | Hash: $txHash")
                    // Update local database
                    dao.updateShipmentStatus(shipmentId, ShipmentStatus.COMPLETED.name)
                    return true
                } else {
                    android.util.Log.e(tag, "Tx FAILED | See Web3jClient logs for details")
                }
            } else {
                android.util.Log.e(tag, "Insufficient balance in $fundedWallet")
            }
        } catch (e: Exception) {
            android.util.Log.e(tag, "Critical Error in signContract: ${e.message}")
            e.printStackTrace()
        }
        return false
    }
}
