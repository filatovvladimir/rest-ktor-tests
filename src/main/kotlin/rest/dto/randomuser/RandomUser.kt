package rest.dto.randomuser


import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive


@Serializable
data class RandomUser(
    val results: List<UserResult>,
    val info: Info
)

@Serializable
data class UserResult(
    val gender: String,
    val name: Name,
    val location: Location,
    val email: String,
    val login: Login,
    val dob: DateInfo,
    val registered: DateInfo,
    val phone: String,
    val cell: String,
    val id: UserId,
    val picture: Picture,
    val nat: String
)

@Serializable
data class Name(
    val title: String,
    val first: String,
    val last: String
)

@Serializable
data class Location(
    val street: Street,
    val city: String,
    val state: String,
    val country: String,
    val postcode: JsonElement,
    val coordinates: Coordinates,
    val timezone: Timezone
)

fun Location.postcodeAsString(): String {
    return when (val p = this.postcode) {
        is JsonPrimitive -> if (p.isString) p.content else p.toString()
        is JsonObject -> p.toString()
        is JsonArray -> p.toString()
    }
}

@Serializable
data class Street(
    val number: Int,
    val name: String
)

@Serializable
data class Coordinates(
    val latitude: String,
    val longitude: String
)

@Serializable
data class Timezone(
    val offset: String,
    val description: String
)

@Serializable
data class Login(
    val uuid: String,
    val username: String,
    val password: String,
    val salt: String,
    val md5: String,
    val sha1: String,
    val sha256: String
)

@Serializable
data class DateInfo(
    val date: String,
    val age: Int
)

@Serializable
data class UserId(
    val name: String,
    val value: String?
)

@Serializable
data class Picture(
    val large: String,
    val medium: String,
    val thumbnail: String
)

@Serializable
data class Info(
    val seed: String,
    val results: Int,
    val page: Int,
    val version: String
)

