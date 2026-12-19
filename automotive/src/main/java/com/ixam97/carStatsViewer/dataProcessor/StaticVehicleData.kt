package com.ixam97.carStatsViewer.dataProcessor

import com.ixam97.carStatsViewer.utils.DistanceUnitEnum

data class StaticVehicleData(
    val batteryCapacity: Float? = null,
    val vehicleMake: String? = null,
    val modelName: String? = null,
    val distanceUnit: DistanceUnitEnum? = null
) {
    fun isInitialized(): Boolean =
        isEssentialInitialized() && isOptionalInitialized()

    fun isEssentialInitialized(): Boolean =
        batteryCapacity != null

    fun isOptionalInitialized(): Boolean =
        vehicleMake != null
                && modelName != null
                && distanceUnit != null
    // TODO: Same as on real time data: implement a better system for handling available properties.
    // Also: Proper preference system for distance units. It appears, Polestar 4 only makes this
    // available with active screen.
}
