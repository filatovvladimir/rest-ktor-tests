package rest.dto.booking

import kotlinx.serialization.Serializable

@Serializable
data class BookingResponse(
    val bookingid: Int,
    val booking: BookingEntity
)