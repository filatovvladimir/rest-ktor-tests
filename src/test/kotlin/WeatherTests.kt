import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.statement.bodyAsText
import io.ktor.http.HttpStatusCode
import io.qameta.allure.Allure
import io.qameta.allure.AllureId
import io.qameta.allure.Feature
import kotlinx.coroutines.runBlocking
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.parallel.Execution
import org.junit.jupiter.api.parallel.ExecutionMode
import rest.client.AuthAwareHttpClientFactory
import rest.config.ServicesConfig
import rest.dto.weather.WeatherData
import verifire.Verifier

class WeatherTests {

    @Test
    @Execution(ExecutionMode.CONCURRENT)
    @Feature("Weather")
    @AllureId("1")
    fun `Checking the correctness of the sunrise request`() {

        val queryParameters: Map<String, String> = mapOf(
            "latitude" to "59.93801",
            "longitude" to "30.32132",
            "timezone" to "Europe/Moscow",
            "daily" to "sunrise",
            "forecast_days" to "1"
        )

        val responseBody = Allure.step<WeatherData>("Получаем данные о восходах солнца") { context ->
            val url = ServicesConfig.WeatherService.url
            context.parameter("url", url)
            return@step runBlocking {
                val response = AuthAwareHttpClientFactory()
                    .createClient()
                    .use { client ->
                        client.get(url) {
                            url {
                                queryParameters.forEach {
                                    parameters.append(it.key, it.value)
                                }
                            }
                        }
                    }
                response.status.assertEquals("responseCode", HttpStatusCode.OK)
                return@runBlocking response.body<WeatherData>()
            }
        }

        runBlocking {
            Verifier
                .weatherVerifier()
                .checkOkResponse(
                    weatherData = responseBody,
                    expectedData = queryParameters
                )
        }
    }

    @Test
    @Execution(ExecutionMode.CONCURRENT)
    @Feature("Weather")
    @AllureId("2")
    fun `Checking that a request without parameters returns no body`() =
        Allure.step("Получаем данные о восходах солнца") { context ->
            val url = ServicesConfig.WeatherService.url
            context.parameter("url", url)
            runBlocking {
                AuthAwareHttpClientFactory()
                    .createClient()
                    .use { client ->
                        client.get(url)
                    }
                    .let {
                        it.status.assertEquals("rsponseCode", HttpStatusCode.OK)
                        it.bodyAsText().assertEquals("body", "")
                    }
            }
        }
}