package com.vinaybyte.locationapp.data.api

import com.vinaybyte.locationapp.data.datasource.CarApiDataSource
import kotlinx.coroutines.delay

/**
 * @Author: Vinay
 * @Date: 01-11-2025
 * @Github:VinayByte
 */

/**
 * Fake implementation of the Car API.
 * This simulates a call to the AAOS Car Property Manager.
 */
class CarApiDataSourceImpl : CarApiDataSource {
    override suspend fun fetchCarModelIdentifier(): String {
        // TODO: Implement real call to AAOS Car Property Manager
        // e.g., val car = Car.createCar(context)
        // val propertyManager = car.getCarManager(Car.PROPERTY_SERVICE) as CarPropertyManager
        // return propertyManager.getProperty<String>(VehiclePropertyIds.INFO_MODEL, 0)

        // API delay
        delay(100)

        // Return a mock model for demo
        return "MODEL_A" // Change to "MODEL_B" to test other algorithm
    }
}