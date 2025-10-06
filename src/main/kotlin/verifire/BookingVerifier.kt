package verifire

import assertEquals
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.qameta.allure.Allure
import kotlinx.coroutines.runBlocking
import rest.client.AuthAwareHttpClientFactory
import rest.config.ServicesConfig
import rest.dto.booking.BookingEntity
import rest.dto.booking.BookingResponse

class BookingVerifier private constructor() {
    companion object {
        fun verify() = BookingVerifier()
    }

    fun checkSavedBooking(bookingResponse: BookingResponse) = Allure.step("Проверяем сохраненную бронь") { context ->
        context.parameter("Ожидаемая бронь", bookingResponse)
        runBlocking {
            AuthAwareHttpClientFactory()
                .createClient()
                .use { client ->
                    client.get(ServicesConfig.BookingService.withId(bookingResponse))
                        .body<BookingEntity>()
                        .assertEquals("брони", bookingResponse.booking)
                }
        }
    }
}