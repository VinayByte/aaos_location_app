package com.vinaybyte.locationapp.domain.filter

import com.vinaybyte.locationapp.domain.model.CarModelInfo

/**
 * @Author: Vinay
 * @Date: 01-11-2025
 * @Github:VinayByte
 */

/**
 * Factory interface for creating the correct filtering algorithm.
 * The domain layer depends on this interface.
 */
interface LocationFilteringAlgorithmFactory {

    /**
     * Creates a filtering algorithm instance based on the car model.
     */
    fun create(carModel: CarModelInfo): LocationFilteringAlgorithm
}