package com.vinaybyte.locationapp.data.repository

import com.vinaybyte.locationapp.data.datasource.CarApiDataSource
import com.vinaybyte.locationapp.domain.model.CarModelInfo
import com.vinaybyte.locationapp.domain.repository.CarInfoRepository

/**
 * @Author: Vinay
 * @Date: 01-11-2025
 * @Github:VinayByte
 */

/**
 * Implementation of the Car Info repository.
 * It maps the raw string from the API to the domain enum.
 */
class CarInfoRepositoryImpl(
    private val carApiDataSource: CarApiDataSource
) : CarInfoRepository {

    override suspend fun getCarModel(): CarModelInfo {
        return when (carApiDataSource.fetchCarModelIdentifier()) {
            "MODEL_A" -> CarModelInfo.MODEL_A
            "MODEL_B" -> CarModelInfo.MODEL_B
            else -> CarModelInfo.UNKNOWN
        }
    }
}