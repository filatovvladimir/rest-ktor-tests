package verifire

import assertEquals
import io.qameta.allure.Allure
import rest.dto.weather.WeatherData
import java.time.LocalDate
import java.time.ZoneId

class WeatherVerifier private constructor() {
    companion object {
        fun verify() = WeatherVerifier()
    }

    fun checkOkResponse(
        weatherData: WeatherData,
        expectedData: Map<String, String>
    ) =
        Allure.step("Проверяем, что получили корректный ответ по запросу восхода солнца") { context ->
            context.parameter("weatherData", weatherData)
            context.parameter("expectedData", expectedData)

            weatherData.latitude.assertEquals("latitude", expectedData["latitude"]?.toDouble())
            weatherData.longitude.assertEquals("longitude", expectedData["longitude"]?.toDouble() )
            weatherData.timezone.assertEquals("timezone", expectedData["timezone"])
            weatherData.timezoneAbbreviation.assertEquals("timezone_abbreviation", "GMT+3")
            weatherData.daily.time[0].assertEquals(
                "date",
                LocalDate
                    .now(ZoneId.of("Europe/Moscow"))
                    .toString()
            )
        }
}