package rest.dto.booking

import kotlinx.serialization.Serializable

@Serializable
data class BookingEntity(
    val firstname: String,
    val lastname: String,
    var totalprice: Int,
    val depositpaid: Boolean,
    val bookingdates: BookingDates,
    val additionalneeds: String
)