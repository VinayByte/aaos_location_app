package com.vinaybyte.locationapp.data.cache

import com.vinaybyte.locationapp.data.datasource.LocalPoiDataSource
import com.vinaybyte.locationapp.domain.model.PointOfInterest
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * @Author: Vinay
 * @Date: 01-11-2025
 * @Github:VinayByte
 */

/**
 * In-memory implementation of the local data source.
 * This should be provided as a Singleton.
 */
class InMemoryLocalPoiDataSourceImpl : LocalPoiDataSource {

    // Use a StateFlow to hold the data in memory and allow observation.
    private val _historicalPois = MutableStateFlow<List<PointOfInterest>>(emptyList())

    override fun getHistoricalPois(): Flow<List<PointOfInterest>> {
        return _historicalPois.asStateFlow()
    }

    override suspend fun savePois(pois: List<PointOfInterest>) {
        // Add new POIs to the beginning of the list to show history
        _historicalPois.value = pois + _historicalPois.value
        // add logic here to for list size, etc.
    }
}