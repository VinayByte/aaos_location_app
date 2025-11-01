package com.vinaybyte.locationapp.domain.filter

import com.vinaybyte.locationapp.domain.model.CarLocation
import com.vinaybyte.locationapp.domain.model.PointOfInterest

/**
 * @Author: Vinay
 * @Date: 01-11-2025
 * @Github:VinayByte
 */

/**
 *interface for the filtering logic.
 */
interface LocationFilteringAlgorithm {

    /**
     * Processes a list of raw POIs and returns a filtered list.
     *
     * @param rawPois The list of raw POIs from the remote source.
     * @param currentLocation The car's current location, for context.
     * @return A new list containing only the filtered POIs.
     */
    fun filter(
        rawPois: List<PointOfInterest>,
        currentLocation: CarLocation
    ): List<PointOfInterest>
}
