package rest.config

class ServicesConfig {
    object WeatherService {
        val url = "https://api.open-meteo.com/v1/forecast"
    }

    object RandomUserService {
        val url = "https://randomuser.me/api/"
    }
}