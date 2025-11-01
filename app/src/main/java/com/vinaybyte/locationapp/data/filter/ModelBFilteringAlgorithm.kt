package com.vinaybyte.locationapp.data.filter

import com.vinaybyte.locationapp.domain.filter.LocationFilteringAlgorithm
import com.vinaybyte.locationapp.domain.model.CarLocation
import com.vinaybyte.locationapp.domain.model.PointOfInterest

/**
 * @Author: Vinay
 * @Date: 01-11-2025
 * @Github:VinayByte
 */

/**
 * filtering strategy for "Model B".
 *
 * This model's algorithm shows everything.
 */
class ModelBFilteringAlgorithm : LocationFilteringAlgorithm {
    override fun filter(
        rawPois: List<PointOfInterest>,
        currentLocation: CarLocation
    ): List<PointOfInterest> {
        // TODO: Implement complex filtering logic for Model B
        // example: Model B shows all types
        return rawPois
    }
}