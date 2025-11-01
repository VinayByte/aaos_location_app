package com.vinaybyte.locationapp.data.datasource

import com.vinaybyte.locationapp.domain.model.PointOfInterest

/**
 * @Author: Vinay
 * @Date: 01-11-2025
 * @Github:VinayByte
 */
/**
 * Interface for fetching raw POI data from a remote API.
 */
interface RemotePoiDataSource {
    suspend fun fetchPois(lat: Double, lon: Double): List<PointOfInterest>
}