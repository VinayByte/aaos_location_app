package com.vinaybyte.locationapp.data.api

import com.vinaybyte.locationapp.data.datasource.RemotePoiDataSource
import com.vinaybyte.locationapp.domain.model.PoiType
import com.vinaybyte.locationapp.domain.model.PointOfInterest
import kotlinx.coroutines.delay

/**
 * @Author: Vinay
 * @Date: 01-11-2025
 * @Github:VinayByte
 */
/**
 * This simulates a network call.
 */
class RemotePoiDataSourceImpl : RemotePoiDataSource {
    override suspend fun fetchPois(lat: Double, lon: Double): List<PointOfInterest> {
        // TODO: Implement real API call here (e.g., using Retrofit, Ktor)
        // e.g., val response = poiApi.getPois(lat, lon)
        // return response.map { it.toDomainModel() }

        delay(1000)

        // Return mock data
        return listOf(
            PointOfInterest("1", "Charging Station - 1", lat + 0.01, lon, PoiType.CHARGING_STATION),
            PointOfInterest("2", "Restaurant - Palace 1", lat, lon + 0.01, PoiType.RESTAURANT),
            PointOfInterest("3", "Restaurant - Place 2", lat - 0.01, lon, PoiType.RESTAURANT),
            PointOfInterest("4", "Charging Station - 2", lat, lon - 0.01, PoiType.CHARGING_STATION)
        )
    }
}