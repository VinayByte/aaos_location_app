package com.vinaybyte.locationapp.ui.compose

import androidx.compose.runtime.Composable
import com.vinaybyte.locationapp.ui.viewmodel.PoiListUiState

/**
 * @Author: Vinay
 * @Date: 01-11-2025
 * @Github:VinayByte
 */

/**
 * Composable for the main screen showing filtered POIs.
 *
 */
@Composable
fun PoiListScreen(
    uiState: PoiListUiState,
    onRefresh: () -> Unit
) {
    // TODO: UI Implementation would go here.
    //
    // when (uiState) {
    //     is PoiListUiState.Loading -> {
    //         // Show CircularProgressIndicator
    //     }
    //     is PoiListUiState.Success -> {
    //         // Show LazyColumn or LazyRow of uiState.pois
    //     }
    //     is PoiListUiState.Error -> {
    //         // Show error message
    //     }
    // }
}