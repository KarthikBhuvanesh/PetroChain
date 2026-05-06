package com.petrochain.data.remote

import android.util.Log
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.web3j.crypto.Credentials
import org.web3j.protocol.Web3j
import org.web3j.protocol.core.DefaultBlockParameterName
import org.web3j.protocol.http.HttpService
import org.web3j.tx.RawTransactionManager
import org.web3j.tx.Transfer
import org.web3j.utils.Convert
import java.math.BigInteger
import javax.inject.Inject
import okhttp3.OkHttpClient
import java.util.concurrent.TimeUnit

class Web3jClient @Inject constructor() {
    private val tag = "PetroChain_Web3"
    private val errorTag = "PetroChain_Error"
    
    companion object {
        const val GANACHE_PRIVATE_KEY = "0x7b9efbf784f534604fd24833b8f558cdd5664da9638543740584e227330f144a"
        const val GANACHE_RPC_URL = "http://10.0.2.2:7545"
    }

    private val rpcUrl = GANACHE_RPC_URL

    // Lazy initialization with custom OkHttpClient for better timeout management (30s)
    val web3j: Web3j by lazy {
        Log.d(tag, "Initializing Web3j with RPC URL: $rpcUrl")
        val okHttpClient = OkHttpClient.Builder()
            .connectTimeout(30, TimeUnit.SECONDS)
            .readTimeout(30, TimeUnit.SECONDS)
            .writeTimeout(30, TimeUnit.SECONDS)
            .build()
        Web3j.build(HttpService(rpcUrl, okHttpClient))
    }

    /**
     * Fetches the primary account (index 0) from the Ganache node dynamically.
     */
    suspend fun getPrimaryAccount(): String? = withContext(Dispatchers.IO) {
        try {
            val accountsResponse = web3j.ethAccounts().send()
            accountsResponse.accounts?.firstOrNull()
        } catch (e: Exception) {
            Log.e(errorTag, "Failed to fetch accounts: ${e.message}")
            null
        }
    }

    /**
     * Fetches the Ether balance of a given wallet address.
     */
    suspend fun getEthBalance(walletAddress: String): BigInteger = withContext(Dispatchers.IO) {
        try {
            val balanceResponse = web3j.ethGetBalance(walletAddress, DefaultBlockParameterName.LATEST).send()
            if (balanceResponse.hasError()) {
                Log.e(errorTag, "RPC Error: ${balanceResponse.error.message}")
                BigInteger.ZERO
            } else {
                balanceResponse.balance ?: BigInteger.ZERO
            }
        } catch (e: Exception) {
            Log.e(errorTag, "Critical Error fetching balance: ${e.message ?: "Unknown Error"}")
            Log.e(errorTag, "Full Exception: ", e)
            if (e is java.net.ConnectException) {
                Log.e(errorTag, "CONNECTION FAILED: Is Ganache running on $rpcUrl?")
            }
            BigInteger.valueOf(-1)
        }
    }

    /**
     * Checks if the Ganache node is reachable.
     */
    suspend fun isNetworkReachable(): Boolean = withContext(Dispatchers.IO) {
        try {
            val version = web3j.web3ClientVersion().send()
            !version.web3ClientVersion.isNullOrBlank()
        } catch (e: Exception) {
            Log.e(errorTag, "Network unreachable: ${e.message ?: "Unknown Error"}")
            false
        }
    }

    /**
     * Signs and sends a transaction (Ether transfer) to the blockchain.
     * Returns the transaction hash on success, or null on failure.
     */
    suspend fun signAndSendTransaction(privateKey: String, toAddress: String, amountInWei: BigInteger): String? = withContext(Dispatchers.IO) {
        try {
            if (!isNetworkReachable()) {
                Log.e(errorTag, "Cannot send transaction: Node unreachable at $rpcUrl")
                return@withContext null
            }

            val credentials = Credentials.create(privateKey)
            val amountInEth = Convert.fromWei(amountInWei.toString(), Convert.Unit.ETHER)
            
            Log.d(tag, "Sending transaction from ${credentials.address} to $toAddress")

            // RawTransactionManager handles nonce and gas prices automatically
            val transactionManager = RawTransactionManager(web3j, credentials)
            val transfer = Transfer(web3j, transactionManager)
            
            // Using the version without manual gas to let Web3j estimate/handle it automatically
            val receipt = transfer.sendFunds(
                toAddress, amountInEth, Convert.Unit.ETHER
            ).send()

            val hash = receipt.transactionHash
            Log.d(tag, "Tx Hash: $hash")
            hash
        } catch (e: Exception) {
            Log.e(errorTag, "Transaction failed. Error Details: ${e.message ?: "Unknown Error"}")
            // Log full stack trace for deep debugging
            e.printStackTrace()
            null
        }
    }

    suspend fun signDeliveryContract(contractAddress: String, privateKey: String): Boolean {
        return true
    }
}
