package action

import assertEquals
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.put
import io.ktor.client.request.setBody
import io.ktor.client.request.url
import io.ktor.http.ContentType
import io.ktor.http.HttpStatusCode
import io.ktor.http.contentType
import io.qameta.allure.Allure
import kotlinx.coroutines.runBlocking
import rest.client.AuthAwareHttpClientFactory
import rest.config.ServicesConfig
import rest.dto.booking.BookingEntity
import rest.dto.booking.BookingResponse
import rest.dto.booking.booking
import rest.dto.booking.bookingDates
import rest.dto.randomuser.RandomUser
import java.time.LocalDate
import java.time.ZoneId

object Action {
    fun generateBookingFromRandomUser(): BookingEntity =
        Allure.step<BookingEntity>("Генерируем случайного тестового пользователя") { _ ->
            val randomUser = runBlocking {
                return@runBlocking AuthAwareHttpClientFactory()
                    .createClient()
                    .use { client ->
                        client.get(ServicesConfig.RandomUserService.url)
                    }.body<RandomUser>().results.first()
            }
            return@step booking {
                firstname = randomUser.name.first
                lastname = randomUser.name.last
                totalprice = (100..1000).random()
                depositpaid = true
                bookingDates {
                    checkin = LocalDate.now(ZoneId.of("Europe/Moscow")).plusDays(5).toString()
                    checkout = LocalDate
                        .now(ZoneId.of("Europe/Moscow")).plusDays(7).toString()
                }
                additionalneeds = "foobar"
            }
        }

    fun createBooking(booking: BookingEntity): BookingResponse =
        Allure.step<BookingResponse>("Создаем бронь") { context ->
            context.parameter("booking", booking)

            return@step runBlocking {
                val response = AuthAwareHttpClientFactory()
                    .createClient()
                    .use { client ->
                        client.post {
                            contentType(ContentType.Application.Json)
                            url(ServicesConfig.BookingService.url)
                            setBody(booking)
                        }
                    }
                response.status.assertEquals("status code", HttpStatusCode.OK)
                return@runBlocking response.body<BookingResponse>()
            }
        }

    fun changeBooking(bookingResponse: BookingResponse): BookingEntity =
        Allure.step<BookingEntity>("Изменяем бронь") { context ->
            context.parameter("изменяемый bookingResponse", bookingResponse)

            runBlocking {
                val response = AuthAwareHttpClientFactory()
                    .createClient(ServicesConfig.BookingService.authType)
                    .use { client ->
                        client.put {
                            contentType(ContentType.Application.Json)
                            url(ServicesConfig.BookingService.withId(bookingResponse))
                            setBody(
                                bookingResponse.booking.copy(
                                    totalprice = bookingResponse.booking.totalprice + 5,
                                    additionalneeds = "changedNeeds"
                                )
                            )

                        }
                    }
                response.status.assertEquals("status code", HttpStatusCode.OK)
                return@runBlocking response.body<BookingEntity>()
            }
        }
}