package rest.client

import io.ktor.client.HttpClient
import io.ktor.client.engine.cio.CIO
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import kotlin.time.Duration.Companion.seconds

class HttpClientFactory {
    fun createClient(): HttpClient {
        return HttpClient(CIO) {
            install(HttpTimeout) {
                with(HttpClientConfig()){
                    requestTimeoutMillis = requestTimeoutSeconds
                    connectTimeoutMillis = connectTimeoutSeconds
                }
            }
            install(ContentNegotiation) {
                json(Json {
                    prettyPrint = true
                })
            }
        }
    }
}

data class HttpClientConfig(
    val connectTimeoutSeconds: Long = 1.seconds.inWholeMilliseconds,
    val requestTimeoutSeconds: Long = 10.seconds.inWholeMilliseconds
)