package com.vinaybyte.locationapp.domain.repository

import com.vinaybyte.locationapp.domain.model.CarModelInfo

/**
 * @Author: Vinay
 * @Date: 01-11-2025
 * @Github:VinayByte
 */

/**
 * Interface for getting information about the car itself.
 */
interface CarInfoRepository {

    /**
     * Retrieves the specific model of the current car.
     */
    suspend fun getCarModel(): CarModelInfo
}