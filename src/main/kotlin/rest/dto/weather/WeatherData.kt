package rest.dto.weather

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable


@Serializable
data class WeatherData(
    val latitude: Double,
    val longitude: Double,
    @SerialName("generationtime_ms")
    val generationtimeMs: Float,
    @SerialName("utc_offset_seconds")
    val utcOffsetSeconds: Int,
    val timezone: String,
    @SerialName("timezone_abbreviation")
    val timezoneAbbreviation: String,
    val elevation: Float,
    @SerialName("daily_units")
    val dailyUnits: DailyUnits,
    val daily: Daily
)

@Serializable
data class DailyUnits(
    val time: String,
    val sunrise: String
)

@Serializable
data class Daily(
    val time: List<String>,
    val sunrise: List<String>
)