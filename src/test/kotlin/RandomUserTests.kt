import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.http.HttpStatusCode
import io.qameta.allure.Allure
import io.qameta.allure.AllureId
import io.qameta.allure.Feature
import kotlinx.coroutines.runBlocking
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.parallel.Execution
import org.junit.jupiter.api.parallel.ExecutionMode
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.ValueSource
import rest.client.AuthAwareHttpClientFactory
import rest.config.ServicesConfig
import rest.dto.randomuser.RandomUser


class RandomUserTests {

    @ParameterizedTest
    @ValueSource(strings = ["male", "female"])
    @Execution(ExecutionMode.CONCURRENT)
    @Feature("Random User")
    @AllureId("3")
    fun `Checking the possibility to set gender`(gender: String) =
        Allure.step("Генерируем случайного пользователя") { context ->
            val url = ServicesConfig.RandomUserService.url
            context.parameter("url", url)
            context.parameter("gender", gender)
            runBlocking {
                AuthAwareHttpClientFactory()
                    .createClient()
                    .use { client ->
                        client.get(url) {
                            url {
                                parameters.append("gender", gender)
                            }
                        }
                    }.let {
                        it.status.assertEquals("responseCode", HttpStatusCode.OK)
                        with(it.body<RandomUser>()) {
                            this.results
                                .size
                                .assertEquals("кол-во сгенерированных пользователей", 1)
                            this.results.first().gender.assertEquals("gender", gender)
                        }
                    }
            }

        }

    @Test
    @Execution(ExecutionMode.CONCURRENT)
    @Feature("Random User")
    @AllureId("4")
    fun `Checking the possibility to set the number of generated users`() =
        Allure.step("Генерируем случайных пользователей") { context ->
            val url = ServicesConfig.RandomUserService.url
            val randomNumber = (1..100).random()
            context.parameter("url", url)
            context.parameter("randomNumber", randomNumber)

            runBlocking {
                AuthAwareHttpClientFactory()
                    .createClient()
                    .use { client ->
                        client.get(url) {
                            url {
                                parameters.append("results", randomNumber.toString())
                            }
                        }
                    }.let {
                        it.status.assertEquals("responseCode", HttpStatusCode.OK)
                        it.body<RandomUser>().results.size.assertEquals(
                            "кол-во сгенерированных пользователей",
                            randomNumber
                        )
                    }
            }
        }

}
