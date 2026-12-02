package com.rangerintelligence.domain

enum class FuelType { DIESEL, PETROL }
data class RangerConfiguration(val id: String, val engine: String, val fuelType: FuelType, val description: String)
data class VehicleProfile(
    val model: String = "Ford Ranger Next Generation (P703)",
    val modelYear: Int = 2024,
    val configuration: RangerConfiguration
)
object RangerConfigurations {
    val all = listOf(
        RangerConfiguration("2.0-single", "2.0L Single-Turbo Diesel", FuelType.DIESEL, "Four-cylinder diesel"),
        RangerConfiguration("2.0-bi", "2.0L Bi-Turbo Diesel", FuelType.DIESEL, "Twin-turbo four-cylinder diesel"),
        RangerConfiguration("3.0-v6-diesel", "3.0L V6 Turbo Diesel", FuelType.DIESEL, "V6 turbo diesel"),
        RangerConfiguration("2.3-ecoboost", "2.3L EcoBoost Petrol", FuelType.PETROL, "Four-cylinder turbo petrol"),
        RangerConfiguration("3.0-v6-raptor", "3.0L V6 EcoBoost Petrol", FuelType.PETROL, "Raptor petrol V6")
    )
}
