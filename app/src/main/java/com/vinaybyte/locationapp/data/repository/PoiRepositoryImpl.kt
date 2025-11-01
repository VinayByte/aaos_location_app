package com.vinaybyte.locationapp.data.repository

import com.vinaybyte.locationapp.data.datasource.LocalPoiDataSource
import com.vinaybyte.locationapp.data.datasource.RemotePoiDataSource
import com.vinaybyte.locationapp.domain.model.CarLocation
import com.vinaybyte.locationapp.domain.model.PointOfInterest
import com.vinaybyte.locationapp.domain.repository.PoiRepository
import kotlinx.coroutines.flow.Flow

/**
 * @Author: Vinay
 * @Date: 01-11-2025
 * @Github:VinayByte
 */

/**
 * Implementation of the POI repository.
 * It coordinates fetching from remote and saving to local.
 */
class PoiRepositoryImpl(
    private val remoteDataSource: RemotePoiDataSource,
    private val localDataSource: LocalPoiDataSource
) : PoiRepository {

    override suspend fun getRawPois(location: CarLocation): Result<List<PointOfInterest>> {
        return try {
            val pois = remoteDataSource.fetchPois(location.latitude, location.longitude)
            Result.success(pois)
        } catch (e: Exception) {
            // TODO: Handle exceptions
            Result.failure(e)
        }
    }

    override suspend fun savePoisToHistory(pois: List<PointOfInterest>) {
        localDataSource.savePois(pois)
    }

    override fun getHistoricalPois(): Flow<List<PointOfInterest>> {
        return localDataSource.getHistoricalPois()
    }
}