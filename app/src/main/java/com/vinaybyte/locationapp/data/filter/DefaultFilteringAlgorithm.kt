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
 * Default fallback algorithm if the car model is unknown.
 */
class DefaultFilteringAlgorithm : LocationFilteringAlgorithm {
    override fun filter(
        rawPois: List<PointOfInterest>,
        currentLocation: CarLocation
    ): List<PointOfInterest> {
        // Default behavior: return the raw list only
        return rawPois
    }
}
