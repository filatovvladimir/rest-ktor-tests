package rest.config

import rest.client.AuthType
import rest.dto.booking.BookingResponse

class ServicesConfig {
    object WeatherService {
        val url = "https://api.open-meteo.com/v1/forecast"
        val authType = AuthType.None
    }

    object RandomUserService {
        val url = "https://randomuser.me/api/"
        val authType = AuthType.None
    }

    object BookingService {
        val url = "https://restful-booker.herokuapp.com/booking"
        // Естественно тут должен быть какой-от сервис хранения паролей
        val authType = AuthType.Basic(
            username = "admin",
            password = "password123"
        )
        fun withId(bookingId: Int) = "$url/$bookingId"
        fun withId(bookingResponse: BookingResponse) = withId(bookingResponse.bookingid)
    }
}