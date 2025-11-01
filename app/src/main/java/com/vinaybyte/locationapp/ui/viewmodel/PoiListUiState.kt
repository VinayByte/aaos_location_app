package com.vinaybyte.locationapp.ui.viewmodel

import com.vinaybyte.locationapp.domain.model.PointOfInterest

/**
 * @Author: Vinay
 * @Date: 01-11-2025
 * @Github:VinayByte
 */

/**
 * Represents the different states for the main POI list screen.
 */
sealed interface PoiListUiState {
    object Loading : PoiListUiState
    data class Success(val pois: List<PointOfInterest>) : PoiListUiState
    data class Error(val message: String) : PoiListUiState
}