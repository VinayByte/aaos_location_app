package com.vinaybyte.locationapp.domain.usecase

import com.vinaybyte.locationapp.domain.filter.LocationFilteringAlgorithmFactory
import com.vinaybyte.locationapp.domain.model.CarLocation
import com.vinaybyte.locationapp.domain.model.PointOfInterest
import com.vinaybyte.locationapp.domain.repository.CarInfoRepository
import com.vinaybyte.locationapp.domain.repository.PoiRepository

/**
 * @Author: Vinay
 * @Date: 01-11-2025
 * @Github:VinayByte
 */

/**
 * Use case for getting a filtered list of POIs.
 * This encapsulates the entire business logic for this feature.
 */
class GetFilteredPoisUseCase(
    private val poiRepository: PoiRepository,
    private val carInfoRepository: CarInfoRepository,
    private val algorithmFactory: LocationFilteringAlgorithmFactory
) {
    suspend operator fun invoke(currentLocation: CarLocation): Result<List<PointOfInterest>> {
        // 1. Get raw POI data from the repository
        val rawPoisResult = poiRepository.getRawPois(currentLocation)

        return rawPoisResult.map { rawPois ->
            // 2. Get the car model
            val carModel = carInfoRepository.getCarModel()

            // 3. Get the correct filtering algorithm from the factory
            val algorithm = algorithmFactory.create(carModel)

            // 4. Apply the filter
            val filteredPois = algorithm.filter(rawPois, currentLocation)

            // 5. Save the filtered results to history
            poiRepository.savePoisToHistory(filteredPois)

            // 6. Return the filtered list
            filteredPois
        }
    }
}
