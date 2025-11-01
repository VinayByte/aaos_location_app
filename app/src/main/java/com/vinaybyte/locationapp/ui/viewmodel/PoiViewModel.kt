package com.vinaybyte.locationapp.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.vinaybyte.locationapp.domain.model.CarLocation
import com.vinaybyte.locationapp.domain.model.PointOfInterest
import com.vinaybyte.locationapp.domain.usecase.GetFilteredPoisUseCase
import com.vinaybyte.locationapp.domain.usecase.GetHistoricalPoisUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

/**
 * @Author: Vinay
 * @Date: 01-11-2025
 * @Github:VinayByte
 */
/**
 * ViewModel for the POI screens.
 * It connects the UI layer to the domain use cases.
 */
class PoiViewModel(
    private val getFilteredPoisUseCase: GetFilteredPoisUseCase,
    private val getHistoricalPoisUseCase: GetHistoricalPoisUseCase
) : ViewModel() {

    // State for the main POI list (filtered)
    private val _poiListState = MutableStateFlow<PoiListUiState>(PoiListUiState.Loading)
    val poiListState: StateFlow<PoiListUiState> = _poiListState.asStateFlow()

    // State for the historical POI list
    val historicalPois: StateFlow<List<PointOfInterest>> = getHistoricalPoisUseCase()
        .stateIn(
            scope = viewModelScope,
            started = kotlinx.coroutines.flow.SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    /**
     * Triggers a fetch and filter of new POIs based on the car's location.
     */
    fun loadPois(currentLocation: CarLocation) {
        viewModelScope.launch {
            _poiListState.value = PoiListUiState.Loading
            getFilteredPoisUseCase(currentLocation)
                .onSuccess { filteredPois ->
                    _poiListState.value = PoiListUiState.Success(filteredPois)
                }
                .onFailure { error ->
                    _poiListState.value = PoiListUiState.Error(error.message ?: "Unknown error")
                }
        }
    }

    // Factory for creating the ViewModel with dependencies
    companion object {
        fun provideFactory(
            getFilteredPoisUseCase: GetFilteredPoisUseCase,
            getHistoricalPoisUseCase: GetHistoricalPoisUseCase
        ): ViewModelProvider.Factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                if (modelClass.isAssignableFrom(PoiViewModel::class.java)) {
                    return PoiViewModel(getFilteredPoisUseCase, getHistoricalPoisUseCase) as T
                }
                throw IllegalArgumentException("Unknown ViewModel class")
            }
        }
    }
}