import io.ktor.client.request.get
import io.ktor.http.HttpStatusCode
import kotlinx.coroutines.runBlocking
import org.junit.jupiter.api.Test
import rest.client.HttpClientFactory

class FooBar {

    @Test
    fun fooBar() {
        println("FooBar")
        val baseUrl = "http://universities.hipolabs.com/search"
        val country = "Russian Federation"
        runBlocking {
            HttpClientFactory()
                .createClient()
                .use { client ->
                    client.get(baseUrl) {
                        url {
                            parameters.append("country", country)
                        }
                    }
                }.status.assertEquals("Response code", HttpStatusCode.OK)

        }
    }
}