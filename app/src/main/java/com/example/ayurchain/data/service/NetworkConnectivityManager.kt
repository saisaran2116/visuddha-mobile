package com.example.ayurchain.data.service

import android.content.Context
import android.net.ConnectivityManager
import android.net.Network
import android.net.NetworkCapabilities
import android.net.NetworkRequest
import android.telephony.TelephonyManager
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.flow.distinctUntilChanged

class NetworkConnectivityManager(private val context: Context) {
    
    private val connectivityManager = context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
    private val telephonyManager = context.getSystemService(Context.TELEPHONY_SERVICE) as TelephonyManager
    
    /**
     * Monitor network connectivity changes
     */
    fun getConnectivityFlow(): Flow<NetworkState> = callbackFlow {
        val callback = object : ConnectivityManager.NetworkCallback() {
            override fun onAvailable(network: Network) {
                val networkState = getCurrentNetworkState()
                trySend(networkState)
            }
            
            override fun onLost(network: Network) {
                val networkState = getCurrentNetworkState()
                trySend(networkState)
            }
            
            override fun onCapabilitiesChanged(network: Network, networkCapabilities: NetworkCapabilities) {
                val networkState = getCurrentNetworkState()
                trySend(networkState)
            }
        }
        
        val networkRequest = NetworkRequest.Builder()
            .addCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
            .build()
        
        connectivityManager.registerNetworkCallback(networkRequest, callback)
        
        // Send initial state
        trySend(getCurrentNetworkState())
        
        awaitClose {
            connectivityManager.unregisterNetworkCallback(callback)
        }
    }.distinctUntilChanged()
    
    /**
     * Get current network state
     */
    fun getCurrentNetworkState(): NetworkState {
        val activeNetwork = connectivityManager.activeNetwork ?: return NetworkState.Disconnected
        val networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork) ?: return NetworkState.Disconnected
        
        return when {
            networkCapabilities.hasTransport(NetworkCapabilities.TRANSPORT_WIFI) -> {
                NetworkState.Connected(
                    type = NetworkType.WIFI,
                    isLowBandwidth = false,
                    isRural = false
                )
            }
            networkCapabilities.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR) -> {
                val cellularType = getCellularNetworkType()
                val isLowBandwidth = isLowBandwidthCellular(cellularType)
                val isRural = isRuralArea()
                
                NetworkState.Connected(
                    type = NetworkType.CELLULAR,
                    isLowBandwidth = isLowBandwidth,
                    isRural = isRural
                )
            }
            networkCapabilities.hasTransport(NetworkCapabilities.TRANSPORT_ETHERNET) -> {
                NetworkState.Connected(
                    type = NetworkType.ETHERNET,
                    isLowBandwidth = false,
                    isRural = false
                )
            }
            else -> NetworkState.Disconnected
        }
    }
    
    /**
     * Check if current connection is suitable for data sync
     */
    fun isConnectionSuitableForSync(): Boolean {
        val networkState = getCurrentNetworkState()
        return when (networkState) {
            is NetworkState.Connected -> {
                // For rural/low-bandwidth areas, prefer SMS over internet
                if (networkState.isRural || networkState.isLowBandwidth) {
                    false // Use SMS instead
                } else {
                    true // Use internet
                }
            }
            is NetworkState.Disconnected -> false
        }
    }
    
    /**
     * Get recommended sync method based on network conditions
     */
    fun getRecommendedSyncMethod(): SyncMethod {
        val networkState = getCurrentNetworkState()
        return when (networkState) {
            is NetworkState.Connected -> {
                when {
                    networkState.isRural -> SyncMethod.SMS
                    networkState.isLowBandwidth -> SyncMethod.SMS
                    networkState.type == NetworkType.WIFI -> SyncMethod.INTERNET
                    else -> SyncMethod.INTERNET
                }
            }
            is NetworkState.Disconnected -> SyncMethod.SMS
        }
    }
    
    /**
     * Get cellular network type
     */
    private fun getCellularNetworkType(): CellularType {
        return when (telephonyManager.networkType) {
            TelephonyManager.NETWORK_TYPE_GPRS,
            TelephonyManager.NETWORK_TYPE_EDGE,
            TelephonyManager.NETWORK_TYPE_CDMA,
            TelephonyManager.NETWORK_TYPE_1xRTT,
            TelephonyManager.NETWORK_TYPE_IDEN -> CellularType.G2
            
            TelephonyManager.NETWORK_TYPE_UMTS,
            TelephonyManager.NETWORK_TYPE_EVDO_0,
            TelephonyManager.NETWORK_TYPE_EVDO_A,
            TelephonyManager.NETWORK_TYPE_HSDPA,
            TelephonyManager.NETWORK_TYPE_HSUPA,
            TelephonyManager.NETWORK_TYPE_HSPA,
            TelephonyManager.NETWORK_TYPE_EVDO_B,
            TelephonyManager.NETWORK_TYPE_EHRPD,
            TelephonyManager.NETWORK_TYPE_HSPAP -> CellularType.G3
            
            TelephonyManager.NETWORK_TYPE_LTE -> CellularType.G4
            
            TelephonyManager.NETWORK_TYPE_NR -> CellularType.G5
            
            else -> CellularType.UNKNOWN
        }
    }
    
    /**
     * Check if cellular connection is low bandwidth
     */
    private fun isLowBandwidthCellular(cellularType: CellularType): Boolean {
        return when (cellularType) {
            CellularType.G2, CellularType.G3 -> true
            CellularType.G4, CellularType.G5 -> false
            CellularType.UNKNOWN -> true // Assume low bandwidth if unknown
        }
    }
    
    /**
     * Check if current location is rural (simplified implementation)
     * In a real app, this would use location services and rural area databases
     */
    private fun isRuralArea(): Boolean {
        // This is a simplified check. In reality, you would:
        // 1. Get current location
        // 2. Check against rural area databases
        // 3. Consider network coverage maps
        // 4. Use user preferences or settings
        
        // For now, assume rural if on 2G/3G networks
        val cellularType = getCellularNetworkType()
        return cellularType == CellularType.G2 || cellularType == CellularType.G3
    }
    
    /**
     * Get network quality score (0-100)
     */
    fun getNetworkQualityScore(): Int {
        val networkState = getCurrentNetworkState()
        return when (networkState) {
            is NetworkState.Connected -> {
                when (networkState.type) {
                    NetworkType.WIFI -> 90
                    NetworkType.ETHERNET -> 95
                    NetworkType.CELLULAR -> {
                        when {
                            networkState.isLowBandwidth -> 30
                            networkState.isRural -> 40
                            else -> 70
                        }
                    }
                }
            }
            is NetworkState.Disconnected -> 0
        }
    }
}

sealed class NetworkState {
    object Disconnected : NetworkState()
    data class Connected(
        val type: NetworkType,
        val isLowBandwidth: Boolean,
        val isRural: Boolean
    ) : NetworkState()
}

enum class NetworkType {
    WIFI,
    CELLULAR,
    ETHERNET
}

enum class CellularType {
    G2,
    G3,
    G4,
    G5,
    UNKNOWN
}

enum class SyncMethod {
    INTERNET,
    SMS,
    HYBRID
}
