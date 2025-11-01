package com.vinaybyte.locationapp.data.datasource

import com.vinaybyte.locationapp.domain.model.PointOfInterest
import kotlinx.coroutines.flow.Flow

/**
 * @Author: Vinay
 * @Date: 01-11-2025
 * @Github:VinayByte
 */

/**
 * Interface for the local data cache (historical data).
 */
interface LocalPoiDataSource {
    fun getHistoricalPois(): Flow<List<PointOfInterest>>
    suspend fun savePois(pois: List<PointOfInterest>)
}
