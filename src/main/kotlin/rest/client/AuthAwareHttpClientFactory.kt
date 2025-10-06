package rest.client

import io.ktor.client.HttpClient
import io.ktor.client.engine.cio.CIO
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.request.header
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import java.util.Base64
import kotlin.time.Duration.Companion.seconds

class AuthAwareHttpClientFactory {
    fun createClient(authType: AuthType = AuthType.None): HttpClient {
        return HttpClient(CIO) {
            install(HttpTimeout) {
                val config = HttpClientConfig()
                connectTimeoutMillis = config.connectTimeoutSeconds
                requestTimeoutMillis = config.requestTimeoutSeconds
            }
            install(ContentNegotiation) {
                json(Json {
                    prettyPrint = true
                })
            }
            when (authType) {
                is AuthType.Basic -> {
                    defaultRequest {
                        header("Authorization", basicAuthHeader(authType.username, authType.password))
                    }
                }

                is AuthType.None -> Unit
            }
        }
    }

    private fun basicAuthHeader(username: String, password: String): String {
        val credentials = "$username:$password"
        val encoded = Base64.getEncoder().encodeToString(credentials.toByteArray())
        return "Basic $encoded"
    }
}

data class HttpClientConfig(
    val connectTimeoutSeconds: Long = 1.seconds.inWholeMilliseconds,
    val requestTimeoutSeconds: Long = 10.seconds.inWholeMilliseconds
)