package com.vinaybyte.locationapp.domain.model

/**
 * @Author: Vinay
 * @Date: 01-11-2025
 * @Github:VinayByte
 *
 * Core domain model representing a Point of Interest (POI).
 */
data class PointOfInterest(
    val id: String,
    val name: String,
    val latitude: Double,
    val longitude: Double,
    val type: PoiType
)

enum class PoiType {
    RESTAURANT,
    CHARGING_STATION,
    OTHER
}
