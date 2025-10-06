import action.Action
import io.ktor.client.request.put
import io.ktor.client.request.setBody
import io.ktor.client.request.url
import io.ktor.http.ContentType
import io.ktor.http.HttpStatusCode
import io.ktor.http.contentType
import io.qameta.allure.Allure
import io.qameta.allure.AllureId
import io.qameta.allure.Feature
import kotlinx.coroutines.runBlocking
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.parallel.Execution
import org.junit.jupiter.api.parallel.ExecutionMode
import rest.client.AuthAwareHttpClientFactory
import rest.config.ServicesConfig
import rest.dto.booking.BookingResponse
import verifire.Verifier


class BookingTests {

    @Test
    @Execution(ExecutionMode.CONCURRENT)
    @Feature("Booking")
    @AllureId("5")
    fun `Checking the correctness of saving the Booking`() {
        val booking = Action.generateBookingFromRandomUser()
        val bookingResponse = Action.createBooking(booking)
        Verifier
            .bookingVerifier()
            .checkSavedBooking(bookingResponse)
    }

    @Test
    @Execution(ExecutionMode.CONCURRENT)
    @Feature("Booking")
    @AllureId("6")
    fun `Checking the correctness of changing the Booking`() {
        val booking = Action.generateBookingFromRandomUser()
        val bookingResponse = Action.createBooking(booking)
        val changedBooking = Action.changeBooking(bookingResponse)
        Verifier
            .bookingVerifier()
            .checkSavedBooking(
                BookingResponse(
                    bookingid = bookingResponse.bookingid,
                    booking = changedBooking
                )
            )
    }

    @Test
    @Execution(ExecutionMode.CONCURRENT)
    @Feature("Booking")
    @AllureId("7")
    fun `Check that when calling the put method without authorization, we get a 403 error`() {
        val booking = Action.generateBookingFromRandomUser()
        val bookingResponse = Action.createBooking(booking)
        Allure.step("Проверяем Что при вызове put метода без авторизации получаем 403 ошибку") { _ ->
            runBlocking {
                AuthAwareHttpClientFactory()
                    .createClient()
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

                    }.status.assertEquals("", HttpStatusCode.Forbidden)
            }
        }
    }
}