package com.example.fuelmate.util

object DeliveryCharges {

    const val DEFAULT_DELIVERY_CHARGE = 50.0 // Default delivery charge if city is not specified

    // Define delivery charges for each city in Gujarat
    val deliveryChargesMap = mapOf(
        "Vadodara" to 30.0,
        "Ahmedabad" to 40.0,
        "Surat" to 35.0,
        "Rajkot" to 45.0,
        "Jamnagar" to 50.0,
        "Gandhinagar" to 40.0
    )

    // Function to get delivery charge for a specific city
    fun getDeliveryCharge(city: String): Double {
        return deliveryChargesMap[city] ?: DEFAULT_DELIVERY_CHARGE
    }

}