package com.vinaybyte.locationapp.data.filter

import com.vinaybyte.locationapp.domain.filter.LocationFilteringAlgorithm
import com.vinaybyte.locationapp.domain.filter.LocationFilteringAlgorithmFactory
import com.vinaybyte.locationapp.domain.model.CarModelInfo

/**
 * @Author: Vinay
 * @Date: 01-11-2025
 * @Github:VinayByte
 */

/**
 * Implementation of the factory.
 * This is where the selection logic added.
 */
class LocationFilteringAlgorithmFactoryImpl : LocationFilteringAlgorithmFactory {
    override fun create(carModel: CarModelInfo): LocationFilteringAlgorithm {
        return when (carModel) {
            CarModelInfo.MODEL_A -> ModelAFilteringAlgorithm()
            CarModelInfo.MODEL_B -> ModelBFilteringAlgorithm()
            CarModelInfo.UNKNOWN -> DefaultFilteringAlgorithm()
        }
    }
}