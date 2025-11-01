package com.vinaybyte.locationapp.di

import com.vinaybyte.locationapp.data.api.CarApiDataSourceImpl
import com.vinaybyte.locationapp.data.api.RemotePoiDataSourceImpl
import com.vinaybyte.locationapp.data.cache.InMemoryLocalPoiDataSourceImpl
import com.vinaybyte.locationapp.data.datasource.CarApiDataSource
import com.vinaybyte.locationapp.data.datasource.LocalPoiDataSource
import com.vinaybyte.locationapp.data.datasource.RemotePoiDataSource
import com.vinaybyte.locationapp.data.filter.LocationFilteringAlgorithmFactoryImpl
import com.vinaybyte.locationapp.data.repository.CarInfoRepositoryImpl
import com.vinaybyte.locationapp.data.repository.PoiRepositoryImpl
import com.vinaybyte.locationapp.domain.filter.LocationFilteringAlgorithmFactory
import com.vinaybyte.locationapp.domain.repository.CarInfoRepository
import com.vinaybyte.locationapp.domain.repository.PoiRepository
import com.vinaybyte.locationapp.domain.usecase.GetFilteredPoisUseCase
import com.vinaybyte.locationapp.domain.usecase.GetHistoricalPoisUseCase

/**
 * @Author: Vinay
 * @Date: 01-11-2025
 * @Github:VinayByte
 *
 * service for manual Dependency Injection.
 * In a real app, this would be replaced by Hilt or Koin.
 *
 */
class AppContainer {

    // Data Sources (Singletons)
    private val remotePoiDataSource: RemotePoiDataSource by lazy { RemotePoiDataSourceImpl() }
    private val carApiDataSource: CarApiDataSource by lazy { CarApiDataSourceImpl() }
    private val localPoiDataSource: LocalPoiDataSource by lazy { InMemoryLocalPoiDataSourceImpl() }

    // Factories (Singletons)
    val algorithmFactory: LocationFilteringAlgorithmFactory by lazy { LocationFilteringAlgorithmFactoryImpl() }

    // Repositories (Singletons)
    val poiRepository: PoiRepository by lazy {
        PoiRepositoryImpl(remotePoiDataSource, localPoiDataSource)
    }
    val carInfoRepository: CarInfoRepository by lazy {
        CarInfoRepositoryImpl(carApiDataSource)
    }

    // Use Cases (Singletons)
    val getFilteredPoisUseCase: GetFilteredPoisUseCase by lazy {
        GetFilteredPoisUseCase(poiRepository, carInfoRepository, algorithmFactory)
    }
    val getHistoricalPoisUseCase: GetHistoricalPoisUseCase by lazy {
        GetHistoricalPoisUseCase(poiRepository)
    }
}