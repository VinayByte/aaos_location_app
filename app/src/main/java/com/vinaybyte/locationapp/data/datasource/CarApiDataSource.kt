package com.vinaybyte.locationapp.data.datasource

/**
 * @Author: Vinay
 * @Date: 01-11-2025
 * @Github:VinayByte
 */
/**
 * Interface for fetching car hardware info.
 */
interface CarApiDataSource {
    /**
     * Returns a string identifier for the car model.
     */
    suspend fun fetchCarModelIdentifier(): String
}