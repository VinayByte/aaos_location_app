package com.vinaybyte.locationapp.domain.usecase

import com.vinaybyte.locationapp.domain.model.PointOfInterest
import com.vinaybyte.locationapp.domain.repository.PoiRepository
import kotlinx.coroutines.flow.Flow

/**
 * @Author: Vinay
 * @Date: 01-11-2025
 * @Github:VinayByte
 */

/**
 * Use case for retrieving the historical data.
 * This is a simple pass-through but keeps the architecture clean.
 */
class GetHistoricalPoisUseCase(
    private val poiRepository: PoiRepository
) {
    operator fun invoke(): Flow<List<PointOfInterest>> {
        return poiRepository.getHistoricalPois()
    }
}