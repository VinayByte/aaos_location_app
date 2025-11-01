package com.vinaybyte.locationapp.data.filter

import com.vinaybyte.locationapp.domain.filter.LocationFilteringAlgorithm
import com.vinaybyte.locationapp.domain.model.CarLocation
import com.vinaybyte.locationapp.domain.model.PoiType
import com.vinaybyte.locationapp.domain.model.PointOfInterest

/**
 * @Author: Vinay
 * @Date: 01-11-2025
 * @Github:VinayByte
 */

/**
 * filtering strategy for "Model A".
 *
 * This model's algorithm only shows charging stations.
 */
class ModelAFilteringAlgorithm : LocationFilteringAlgorithm {
    override fun filter(
        rawPois: List<PointOfInterest>,
        currentLocation: CarLocation
    ): List<PointOfInterest> {
        // TODO: Implement complex filtering logic for Model A
        // This could involve distance calculation, user preferences, etc.
        // example: Model A only cares about CHARGING_STATION
        return rawPois.filter { it.type == PoiType.CHARGING_STATION }
    }
}