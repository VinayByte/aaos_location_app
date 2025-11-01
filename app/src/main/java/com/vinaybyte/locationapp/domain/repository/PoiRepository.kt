package com.vinaybyte.locationapp.domain.repository

import com.vinaybyte.locationapp.domain.model.CarLocation
import com.vinaybyte.locationapp.domain.model.PointOfInterest
import kotlinx.coroutines.flow.Flow

/**
 * @Author: Vinay
 * @Date: 01-11-2025
 * @Github:VinayByte
 */

/**
 * Interface for the POI data layer.
 * This is the contract the domain layer expects the data layer to fulfill.
 */
interface PoiRepository {

    /**
     * Fetches fresh points of interest based on the car's current location.
     * This data is expected to be "raw" before filtering.
     */
    suspend fun getRawPois(location: CarLocation): Result<List<PointOfInterest>>

    /**
     * Saves a list of (filtered) POIs to the historical log.
     */
    suspend fun savePoisToHistory(pois: List<PointOfInterest>)

    /**
     * Gets the historical data as a Flow, so the UI can observe changes.
     */
    fun getHistoricalPois(): Flow<List<PointOfInterest>>
}
