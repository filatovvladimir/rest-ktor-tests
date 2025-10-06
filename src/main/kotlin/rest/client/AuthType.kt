package rest.client

sealed interface AuthType {
    object None : AuthType
    data class Basic(val username: String, val password: String) : AuthType
}